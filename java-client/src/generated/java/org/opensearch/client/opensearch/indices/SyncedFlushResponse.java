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

package org.opensearch.client.opensearch.indices;

import jakarta.json.stream.JsonGenerator;
import java.util.HashMap;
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
import org.opensearch.client.opensearch._types.ShardStatistics;
import org.opensearch.client.opensearch.indices.synced_flush.SyncedFlushIndexResult;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: indices.synced_flush.Response

/**
 * The result of a synced flush. In OpenSearch 1.x, the response also contains a per-index result keyed by index name. In OpenSearch 2.0 and
 * later, synced flush performs a regular flush and returns only <code>_shards</code>.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class SyncedFlushResponse implements PlainJsonSerializable, ToCopyableBuilder<SyncedFlushResponse.Builder, SyncedFlushResponse> {

    @Nonnull
    private final Map<String, SyncedFlushIndexResult> metadata;

    @Nonnull
    private final ShardStatistics shards;

    // ---------------------------------------------------------------------------------------------

    private SyncedFlushResponse(Builder builder) {
        this.metadata = ApiTypeHelper.unmodifiable(builder.metadata);
        this.shards = ApiTypeHelper.requireNonNull(builder.shards, this, "shards");
    }

    public static SyncedFlushResponse of(Function<SyncedFlushResponse.Builder, ObjectBuilder<SyncedFlushResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The synced flush result for a single index.
     */
    @Nonnull
    public final Map<String, SyncedFlushIndexResult> metadata() {
        return this.metadata;
    }

    /**
     * Required - API name: {@code _shards}
     */
    @Nonnull
    public final ShardStatistics shards() {
        return this.shards;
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
        for (Map.Entry<String, SyncedFlushIndexResult> item0 : this.metadata.entrySet()) {
            generator.writeKey(item0.getKey());
            item0.getValue().serialize(generator, mapper);
        }
        generator.writeKey("_shards");
        this.shards.serialize(generator, mapper);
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
     * Builder for {@link SyncedFlushResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, SyncedFlushResponse> {
        @Nullable
        private Map<String, SyncedFlushIndexResult> metadata;
        private ShardStatistics shards;

        public Builder() {}

        private Builder(SyncedFlushResponse o) {
            this.metadata = _mapCopy(o.metadata);
            this.shards = o.shards;
        }

        private Builder(Builder o) {
            this.metadata = _mapCopy(o.metadata);
            this.shards = o.shards;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The synced flush result for a single index.
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>metadata</code>.
         * </p>
         */
        @Nonnull
        public final Builder metadata(Map<String, SyncedFlushIndexResult> map) {
            this.metadata = _mapPutAll(this.metadata, map);
            return this;
        }

        /**
         * The synced flush result for a single index.
         *
         * <p>
         * Adds an entry to <code>metadata</code>.
         * </p>
         */
        @Nonnull
        public final Builder metadata(String key, SyncedFlushIndexResult value) {
            this.metadata = _mapPut(this.metadata, key, value);
            return this;
        }

        /**
         * The synced flush result for a single index.
         *
         * <p>
         * Adds a value to <code>metadata</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder metadata(String key, Function<SyncedFlushIndexResult.Builder, ObjectBuilder<SyncedFlushIndexResult>> fn) {
            return metadata(key, fn.apply(new SyncedFlushIndexResult.Builder()).build());
        }

        /**
         * Required - API name: {@code _shards}
         */
        @Nonnull
        public final Builder shards(ShardStatistics value) {
            this.shards = value;
            return this;
        }

        /**
         * Required - API name: {@code _shards}
         */
        @Nonnull
        public final Builder shards(Function<ShardStatistics.Builder, ObjectBuilder<ShardStatistics>> fn) {
            return shards(fn.apply(new ShardStatistics.Builder()).build());
        }

        /**
         * Builds a {@link SyncedFlushResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public SyncedFlushResponse build() {
            _checkSingleUse();

            return new SyncedFlushResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link SyncedFlushResponse}
     */
    public static final JsonpDeserializer<SyncedFlushResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        SyncedFlushResponse::setupSyncedFlushResponseDeserializer
    );

    protected static void setupSyncedFlushResponseDeserializer(ObjectDeserializer<SyncedFlushResponse.Builder> op) {
        op.add(Builder::shards, ShardStatistics._DESERIALIZER, "_shards");
        op.setUnknownFieldHandler((builder, name, parser, mapper) -> {
            if (builder.metadata == null) {
                builder.metadata = new HashMap<>();
            }
            builder.metadata.put(name, SyncedFlushIndexResult._DESERIALIZER.deserialize(parser, mapper));
        });
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.metadata);
        result = 31 * result + this.shards.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        SyncedFlushResponse other = (SyncedFlushResponse) o;
        return Objects.equals(this.metadata, other.metadata) && this.shards.equals(other.shards);
    }
}
