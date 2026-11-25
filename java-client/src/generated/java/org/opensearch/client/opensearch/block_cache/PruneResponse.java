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

package org.opensearch.client.opensearch.block_cache;

import jakarta.json.stream.JsonGenerator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.opensearch.block_cache.prune.PruneBlockCacheFailure;
import org.opensearch.client.opensearch.block_cache.prune.PruneBlockCacheNode;
import org.opensearch.client.opensearch.block_cache.prune.PruneBlockCacheSummary;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: block_cache.prune.Response

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class PruneResponse implements PlainJsonSerializable, ToCopyableBuilder<PruneResponse.Builder, PruneResponse> {

    private final boolean acknowledged;

    @Nonnull
    private final List<PruneBlockCacheFailure> failures;

    @Nonnull
    private final Map<String, PruneBlockCacheNode> nodes;

    @Nonnull
    private final PruneBlockCacheSummary summary;

    // ---------------------------------------------------------------------------------------------

    private PruneResponse(Builder builder) {
        this.acknowledged = ApiTypeHelper.requireNonNull(builder.acknowledged, this, "acknowledged");
        this.failures = ApiTypeHelper.unmodifiable(builder.failures);
        this.nodes = ApiTypeHelper.unmodifiableRequired(builder.nodes, this, "nodes");
        this.summary = ApiTypeHelper.requireNonNull(builder.summary, this, "summary");
    }

    public static PruneResponse of(Function<PruneResponse.Builder, ObjectBuilder<PruneResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - Whether the prune request was acknowledged.
     * <p>
     * API name: {@code acknowledged}
     * </p>
     */
    public final boolean acknowledged() {
        return this.acknowledged;
    }

    /**
     * Nodes on which the prune operation failed. This property is omitted when there are no failures.
     * <p>
     * API name: {@code failures}
     * </p>
     */
    @Nonnull
    public final List<PruneBlockCacheFailure> failures() {
        return this.failures;
    }

    /**
     * Required - Successful node responses, keyed by node ID.
     * <p>
     * API name: {@code nodes}
     * </p>
     */
    @Nonnull
    public final Map<String, PruneBlockCacheNode> nodes() {
        return this.nodes;
    }

    /**
     * Required - API name: {@code summary}
     */
    @Nonnull
    public final PruneBlockCacheSummary summary() {
        return this.summary;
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
        generator.writeKey("acknowledged");
        generator.write(this.acknowledged);

        if (ApiTypeHelper.isDefined(this.failures)) {
            generator.writeKey("failures");
            generator.writeStartArray();
            for (PruneBlockCacheFailure item0 : this.failures) {
                item0.serialize(generator, mapper);
            }
            generator.writeEnd();
        }

        generator.writeKey("nodes");
        generator.writeStartObject();
        for (Map.Entry<String, PruneBlockCacheNode> item0 : this.nodes.entrySet()) {
            generator.writeKey(item0.getKey());
            item0.getValue().serialize(generator, mapper);
        }
        generator.writeEnd();

        generator.writeKey("summary");
        this.summary.serialize(generator, mapper);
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
     * Builder for {@link PruneResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, PruneResponse> {
        private Boolean acknowledged;
        @Nullable
        private List<PruneBlockCacheFailure> failures;
        private Map<String, PruneBlockCacheNode> nodes;
        private PruneBlockCacheSummary summary;

        public Builder() {}

        private Builder(PruneResponse o) {
            this.acknowledged = o.acknowledged;
            this.failures = _listCopy(o.failures);
            this.nodes = _mapCopy(o.nodes);
            this.summary = o.summary;
        }

        private Builder(Builder o) {
            this.acknowledged = o.acknowledged;
            this.failures = _listCopy(o.failures);
            this.nodes = _mapCopy(o.nodes);
            this.summary = o.summary;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - Whether the prune request was acknowledged.
         * <p>
         * API name: {@code acknowledged}
         * </p>
         */
        @Nonnull
        public final Builder acknowledged(boolean value) {
            this.acknowledged = value;
            return this;
        }

        /**
         * Nodes on which the prune operation failed. This property is omitted when there are no failures.
         * <p>
         * API name: {@code failures}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>failures</code>.
         * </p>
         */
        @Nonnull
        public final Builder failures(List<PruneBlockCacheFailure> list) {
            this.failures = _listAddAll(this.failures, list);
            return this;
        }

        /**
         * Nodes on which the prune operation failed. This property is omitted when there are no failures.
         * <p>
         * API name: {@code failures}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>failures</code>.
         * </p>
         */
        @Nonnull
        public final Builder failures(PruneBlockCacheFailure value, PruneBlockCacheFailure... values) {
            this.failures = _listAdd(this.failures, value, values);
            return this;
        }

        /**
         * Nodes on which the prune operation failed. This property is omitted when there are no failures.
         * <p>
         * API name: {@code failures}
         * </p>
         *
         * <p>
         * Adds a value to <code>failures</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder failures(Function<PruneBlockCacheFailure.Builder, ObjectBuilder<PruneBlockCacheFailure>> fn) {
            return failures(fn.apply(new PruneBlockCacheFailure.Builder()).build());
        }

        /**
         * Required - Successful node responses, keyed by node ID.
         * <p>
         * API name: {@code nodes}
         * </p>
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>nodes</code>.
         * </p>
         */
        @Nonnull
        public final Builder nodes(Map<String, PruneBlockCacheNode> map) {
            this.nodes = _mapPutAll(this.nodes, map);
            return this;
        }

        /**
         * Required - Successful node responses, keyed by node ID.
         * <p>
         * API name: {@code nodes}
         * </p>
         *
         * <p>
         * Adds an entry to <code>nodes</code>.
         * </p>
         */
        @Nonnull
        public final Builder nodes(String key, PruneBlockCacheNode value) {
            this.nodes = _mapPut(this.nodes, key, value);
            return this;
        }

        /**
         * Required - Successful node responses, keyed by node ID.
         * <p>
         * API name: {@code nodes}
         * </p>
         *
         * <p>
         * Adds a value to <code>nodes</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder nodes(String key, Function<PruneBlockCacheNode.Builder, ObjectBuilder<PruneBlockCacheNode>> fn) {
            return nodes(key, fn.apply(new PruneBlockCacheNode.Builder()).build());
        }

        /**
         * Required - API name: {@code summary}
         */
        @Nonnull
        public final Builder summary(PruneBlockCacheSummary value) {
            this.summary = value;
            return this;
        }

        /**
         * Required - API name: {@code summary}
         */
        @Nonnull
        public final Builder summary(Function<PruneBlockCacheSummary.Builder, ObjectBuilder<PruneBlockCacheSummary>> fn) {
            return summary(fn.apply(new PruneBlockCacheSummary.Builder()).build());
        }

        /**
         * Builds a {@link PruneResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public PruneResponse build() {
            _checkSingleUse();

            return new PruneResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link PruneResponse}
     */
    public static final JsonpDeserializer<PruneResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        PruneResponse::setupPruneResponseDeserializer
    );

    protected static void setupPruneResponseDeserializer(ObjectDeserializer<PruneResponse.Builder> op) {
        op.add(Builder::acknowledged, JsonpDeserializer.booleanDeserializer(), "acknowledged");
        op.add(Builder::failures, JsonpDeserializer.arrayDeserializer(PruneBlockCacheFailure._DESERIALIZER), "failures");
        op.add(Builder::nodes, JsonpDeserializer.stringMapDeserializer(PruneBlockCacheNode._DESERIALIZER), "nodes");
        op.add(Builder::summary, PruneBlockCacheSummary._DESERIALIZER, "summary");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Boolean.hashCode(this.acknowledged);
        result = 31 * result + Objects.hashCode(this.failures);
        result = 31 * result + this.nodes.hashCode();
        result = 31 * result + this.summary.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        PruneResponse other = (PruneResponse) o;
        return this.acknowledged == other.acknowledged
            && Objects.equals(this.failures, other.failures)
            && this.nodes.equals(other.nodes)
            && this.summary.equals(other.summary);
    }
}
