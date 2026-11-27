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
 * Controls one flush threshold of a {@link BulkIngester}: either the number of operations
 * ({@link BulkIngester.Builder#maxOperations(SizingPolicy)}) or the size in bytes
 * ({@link BulkIngester.Builder#maxSize(SizingPolicy)}) of a bulk request.
 * <p>
 * Two implementations are provided:
 * <ul>
 *   <li>{@link StaticSizing}: a fixed limit (the classic {@code maxOperations(1000)} behavior)</li>
 *   <li>{@link AdaptiveSizing}: a limit tuned at runtime from {@link BulkResponse#took()}</li>
 * </ul>
 * Users can implement this interface to plug in their own algorithm.
 * <p>
 * The ingester calls both methods while holding its internal lock, so implementations do not need
 * their own synchronization for state that is only touched by these methods. A policy instance
 * holds per-ingester state and must not be shared between ingesters.
 */
public interface SizingPolicy {

    /**
     * The current limit, in the unit of the threshold this policy controls (operations or bytes).
     * A negative value disables the threshold.
     */
    long limit();

    /**
     * Called once for every completed bulk request, successful or not.
     *
     * @param sent     the amount sent in the request, in the unit of this policy: number of operations
     *                 for {@code maxOperations}, number of bytes for {@code maxSize}
     * @param limit    the value of {@link #limit()} when the request was sent. A request smaller than
     *                 this limit was flushed by another trigger (flush interval, close, another threshold).
     * @param response the bulk response, or {@code null} if the request failed
     * @param failure  the transport failure, or {@code null} if a response was received
     */
    void afterBulk(long sent, long limit, @Nullable BulkResponse response, @Nullable Throwable failure);
}
