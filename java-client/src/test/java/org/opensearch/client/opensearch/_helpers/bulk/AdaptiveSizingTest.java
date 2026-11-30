/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.opensearch._helpers.bulk;

import java.io.IOException;
import java.util.Collections;
import java.util.function.LongUnaryOperator;
import org.junit.Assert;
import org.junit.Test;
import org.opensearch.client.opensearch.core.BulkResponse;
import org.opensearch.client.opensearch.core.bulk.BulkResponseItem;
import org.opensearch.client.opensearch.core.bulk.OperationType;

public class AdaptiveSizingTest extends Assert {

    private static BulkResponse ok(long took) {
        return BulkResponse.of(r -> r.errors(false).items(Collections.emptyList()).took(took));
    }

    private static BulkResponse tooManyRequests() {
        BulkResponseItem item = BulkResponseItem.of(
            i -> i.index("foo")
                .status(429)
                .operationType(OperationType.Index)
                .error(e -> e.type("es_rejected_execution_exception").reason("rejected"))
        );
        return BulkResponse.of(r -> r.errors(true).items(Collections.singletonList(item)).took(1));
    }

    /** Sends requests at the current limit, with {@code took} computed from the request size. */
    private static void run(AdaptiveSizing policy, int requests, LongUnaryOperator tookForSize) {
        for (int i = 0; i < requests; i++) {
            long limit = policy.limit();
            policy.afterBulk(limit, limit, ok(tookForSize.applyAsLong(limit)), null);
        }
    }

    @Test
    public void climbsToMaxWhenThroughputKeepsImproving() {
        AdaptiveSizing policy = new AdaptiveSizing(100, 1000);
        // Fixed per-request overhead: bigger requests always have better throughput
        run(policy, 200, size -> 100 + size / 10);

        assertEquals(1000, policy.limit());
        assertEquals(AdaptiveSizing.State.HOLD, policy.state());
    }

    @Test
    public void holdsAtPlateauWithoutConverging() {
        AdaptiveSizing policy = new AdaptiveSizing(100, 100_000);
        // Throughput improves up to 500, then stays flat
        run(policy, 200, size -> size <= 500 ? 1000 : size * 2);

        assertEquals(AdaptiveSizing.State.HOLD, policy.state());
        assertTrue(policy.limit() >= 500);
        assertTrue(policy.limit() < 100_000);
        assertEquals(0, policy.decreases());
    }

    @Test
    public void convergesAfterRegressions() {
        AdaptiveSizing policy = new AdaptiveSizing(100, 100_000);
        // Throughput improves up to 500, then drops to half
        run(policy, 300, size -> size <= 500 ? 1000 : size * 4);

        assertEquals(AdaptiveSizing.State.CONVERGED, policy.state());
        assertEquals(policy.bestLimit(), policy.limit());
        assertTrue(policy.limit() >= 500);
        assertTrue(policy.limit() < 1000);
    }

    @Test
    public void ignoresResponsesWithoutTook() {
        AdaptiveSizing policy = new AdaptiveSizing(100, 1000);
        policy.afterBulk(100, 100, ok(0), null);
        assertEquals(100, policy.limit());
        assertEquals(0, policy.increases());
    }

    @Test
    public void decreasesOnTooManyRequests() {
        AdaptiveSizing policy = new AdaptiveSizing(100, 1000);
        run(policy, 3, size -> 1); // 100 -> 200 -> 300 -> 400
        assertEquals(400, policy.limit());

        policy.afterBulk(400, 400, tooManyRequests(), null);
        assertEquals(300, policy.limit());
        assertEquals(AdaptiveSizing.State.CLIMBING, policy.state());

        // Other in-flight requests sent at 400 are rejected too: no further decrease
        policy.afterBulk(400, 400, tooManyRequests(), null);
        assertEquals(300, policy.limit());

        // A rejection at the new limit decreases again
        policy.afterBulk(300, 300, tooManyRequests(), null);
        assertEquals(225, policy.limit());
    }

    @Test
    public void decreasesOnFailureAndRespectsMin() {
        AdaptiveSizing policy = AdaptiveSizing.builder(100, 1000).min(80).build();

        policy.afterBulk(100, 100, null, new IOException("boom"));
        assertEquals(80, policy.limit());

        policy.afterBulk(80, 80, null, new IOException("boom"));
        assertEquals(80, policy.limit());
    }

    @Test
    public void resumesClimbingAfterOverload() {
        AdaptiveSizing policy = new AdaptiveSizing(100, 100_000);
        run(policy, 300, size -> size <= 500 ? 1000 : size * 4);
        assertEquals(AdaptiveSizing.State.CONVERGED, policy.state());
        long converged = policy.limit();

        policy.afterBulk(converged, converged, tooManyRequests(), null);
        assertEquals((long) (converged * 0.75), policy.limit());
        assertEquals(AdaptiveSizing.State.CLIMBING, policy.state());

        run(policy, 1, size -> 1);
        assertTrue(policy.limit() > (long) (converged * 0.75));
    }

    @Test
    public void singleSlowResponsesDoNotCountAsRegression() {
        // alpha = 1: the EWMA is the last sample, so each response is judged on its own
        AdaptiveSizing policy = AdaptiveSizing.builder(100, 100_000).ewmaAlpha(1).build();

        policy.afterBulk(100, 100, ok(1), null);           // 100k ops/s: best, limit -> 200
        assertEquals(200, policy.limit());

        policy.afterBulk(200, 200, ok(100), null);         // 2k ops/s: 1st drop, held
        assertEquals(200, policy.limit());
        assertEquals(AdaptiveSizing.State.HOLD, policy.state());
        policy.afterBulk(200, 200, ok(100), null);         // 2nd consecutive drop, held
        assertEquals(200, policy.limit());
        assertEquals(0, policy.decreases());

        policy.afterBulk(200, 200, ok(1), null);           // 200k ops/s: improving, resets the count
        assertEquals(300, policy.limit());

        policy.afterBulk(300, 300, ok(100), null);         // drops start again from 1
        policy.afterBulk(300, 300, ok(100), null);
        assertEquals(0, policy.decreases());
        policy.afterBulk(300, 300, ok(100), null);         // 3rd consecutive drop: regression
        assertEquals(1, policy.decreases());
        assertEquals(250, policy.limit());                 // best (200) + halved step (50)
    }

    @Test
    public void regressionIsRelativeToTheMeanAtTheBestLimitNotThePeak() {
        // alpha = 1: the EWMA is the last sample
        AdaptiveSizing policy = AdaptiveSizing.builder(1000, 100_000).ewmaAlpha(1).build();

        policy.afterBulk(1000, 1000, ok(10), null);        // 100k ops/s: best limit 1000 (peak 100k), limit -> 2000
        assertEquals(2000, policy.limit());
        policy.afterBulk(1000, 1000, ok(16), null);        // in-flight request at 1000: 62.5k, mean at best = 81.25k

        // 76.9k at the new limit: below the peak by more than 10%, but within 10% of the mean at the best limit
        for (int i = 0; i < 3; i++) {
            policy.afterBulk(2000, 2000, ok(26), null);
        }
        assertEquals(0, policy.decreases());
        assertEquals(2000, policy.limit());

        // 50k, well below the mean: still a regression after 3 responses
        for (int i = 0; i < 3; i++) {
            policy.afterBulk(2000, 2000, ok(40), null);
        }
        assertEquals(1, policy.decreases());
        assertEquals(1500, policy.limit());                // best (1000) + halved step (500)
    }

    @Test
    public void validation() {
        assertThrows(IllegalArgumentException.class, () -> new AdaptiveSizing(0, 10));
        assertThrows(IllegalArgumentException.class, () -> new AdaptiveSizing(10, 5));
        assertThrows(IllegalArgumentException.class, () -> AdaptiveSizing.builder(10, 100).min(20).build());
        assertThrows(IllegalArgumentException.class, () -> AdaptiveSizing.builder(10, 100).minStep(0).build());
        assertThrows(IllegalArgumentException.class, () -> AdaptiveSizing.builder(10, 100).dropThreshold(1).build());
        assertThrows(IllegalArgumentException.class, () -> AdaptiveSizing.builder(10, 100).decreaseFactor(1).build());
        assertThrows(IllegalArgumentException.class, () -> AdaptiveSizing.builder(10, 100).ewmaAlpha(0).build());
        assertThrows(IllegalArgumentException.class, () -> AdaptiveSizing.builder(10, 100).regressionSamples(0).build());
    }
}
