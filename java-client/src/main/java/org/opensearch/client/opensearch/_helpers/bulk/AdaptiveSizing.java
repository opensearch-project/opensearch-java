/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.opensearch._helpers.bulk;

import javax.annotation.Nullable;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.opensearch.client.opensearch.core.BulkResponse;
import org.opensearch.client.opensearch.core.bulk.BulkResponseItem;

/**
 * A {@link SizingPolicy} that tunes its limit at runtime to maximize indexing throughput, as observed
 * from {@link BulkResponse#took()}. This is what {@link BulkIngester.Builder#maxOperations(int, int)}
 * and {@link BulkIngester.Builder#maxSize(long, long)} use.
 *
 * <h2>Algorithm: hill climbing + AIMD decrease</h2>
 * After every bulk response, throughput is computed as {@code sent / took * 1000} (operations/s or bytes/s)
 * and smoothed with an EWMA. The smoothed value is compared with the best throughput seen so far:
 * <ul>
 *   <li><b>Improving</b> (more than {@code minImprovement} above the best): the current limit becomes the
 *       best limit, and the limit grows by {@code step}.</li>
 *   <li><b>Plateau</b> (between the two thresholds): the limit is held ({@link State#HOLD}) and climbing
 *       resumes if throughput improves again.</li>
 *   <li><b>Regression</b> (more than {@code dropThreshold} below the mean throughput of the requests sent at
 *       the best limit, for {@code regressionSamples} consecutive responses): the step halves and the next probe
 *       starts from the best limit. Once the step reaches {@code minStep}, the limit is pinned at the best limit
 *       ({@link State#CONVERGED}). Fewer consecutive drops, such as a single slow response, hold the limit
 *       instead.</li>
 *   <li><b>Overload</b> (a request failed or an item was rejected with HTTP 429): the limit is multiplied by
 *       {@code decreaseFactor} and the hill climb restarts from the lower value, including from
 *       {@link State#CONVERGED}. Signals from requests sent before an earlier decrease are ignored, so a
 *       burst of in-flight rejections reduces the limit only once.</li>
 * </ul>
 * <p>
 * When this policy is set through {@link BulkIngester.Builder}, the other threshold's default is disabled unless
 * it is set explicitly, so that this one decides the size of every request.
 * <p>
 * An instance holds per-ingester state and must not be shared between ingesters.
 */
public final class AdaptiveSizing implements SizingPolicy {

    private static final Log logger = LogFactory.getLog(AdaptiveSizing.class);

    /** Lifecycle state of the policy. */
    public enum State {
        /** Actively increasing the limit toward the throughput optimum. */
        CLIMBING,
        /** Throughput plateau (or the maximum reached): holding the limit, climbing resumes on improvement. */
        HOLD,
        /** Step size exhausted after repeated regressions: the limit is pinned until an overload signal. */
        CONVERGED
    }

    // Configuration
    private final long min;
    private final long max;
    private final long initialStep;
    private final long minStep;
    private final double minImprovement;
    private final double dropThreshold;
    private final double decreaseFactor;
    private final double ewmaAlpha;
    private final int regressionSamples;

    // State. Single writer: only afterBulk (and decrease) mutates it, always under the ingester lock,
    // so read-modify-write updates are safe. Volatile only for visibility to the observability getters.
    private volatile long current;
    private volatile long best;
    private volatile double bestThroughput;
    private volatile double throughput;
    private volatile State state = State.CLIMBING;
    private volatile long increases;
    private volatile long decreases;
    private long step;
    // Consecutive responses more than dropThreshold below the best limit's mean throughput
    private int belowCount;
    // Throughput samples of the requests sent at the best limit and at the current limit
    private double bestSum;
    private long bestCount;
    private double currentSum;
    private long currentCount;

    /**
     * Creates an adaptive policy with default tuning.
     *
     * @param initial the initial limit
     * @param max     the upper bound of the limit
     * @throws IllegalArgumentException if {@code initial < 1} or {@code max < initial}
     */
    public AdaptiveSizing(long initial, long max) {
        this(new AdaptiveSizingBuilder(initial, max));
    }

    private AdaptiveSizing(AdaptiveSizingBuilder builder) {
        if (builder.initial < 1) {
            throw new IllegalArgumentException("Initial limit should be at least 1");
        }
        if (builder.max < builder.initial) {
            throw new IllegalArgumentException("Max limit should be greater than or equal to the initial limit");
        }
        long min = builder.min != null ? builder.min : Math.min(10, builder.initial);
        if (min < 1 || min > builder.initial) {
            throw new IllegalArgumentException("Min limit should be between 1 and the initial limit");
        }
        long initialStep = builder.initialStep != null ? builder.initialStep : Math.max(10, builder.initial);
        if (initialStep < 1) {
            throw new IllegalArgumentException("Initial step should be at least 1");
        }
        if (builder.minStep < 1) {
            throw new IllegalArgumentException("Min step should be at least 1");
        }
        if (builder.minImprovement < 0) {
            throw new IllegalArgumentException("Min improvement should be positive");
        }
        if (builder.dropThreshold <= 0 || builder.dropThreshold >= 1) {
            throw new IllegalArgumentException("Drop threshold should be between 0 and 1 (exclusive)");
        }
        if (builder.decreaseFactor <= 0 || builder.decreaseFactor >= 1) {
            throw new IllegalArgumentException("Decrease factor should be between 0 and 1 (exclusive)");
        }
        if (builder.ewmaAlpha <= 0 || builder.ewmaAlpha > 1) {
            throw new IllegalArgumentException("EWMA alpha should be in (0, 1]");
        }
        if (builder.regressionSamples < 1) {
            throw new IllegalArgumentException("Regression samples should be at least 1");
        }

        this.min = min;
        this.max = builder.max;
        this.initialStep = initialStep;
        this.minStep = builder.minStep;
        this.minImprovement = builder.minImprovement;
        this.dropThreshold = builder.dropThreshold;
        this.decreaseFactor = builder.decreaseFactor;
        this.ewmaAlpha = builder.ewmaAlpha;
        this.regressionSamples = builder.regressionSamples;

        this.current = builder.initial;
        this.best = builder.initial;
        this.step = Math.max(minStep, initialStep);
    }

    @Override
    public long limit() {
        return current;
    }

    @Override
    public void afterBulk(long sent, long limit, @Nullable BulkResponse response, @Nullable Throwable failure) {
        // Overload signals: multiplicative decrease
        if (failure != null || hasTooManyRequests(response)) {
            // Requests sent with a higher limit predate an earlier decrease: already accounted for.
            if (limit <= current) {
                decrease(failure != null ? "request failure" : "429 response");
            }
            return;
        }

        if (response == null || response.took() <= 0) {
            return;
        }

        double sample = sent * 1000.0 / response.took();
        throughput = ewmaAlpha * sample + (1 - ewmaAlpha) * throughput;
        if (limit == best) {
            bestSum += sample;
            bestCount++;
        }
        if (limit == current) {
            currentSum += sample;
            currentCount++;
        }

        if (state == State.CONVERGED) {
            // Stay converged until an overload signal resets the search
            return;
        }

        if (throughput > bestThroughput * (1 + minImprovement)) {
            // Still improving: remember the best, increase the limit
            belowCount = 0;
            bestThroughput = throughput;
            best = current;
            bestSum = currentSum;
            bestCount = currentCount;
            long next = Math.min(current + step, max);
            if (next != current) {
                logger.debug("adaptive sizing: throughput " + throughput + " improving, limit " + current + " -> " + next);
                setCurrent(next);
                increases++;
                state = State.CLIMBING;
            } else {
                // Already at the maximum
                state = State.HOLD;
            }
        } else if (throughput < bestMeanThroughput() * (1 - dropThreshold)) {
            if (++belowCount < regressionSamples) {
                // Possibly a single slow response: hold until the drop persists
                state = State.HOLD;
                return;
            }
            belowCount = 0;
            // Regression: halve the step and probe again from the best limit
            decreases++;
            step = Math.max(minStep, step / 2);
            if (step <= minStep) {
                current = best;
                currentSum = bestSum;
                currentCount = bestCount;
                state = State.CONVERGED;
                logger.debug("adaptive sizing: converged at limit " + best + ", throughput " + bestThroughput);
            } else {
                setCurrent(Math.min(best + step, max));
                state = State.CLIMBING;
                logger.debug("adaptive sizing: throughput " + throughput + " regressed, limit -> " + current + ", step " + step);
            }
        } else {
            // Plateau: neither improving enough nor dropping, hold the current limit
            belowCount = 0;
            state = State.HOLD;
        }
    }

    private void setCurrent(long next) {
        current = next;
        currentSum = 0;
        currentCount = 0;
    }

    /**
     * The mean throughput of the requests sent at the best limit, used as the reference for regressions. The best
     * throughput itself is the EWMA when the best limit was recorded, which is biased high: an improvement is
     * declared precisely when the EWMA is high. Falls back to it until a request sent at the best limit completes.
     */
    private double bestMeanThroughput() {
        return bestCount > 0 ? bestSum / bestCount : bestThroughput;
    }

    private void decrease(String reason) {
        long next = Math.max(min, (long) (current * decreaseFactor));
        logger.debug("adaptive sizing: " + reason + ", limit " + current + " -> " + next);
        setCurrent(next);
        best = next;
        bestSum = 0;
        bestCount = 0;
        bestThroughput = 0;
        throughput = 0;
        step = Math.max(minStep, initialStep);
        belowCount = 0;
        state = State.CLIMBING;
        decreases++;
    }

    private static boolean hasTooManyRequests(@Nullable BulkResponse response) {
        if (response == null || !response.errors()) {
            return false;
        }
        for (BulkResponseItem item : response.items()) {
            if (item.error() != null && item.status() == 429) {
                return true;
            }
        }
        return false;
    }

    // ----- Observability

    /** The limit at which the best throughput was observed. */
    public long bestLimit() {
        return best;
    }

    /** The EWMA-smoothed throughput, in units (operations or bytes) per second. */
    public double throughput() {
        return throughput;
    }

    /** The current lifecycle state. */
    public State state() {
        return state;
    }

    /** Number of times the limit was increased. */
    public long increases() {
        return increases;
    }

    /** Number of times the limit was decreased (regressions and overloads). */
    public long decreases() {
        return decreases;
    }

    @Override
    public String toString() {
        return "AdaptiveSizing{state="
            + state
            + ", limit="
            + current
            + ", bestLimit="
            + best
            + ", throughput="
            + String.format("%.2f", throughput)
            + ", step="
            + step
            + ", increases="
            + increases
            + ", decreases="
            + decreases
            + '}';
    }

    // ----- Builder

    /** Builder for an {@link AdaptiveSizing} with non-default tuning. */
    public static AdaptiveSizingBuilder builder(long initial, long max) {
        return new AdaptiveSizingBuilder(initial, max);
    }

    public static final class AdaptiveSizingBuilder {
        private final long initial;
        private final long max;
        private Long min;
        private Long initialStep;
        private long minStep = 25;
        private double minImprovement = 0.005;
        private double dropThreshold = 0.10;
        private double decreaseFactor = 0.75;
        private double ewmaAlpha = 0.3;
        private int regressionSamples = 3;

        private AdaptiveSizingBuilder(long initial, long max) {
            this.initial = initial;
            this.max = max;
        }

        /** Lower bound of the limit when decreasing on overload. Defaults to {@code min(10, initial)}. */
        public AdaptiveSizingBuilder min(long min) {
            this.min = min;
            return this;
        }

        /** Step added to the limit while throughput improves, at the start of a climb. Defaults to {@code max(10, initial)}. */
        public AdaptiveSizingBuilder initialStep(long initialStep) {
            this.initialStep = initialStep;
            return this;
        }

        /** Step size at which repeated regressions stop the search ({@link State#CONVERGED}). Defaults to {@code 25}. */
        public AdaptiveSizingBuilder minStep(long minStep) {
            this.minStep = minStep;
            return this;
        }

        /** Minimum relative throughput gain to keep increasing the limit. Defaults to {@code 0.005} (0.5%). */
        public AdaptiveSizingBuilder minImprovement(double minImprovement) {
            this.minImprovement = minImprovement;
            return this;
        }

        /** Relative throughput drop below the best that counts as a regression. Defaults to {@code 0.10} (10%). */
        public AdaptiveSizingBuilder dropThreshold(double dropThreshold) {
            this.dropThreshold = dropThreshold;
            return this;
        }

        /** Factor applied to the limit on 429 responses or request failures. Defaults to {@code 0.75}. */
        public AdaptiveSizingBuilder decreaseFactor(double decreaseFactor) {
            this.decreaseFactor = decreaseFactor;
            return this;
        }

        /** EWMA smoothing coefficient for throughput samples, in {@code (0, 1]}. Defaults to {@code 0.3}. */
        public AdaptiveSizingBuilder ewmaAlpha(double ewmaAlpha) {
            this.ewmaAlpha = ewmaAlpha;
            return this;
        }

        /**
         * Number of consecutive responses more than {@code dropThreshold} below the mean throughput at the best
         * limit needed to count as a regression. Defaults to {@code 3}.
         */
        public AdaptiveSizingBuilder regressionSamples(int regressionSamples) {
            this.regressionSamples = regressionSamples;
            return this;
        }

        public AdaptiveSizing build() {
            return new AdaptiveSizing(this);
        }
    }
}
