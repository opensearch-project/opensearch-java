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

package org.opensearch.client.opensearch.indices.get_tier_status;

import jakarta.json.stream.JsonGenerator;
import java.util.List;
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
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: indices.get_tier_status.TieringShardLevelStatus

/**
 * Shard-level counters of a tiering operation.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class TieringShardLevelStatus
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<TieringShardLevelStatus.Builder, TieringShardLevelStatus> {

    private final int pending;

    private final int running;

    @Nonnull
    private final List<TieringShardRelocationStatus> shardRelocationStatus;

    private final int succeeded;

    private final int total;

    // ---------------------------------------------------------------------------------------------

    private TieringShardLevelStatus(Builder builder) {
        this.pending = ApiTypeHelper.requireNonNull(builder.pending, this, "pending");
        this.running = ApiTypeHelper.requireNonNull(builder.running, this, "running");
        this.shardRelocationStatus = ApiTypeHelper.unmodifiable(builder.shardRelocationStatus);
        this.succeeded = ApiTypeHelper.requireNonNull(builder.succeeded, this, "succeeded");
        this.total = ApiTypeHelper.requireNonNull(builder.total, this, "total");
    }

    public static TieringShardLevelStatus of(Function<TieringShardLevelStatus.Builder, ObjectBuilder<TieringShardLevelStatus>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The number of shard copies waiting to be tiered.
     * <p>
     * API name: {@code pending}
     * </p>
     */
    public final int pending() {
        return this.pending;
    }

    /**
     * Required - The number of shard copies that are tiering.
     * <p>
     * API name: {@code running}
     * </p>
     */
    public final int running() {
        return this.running;
    }

    /**
     * The shards that are relocating. Returned only when <code>detailed</code> is <code>true</code> and at least one shard is relocating.
     * <p>
     * API name: {@code shard_relocation_status}
     * </p>
     */
    @Nonnull
    public final List<TieringShardRelocationStatus> shardRelocationStatus() {
        return this.shardRelocationStatus;
    }

    /**
     * Required - The number of shard copies that have completed tiering.
     * <p>
     * API name: {@code succeeded}
     * </p>
     */
    public final int succeeded() {
        return this.succeeded;
    }

    /**
     * Required - The total number of shard copies (primaries and replicas) of the index.
     * <p>
     * API name: {@code total}
     * </p>
     */
    public final int total() {
        return this.total;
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
        generator.writeKey("pending");
        generator.write(this.pending);

        generator.writeKey("running");
        generator.write(this.running);

        if (ApiTypeHelper.isDefined(this.shardRelocationStatus)) {
            generator.writeKey("shard_relocation_status");
            generator.writeStartArray();
            for (TieringShardRelocationStatus item0 : this.shardRelocationStatus) {
                item0.serialize(generator, mapper);
            }
            generator.writeEnd();
        }

        generator.writeKey("succeeded");
        generator.write(this.succeeded);

        generator.writeKey("total");
        generator.write(this.total);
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
     * Builder for {@link TieringShardLevelStatus}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, TieringShardLevelStatus> {
        private Integer pending;
        private Integer running;
        @Nullable
        private List<TieringShardRelocationStatus> shardRelocationStatus;
        private Integer succeeded;
        private Integer total;

        public Builder() {}

        private Builder(TieringShardLevelStatus o) {
            this.pending = o.pending;
            this.running = o.running;
            this.shardRelocationStatus = _listCopy(o.shardRelocationStatus);
            this.succeeded = o.succeeded;
            this.total = o.total;
        }

        private Builder(Builder o) {
            this.pending = o.pending;
            this.running = o.running;
            this.shardRelocationStatus = _listCopy(o.shardRelocationStatus);
            this.succeeded = o.succeeded;
            this.total = o.total;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The number of shard copies waiting to be tiered.
         * <p>
         * API name: {@code pending}
         * </p>
         */
        @Nonnull
        public final Builder pending(int value) {
            this.pending = value;
            return this;
        }

        /**
         * Required - The number of shard copies that are tiering.
         * <p>
         * API name: {@code running}
         * </p>
         */
        @Nonnull
        public final Builder running(int value) {
            this.running = value;
            return this;
        }

        /**
         * The shards that are relocating. Returned only when <code>detailed</code> is <code>true</code> and at least one shard is
         * relocating.
         * <p>
         * API name: {@code shard_relocation_status}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>shardRelocationStatus</code>.
         * </p>
         */
        @Nonnull
        public final Builder shardRelocationStatus(List<TieringShardRelocationStatus> list) {
            this.shardRelocationStatus = _listAddAll(this.shardRelocationStatus, list);
            return this;
        }

        /**
         * The shards that are relocating. Returned only when <code>detailed</code> is <code>true</code> and at least one shard is
         * relocating.
         * <p>
         * API name: {@code shard_relocation_status}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>shardRelocationStatus</code>.
         * </p>
         */
        @Nonnull
        public final Builder shardRelocationStatus(TieringShardRelocationStatus value, TieringShardRelocationStatus... values) {
            this.shardRelocationStatus = _listAdd(this.shardRelocationStatus, value, values);
            return this;
        }

        /**
         * The shards that are relocating. Returned only when <code>detailed</code> is <code>true</code> and at least one shard is
         * relocating.
         * <p>
         * API name: {@code shard_relocation_status}
         * </p>
         *
         * <p>
         * Adds a value to <code>shardRelocationStatus</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder shardRelocationStatus(
            Function<TieringShardRelocationStatus.Builder, ObjectBuilder<TieringShardRelocationStatus>> fn
        ) {
            return shardRelocationStatus(fn.apply(new TieringShardRelocationStatus.Builder()).build());
        }

        /**
         * Required - The number of shard copies that have completed tiering.
         * <p>
         * API name: {@code succeeded}
         * </p>
         */
        @Nonnull
        public final Builder succeeded(int value) {
            this.succeeded = value;
            return this;
        }

        /**
         * Required - The total number of shard copies (primaries and replicas) of the index.
         * <p>
         * API name: {@code total}
         * </p>
         */
        @Nonnull
        public final Builder total(int value) {
            this.total = value;
            return this;
        }

        /**
         * Builds a {@link TieringShardLevelStatus}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public TieringShardLevelStatus build() {
            _checkSingleUse();

            return new TieringShardLevelStatus(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link TieringShardLevelStatus}
     */
    public static final JsonpDeserializer<TieringShardLevelStatus> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        TieringShardLevelStatus::setupTieringShardLevelStatusDeserializer
    );

    protected static void setupTieringShardLevelStatusDeserializer(ObjectDeserializer<TieringShardLevelStatus.Builder> op) {
        op.add(Builder::pending, JsonpDeserializer.integerDeserializer(), "pending");
        op.add(Builder::running, JsonpDeserializer.integerDeserializer(), "running");
        op.add(
            Builder::shardRelocationStatus,
            JsonpDeserializer.arrayDeserializer(TieringShardRelocationStatus._DESERIALIZER),
            "shard_relocation_status"
        );
        op.add(Builder::succeeded, JsonpDeserializer.integerDeserializer(), "succeeded");
        op.add(Builder::total, JsonpDeserializer.integerDeserializer(), "total");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Integer.hashCode(this.pending);
        result = 31 * result + Integer.hashCode(this.running);
        result = 31 * result + Objects.hashCode(this.shardRelocationStatus);
        result = 31 * result + Integer.hashCode(this.succeeded);
        result = 31 * result + Integer.hashCode(this.total);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        TieringShardLevelStatus other = (TieringShardLevelStatus) o;
        return this.pending == other.pending
            && this.running == other.running
            && Objects.equals(this.shardRelocationStatus, other.shardRelocationStatus)
            && this.succeeded == other.succeeded
            && this.total == other.total;
    }
}
