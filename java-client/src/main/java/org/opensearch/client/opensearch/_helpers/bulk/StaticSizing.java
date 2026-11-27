/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.opensearch._helpers.bulk;

import javax.annotation.Nullable;
import org.opensearch.client.opensearch.core.BulkResponse;

/**
 * A {@link SizingPolicy} with a fixed limit. This is what {@link BulkIngester.Builder#maxOperations(int)}
 * and {@link BulkIngester.Builder#maxSize(long)} use.
 */
public final class StaticSizing implements SizingPolicy {

    private final long limit;

    /**
     * @param limit the fixed limit, or {@code -1} to disable the threshold
     * @throws IllegalArgumentException if less than -1
     */
    public StaticSizing(long limit) {
        if (limit < -1) {
            throw new IllegalArgumentException("Limit should be at least -1");
        }
        this.limit = limit;
    }

    @Override
    public long limit() {
        return limit;
    }

    @Override
    public void afterBulk(long sent, long limit, @Nullable BulkResponse response, @Nullable Throwable failure) {
        // Nothing to adapt
    }

    @Override
    public String toString() {
        return "StaticSizing{limit=" + limit + '}';
    }
}
