/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

/*
 * Licensed to Elasticsearch B.V. under one or more contributor
 * license agreements. See the NOTICE file distributed with
 * this work for additional information regarding copyright
 * ownership. Elasticsearch B.V. licenses this file to you under
 * the Apache License, Version 2.0 (the "License"); you may
 * not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

/*
 * Modifications Copyright OpenSearch Contributors. See
 * GitHub history for details.
 */

//----------------------------------------------------
// THIS CODE IS GENERATED. MANUAL EDITS WILL BE LOST.
//----------------------------------------------------

package org.opensearch.client.opensearch.file_cache.prune;

import jakarta.json.stream.JsonGenerator;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: file_cache.prune.PruneFileCacheSummary

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class PruneFileCacheSummary
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<PruneFileCacheSummary.Builder, PruneFileCacheSummary> {

    private final int failedNodes;

    private final int successfulNodes;

    private final long totalCacheCapacity;

    private final int totalNodesTargeted;

    // ---------------------------------------------------------------------------------------------

    private PruneFileCacheSummary(Builder builder) {
        this.failedNodes = ApiTypeHelper.requireNonNull(builder.failedNodes, this, "failedNodes");
        this.successfulNodes = ApiTypeHelper.requireNonNull(builder.successfulNodes, this, "successfulNodes");
        this.totalCacheCapacity = ApiTypeHelper.requireNonNull(builder.totalCacheCapacity, this, "totalCacheCapacity");
        this.totalNodesTargeted = ApiTypeHelper.requireNonNull(builder.totalNodesTargeted, this, "totalNodesTargeted");
    }

    public static PruneFileCacheSummary of(Function<PruneFileCacheSummary.Builder, ObjectBuilder<PruneFileCacheSummary>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The number of nodes on which the cache prune operation failed.
     * <p>
     * API name: {@code failed_nodes}
     * </p>
     */
    public final int failedNodes() {
        return this.failedNodes;
    }

    /**
     * Required - The number of nodes on which the cache was pruned successfully.
     * <p>
     * API name: {@code successful_nodes}
     * </p>
     */
    public final int successfulNodes() {
        return this.successfulNodes;
    }

    /**
     * Required - The combined file cache capacity, in bytes, of all successful nodes.
     * <p>
     * API name: {@code total_cache_capacity}
     * </p>
     */
    public final long totalCacheCapacity() {
        return this.totalCacheCapacity;
    }

    /**
     * Required - The total number of targeted nodes.
     * <p>
     * API name: {@code total_nodes_targeted}
     * </p>
     */
    public final int totalNodesTargeted() {
        return this.totalNodesTargeted;
    }

    /**
     * Serialize this object to JSON.
     */
    @Override
    public void serialize(JsonGenerator generator, JsonpMapper mapper) {
        generator.writeStartObject();
        serializeInternal(generator, mapper);
        generator.writeEnd();
    }

    protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {
        generator.writeKey("failed_nodes");
        generator.write(this.failedNodes);

        generator.writeKey("successful_nodes");
        generator.write(this.successfulNodes);

        generator.writeKey("total_cache_capacity");
        generator.write(this.totalCacheCapacity);

        generator.writeKey("total_nodes_targeted");
        generator.write(this.totalNodesTargeted);
    }

    // ---------------------------------------------------------------------------------------------

    @Override
    @Nonnull
    public Builder toBuilder() {
        return new Builder(this);
    }

    @Nonnull
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link PruneFileCacheSummary}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, PruneFileCacheSummary> {
        private Integer failedNodes;
        private Integer successfulNodes;
        private Long totalCacheCapacity;
        private Integer totalNodesTargeted;

        public Builder() {}

        private Builder(PruneFileCacheSummary o) {
            this.failedNodes = o.failedNodes;
            this.successfulNodes = o.successfulNodes;
            this.totalCacheCapacity = o.totalCacheCapacity;
            this.totalNodesTargeted = o.totalNodesTargeted;
        }

        private Builder(Builder o) {
            this.failedNodes = o.failedNodes;
            this.successfulNodes = o.successfulNodes;
            this.totalCacheCapacity = o.totalCacheCapacity;
            this.totalNodesTargeted = o.totalNodesTargeted;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The number of nodes on which the cache prune operation failed.
         * <p>
         * API name: {@code failed_nodes}
         * </p>
         */
        @Nonnull
        public final Builder failedNodes(int value) {
            this.failedNodes = value;
            return this;
        }

        /**
         * Required - The number of nodes on which the cache was pruned successfully.
         * <p>
         * API name: {@code successful_nodes}
         * </p>
         */
        @Nonnull
        public final Builder successfulNodes(int value) {
            this.successfulNodes = value;
            return this;
        }

        /**
         * Required - The combined file cache capacity, in bytes, of all successful nodes.
         * <p>
         * API name: {@code total_cache_capacity}
         * </p>
         */
        @Nonnull
        public final Builder totalCacheCapacity(long value) {
            this.totalCacheCapacity = value;
            return this;
        }

        /**
         * Required - The total number of targeted nodes.
         * <p>
         * API name: {@code total_nodes_targeted}
         * </p>
         */
        @Nonnull
        public final Builder totalNodesTargeted(int value) {
            this.totalNodesTargeted = value;
            return this;
        }

        /**
         * Builds a {@link PruneFileCacheSummary}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public PruneFileCacheSummary build() {
            _checkSingleUse();

            return new PruneFileCacheSummary(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link PruneFileCacheSummary}
     */
    public static final JsonpDeserializer<PruneFileCacheSummary> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        PruneFileCacheSummary::setupPruneFileCacheSummaryDeserializer
    );

    protected static void setupPruneFileCacheSummaryDeserializer(ObjectDeserializer<PruneFileCacheSummary.Builder> op) {
        op.add(Builder::failedNodes, JsonpDeserializer.integerDeserializer(), "failed_nodes");
        op.add(Builder::successfulNodes, JsonpDeserializer.integerDeserializer(), "successful_nodes");
        op.add(Builder::totalCacheCapacity, JsonpDeserializer.longDeserializer(), "total_cache_capacity");
        op.add(Builder::totalNodesTargeted, JsonpDeserializer.integerDeserializer(), "total_nodes_targeted");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Integer.hashCode(this.failedNodes);
        result = 31 * result + Integer.hashCode(this.successfulNodes);
        result = 31 * result + Long.hashCode(this.totalCacheCapacity);
        result = 31 * result + Integer.hashCode(this.totalNodesTargeted);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        PruneFileCacheSummary other = (PruneFileCacheSummary) o;
        return this.failedNodes == other.failedNodes
            && this.successfulNodes == other.successfulNodes
            && this.totalCacheCapacity == other.totalCacheCapacity
            && this.totalNodesTargeted == other.totalNodesTargeted;
    }
}
