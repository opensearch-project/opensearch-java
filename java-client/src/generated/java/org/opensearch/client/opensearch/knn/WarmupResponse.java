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

package org.opensearch.client.opensearch.knn;

import jakarta.json.stream.JsonGenerator;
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
import org.opensearch.client.opensearch._types.ShardsOperationResponseBase;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: knn.warmup.Response

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class WarmupResponse extends ShardsOperationResponseBase implements ToCopyableBuilder<WarmupResponse.Builder, WarmupResponse> {

    @Nonnull
    private final Map<String, KnnWarmupIndexStats> indices;

    // ---------------------------------------------------------------------------------------------

    private WarmupResponse(Builder builder) {
        super(builder);
        this.indices = ApiTypeHelper.unmodifiable(builder.indices);
    }

    public static WarmupResponse of(Function<WarmupResponse.Builder, ObjectBuilder<WarmupResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Per-index warmup details, keyed by index name. Present when at least one targeted index produced a shard result.
     * <p>
     * API name: {@code indices}
     * </p>
     */
    @Nonnull
    public final Map<String, KnnWarmupIndexStats> indices() {
        return this.indices;
    }

    protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {
        super.serializeInternal(generator, mapper);
        if (ApiTypeHelper.isDefined(this.indices)) {
            generator.writeKey("indices");
            generator.writeStartObject();
            for (Map.Entry<String, KnnWarmupIndexStats> item0 : this.indices.entrySet()) {
                generator.writeKey(item0.getKey());
                item0.getValue().serialize(generator, mapper);
            }
            generator.writeEnd();
        }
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
     * Builder for {@link WarmupResponse}.
     */
    public static class Builder extends ShardsOperationResponseBase.AbstractBuilder<Builder>
        implements
            CopyableBuilder<Builder, WarmupResponse> {
        @Nullable
        private Map<String, KnnWarmupIndexStats> indices;

        public Builder() {}

        private Builder(WarmupResponse o) {
            super(o);
            this.indices = _mapCopy(o.indices);
        }

        private Builder(Builder o) {
            super(o);
            this.indices = _mapCopy(o.indices);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        @Override
        @Nonnull
        protected Builder self() {
            return this;
        }

        /**
         * Per-index warmup details, keyed by index name. Present when at least one targeted index produced a shard result.
         * <p>
         * API name: {@code indices}
         * </p>
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>indices</code>.
         * </p>
         */
        @Nonnull
        public final Builder indices(Map<String, KnnWarmupIndexStats> map) {
            this.indices = _mapPutAll(this.indices, map);
            return this;
        }

        /**
         * Per-index warmup details, keyed by index name. Present when at least one targeted index produced a shard result.
         * <p>
         * API name: {@code indices}
         * </p>
         *
         * <p>
         * Adds an entry to <code>indices</code>.
         * </p>
         */
        @Nonnull
        public final Builder indices(String key, KnnWarmupIndexStats value) {
            this.indices = _mapPut(this.indices, key, value);
            return this;
        }

        /**
         * Per-index warmup details, keyed by index name. Present when at least one targeted index produced a shard result.
         * <p>
         * API name: {@code indices}
         * </p>
         *
         * <p>
         * Adds a value to <code>indices</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder indices(String key, Function<KnnWarmupIndexStats.Builder, ObjectBuilder<KnnWarmupIndexStats>> fn) {
            return indices(key, fn.apply(new KnnWarmupIndexStats.Builder()).build());
        }

        /**
         * Builds a {@link WarmupResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public WarmupResponse build() {
            _checkSingleUse();

            return new WarmupResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link WarmupResponse}
     */
    public static final JsonpDeserializer<WarmupResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        WarmupResponse::setupWarmupResponseDeserializer
    );

    protected static void setupWarmupResponseDeserializer(ObjectDeserializer<WarmupResponse.Builder> op) {
        setupShardsOperationResponseBaseDeserializer(op);
        op.add(Builder::indices, JsonpDeserializer.stringMapDeserializer(KnnWarmupIndexStats._DESERIALIZER), "indices");
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(this.indices);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        WarmupResponse other = (WarmupResponse) o;
        return Objects.equals(this.indices, other.indices);
    }
}
