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

package org.opensearch.client.opensearch.indices.synced_flush;

import jakarta.json.stream.JsonGenerator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.json.JsonData;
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

// typedef: indices.synced_flush.SyncedFlushShardFailure

/**
 * A shard copy that failed to sync.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class SyncedFlushShardFailure
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<SyncedFlushShardFailure.Builder, SyncedFlushShardFailure> {

    @Nonnull
    private final String reason;

    @Nonnull
    private final Map<String, JsonData> routing;

    private final int shard;

    // ---------------------------------------------------------------------------------------------

    private SyncedFlushShardFailure(Builder builder) {
        this.reason = ApiTypeHelper.requireNonNull(builder.reason, this, "reason");
        this.routing = ApiTypeHelper.unmodifiable(builder.routing);
        this.shard = ApiTypeHelper.requireNonNull(builder.shard, this, "shard");
    }

    public static SyncedFlushShardFailure of(Function<SyncedFlushShardFailure.Builder, ObjectBuilder<SyncedFlushShardFailure>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The reason the shard copy failed to sync.
     * <p>
     * API name: {@code reason}
     * </p>
     */
    @Nonnull
    public final String reason() {
        return this.reason;
    }

    /**
     * The routing of the shard copy.
     * <p>
     * API name: {@code routing}
     * </p>
     */
    @Nonnull
    public final Map<String, JsonData> routing() {
        return this.routing;
    }

    /**
     * Required - The shard number.
     * <p>
     * API name: {@code shard}
     * </p>
     */
    public final int shard() {
        return this.shard;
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
        generator.writeKey("reason");
        generator.write(this.reason);

        if (ApiTypeHelper.isDefined(this.routing)) {
            generator.writeKey("routing");
            generator.writeStartObject();
            for (Map.Entry<String, JsonData> item0 : this.routing.entrySet()) {
                generator.writeKey(item0.getKey());
                item0.getValue().serialize(generator, mapper);
            }
            generator.writeEnd();
        }

        generator.writeKey("shard");
        generator.write(this.shard);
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
     * Builder for {@link SyncedFlushShardFailure}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, SyncedFlushShardFailure> {
        private String reason;
        @Nullable
        private Map<String, JsonData> routing;
        private Integer shard;

        public Builder() {}

        private Builder(SyncedFlushShardFailure o) {
            this.reason = o.reason;
            this.routing = _mapCopy(o.routing);
            this.shard = o.shard;
        }

        private Builder(Builder o) {
            this.reason = o.reason;
            this.routing = _mapCopy(o.routing);
            this.shard = o.shard;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The reason the shard copy failed to sync.
         * <p>
         * API name: {@code reason}
         * </p>
         */
        @Nonnull
        public final Builder reason(String value) {
            this.reason = value;
            return this;
        }

        /**
         * The routing of the shard copy.
         * <p>
         * API name: {@code routing}
         * </p>
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>routing</code>.
         * </p>
         */
        @Nonnull
        public final Builder routing(Map<String, JsonData> map) {
            this.routing = _mapPutAll(this.routing, map);
            return this;
        }

        /**
         * The routing of the shard copy.
         * <p>
         * API name: {@code routing}
         * </p>
         *
         * <p>
         * Adds an entry to <code>routing</code>.
         * </p>
         */
        @Nonnull
        public final Builder routing(String key, JsonData value) {
            this.routing = _mapPut(this.routing, key, value);
            return this;
        }

        /**
         * Required - The shard number.
         * <p>
         * API name: {@code shard}
         * </p>
         */
        @Nonnull
        public final Builder shard(int value) {
            this.shard = value;
            return this;
        }

        /**
         * Builds a {@link SyncedFlushShardFailure}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public SyncedFlushShardFailure build() {
            _checkSingleUse();

            return new SyncedFlushShardFailure(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link SyncedFlushShardFailure}
     */
    public static final JsonpDeserializer<SyncedFlushShardFailure> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        SyncedFlushShardFailure::setupSyncedFlushShardFailureDeserializer
    );

    protected static void setupSyncedFlushShardFailureDeserializer(ObjectDeserializer<SyncedFlushShardFailure.Builder> op) {
        op.add(Builder::reason, JsonpDeserializer.stringDeserializer(), "reason");
        op.add(Builder::routing, JsonpDeserializer.stringMapDeserializer(JsonData._DESERIALIZER), "routing");
        op.add(Builder::shard, JsonpDeserializer.integerDeserializer(), "shard");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.reason.hashCode();
        result = 31 * result + Objects.hashCode(this.routing);
        result = 31 * result + Integer.hashCode(this.shard);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        SyncedFlushShardFailure other = (SyncedFlushShardFailure) o;
        return this.reason.equals(other.reason) && Objects.equals(this.routing, other.routing) && this.shard == other.shard;
    }
}
