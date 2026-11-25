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

// typedef: indices.get_tier_status.TieringStatus

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class TieringStatus implements PlainJsonSerializable, ToCopyableBuilder<TieringStatus.Builder, TieringStatus> {

    @Nonnull
    private final String index;

    @Nonnull
    private final TieringShardLevelStatus shardLevelStatus;

    @Nonnull
    private final String source;

    private final long startTime;

    @Nonnull
    private final String state;

    @Nonnull
    private final String target;

    // ---------------------------------------------------------------------------------------------

    private TieringStatus(Builder builder) {
        this.index = ApiTypeHelper.requireNonNull(builder.index, this, "index");
        this.shardLevelStatus = ApiTypeHelper.requireNonNull(builder.shardLevelStatus, this, "shardLevelStatus");
        this.source = ApiTypeHelper.requireNonNull(builder.source, this, "source");
        this.startTime = ApiTypeHelper.requireNonNull(builder.startTime, this, "startTime");
        this.state = ApiTypeHelper.requireNonNull(builder.state, this, "state");
        this.target = ApiTypeHelper.requireNonNull(builder.target, this, "target");
    }

    public static TieringStatus of(Function<TieringStatus.Builder, ObjectBuilder<TieringStatus>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The name of the index being tiered.
     * <p>
     * API name: {@code index}
     * </p>
     */
    @Nonnull
    public final String index() {
        return this.index;
    }

    /**
     * Required - The progress of the tiering operation across the index's shards.
     * <p>
     * API name: {@code shard_level_status}
     * </p>
     */
    @Nonnull
    public final TieringShardLevelStatus shardLevelStatus() {
        return this.shardLevelStatus;
    }

    /**
     * Required - The tier the index is moving from.
     * <p>
     * API name: {@code source}
     * </p>
     */
    @Nonnull
    public final String source() {
        return this.source;
    }

    /**
     * Required - The time the tiering operation started.
     * <p>
     * API name: {@code start_time}
     * </p>
     */
    public final long startTime() {
        return this.startTime;
    }

    /**
     * Required - The current state of the tiering operation.
     * <p>
     * API name: {@code state}
     * </p>
     */
    @Nonnull
    public final String state() {
        return this.state;
    }

    /**
     * Required - The tier the index is moving to.
     * <p>
     * API name: {@code target}
     * </p>
     */
    @Nonnull
    public final String target() {
        return this.target;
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
        generator.writeKey("index");
        generator.write(this.index);

        generator.writeKey("shard_level_status");
        this.shardLevelStatus.serialize(generator, mapper);

        generator.writeKey("source");
        generator.write(this.source);

        generator.writeKey("start_time");
        generator.write(this.startTime);

        generator.writeKey("state");
        generator.write(this.state);

        generator.writeKey("target");
        generator.write(this.target);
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
     * Builder for {@link TieringStatus}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, TieringStatus> {
        private String index;
        private TieringShardLevelStatus shardLevelStatus;
        private String source;
        private Long startTime;
        private String state;
        private String target;

        public Builder() {}

        private Builder(TieringStatus o) {
            this.index = o.index;
            this.shardLevelStatus = o.shardLevelStatus;
            this.source = o.source;
            this.startTime = o.startTime;
            this.state = o.state;
            this.target = o.target;
        }

        private Builder(Builder o) {
            this.index = o.index;
            this.shardLevelStatus = o.shardLevelStatus;
            this.source = o.source;
            this.startTime = o.startTime;
            this.state = o.state;
            this.target = o.target;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The name of the index being tiered.
         * <p>
         * API name: {@code index}
         * </p>
         */
        @Nonnull
        public final Builder index(String value) {
            this.index = value;
            return this;
        }

        /**
         * Required - The progress of the tiering operation across the index's shards.
         * <p>
         * API name: {@code shard_level_status}
         * </p>
         */
        @Nonnull
        public final Builder shardLevelStatus(TieringShardLevelStatus value) {
            this.shardLevelStatus = value;
            return this;
        }

        /**
         * Required - The progress of the tiering operation across the index's shards.
         * <p>
         * API name: {@code shard_level_status}
         * </p>
         */
        @Nonnull
        public final Builder shardLevelStatus(Function<TieringShardLevelStatus.Builder, ObjectBuilder<TieringShardLevelStatus>> fn) {
            return shardLevelStatus(fn.apply(new TieringShardLevelStatus.Builder()).build());
        }

        /**
         * Required - The tier the index is moving from.
         * <p>
         * API name: {@code source}
         * </p>
         */
        @Nonnull
        public final Builder source(String value) {
            this.source = value;
            return this;
        }

        /**
         * Required - The time the tiering operation started.
         * <p>
         * API name: {@code start_time}
         * </p>
         */
        @Nonnull
        public final Builder startTime(long value) {
            this.startTime = value;
            return this;
        }

        /**
         * Required - The current state of the tiering operation.
         * <p>
         * API name: {@code state}
         * </p>
         */
        @Nonnull
        public final Builder state(String value) {
            this.state = value;
            return this;
        }

        /**
         * Required - The tier the index is moving to.
         * <p>
         * API name: {@code target}
         * </p>
         */
        @Nonnull
        public final Builder target(String value) {
            this.target = value;
            return this;
        }

        /**
         * Builds a {@link TieringStatus}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public TieringStatus build() {
            _checkSingleUse();

            return new TieringStatus(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link TieringStatus}
     */
    public static final JsonpDeserializer<TieringStatus> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        TieringStatus::setupTieringStatusDeserializer
    );

    protected static void setupTieringStatusDeserializer(ObjectDeserializer<TieringStatus.Builder> op) {
        op.add(Builder::index, JsonpDeserializer.stringDeserializer(), "index");
        op.add(Builder::shardLevelStatus, TieringShardLevelStatus._DESERIALIZER, "shard_level_status");
        op.add(Builder::source, JsonpDeserializer.stringDeserializer(), "source");
        op.add(Builder::startTime, JsonpDeserializer.longDeserializer(), "start_time");
        op.add(Builder::state, JsonpDeserializer.stringDeserializer(), "state");
        op.add(Builder::target, JsonpDeserializer.stringDeserializer(), "target");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.index.hashCode();
        result = 31 * result + this.shardLevelStatus.hashCode();
        result = 31 * result + this.source.hashCode();
        result = 31 * result + Long.hashCode(this.startTime);
        result = 31 * result + this.state.hashCode();
        result = 31 * result + this.target.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        TieringStatus other = (TieringStatus) o;
        return this.index.equals(other.index)
            && this.shardLevelStatus.equals(other.shardLevelStatus)
            && this.source.equals(other.source)
            && this.startTime == other.startTime
            && this.state.equals(other.state)
            && this.target.equals(other.target);
    }
}
