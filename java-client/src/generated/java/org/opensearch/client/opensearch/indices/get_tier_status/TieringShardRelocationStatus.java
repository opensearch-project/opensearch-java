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

// typedef: indices.get_tier_status.TieringShardRelocationStatus

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class TieringShardRelocationStatus
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<TieringShardRelocationStatus.Builder, TieringShardRelocationStatus> {

    @Nonnull
    private final String relocatingNodeId;

    private final int sourceShardId;

    // ---------------------------------------------------------------------------------------------

    private TieringShardRelocationStatus(Builder builder) {
        this.relocatingNodeId = ApiTypeHelper.requireNonNull(builder.relocatingNodeId, this, "relocatingNodeId");
        this.sourceShardId = ApiTypeHelper.requireNonNull(builder.sourceShardId, this, "sourceShardId");
    }

    public static TieringShardRelocationStatus of(
        Function<TieringShardRelocationStatus.Builder, ObjectBuilder<TieringShardRelocationStatus>> fn
    ) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The ID of the node that the shard is relocating to.
     * <p>
     * API name: {@code relocating_node_id}
     * </p>
     */
    @Nonnull
    public final String relocatingNodeId() {
        return this.relocatingNodeId;
    }

    /**
     * Required - The number of the shard being relocated.
     * <p>
     * API name: {@code source_shard_id}
     * </p>
     */
    public final int sourceShardId() {
        return this.sourceShardId;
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
        generator.writeKey("relocating_node_id");
        generator.write(this.relocatingNodeId);

        generator.writeKey("source_shard_id");
        generator.write(this.sourceShardId);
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
     * Builder for {@link TieringShardRelocationStatus}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, TieringShardRelocationStatus> {
        private String relocatingNodeId;
        private Integer sourceShardId;

        public Builder() {}

        private Builder(TieringShardRelocationStatus o) {
            this.relocatingNodeId = o.relocatingNodeId;
            this.sourceShardId = o.sourceShardId;
        }

        private Builder(Builder o) {
            this.relocatingNodeId = o.relocatingNodeId;
            this.sourceShardId = o.sourceShardId;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The ID of the node that the shard is relocating to.
         * <p>
         * API name: {@code relocating_node_id}
         * </p>
         */
        @Nonnull
        public final Builder relocatingNodeId(String value) {
            this.relocatingNodeId = value;
            return this;
        }

        /**
         * Required - The number of the shard being relocated.
         * <p>
         * API name: {@code source_shard_id}
         * </p>
         */
        @Nonnull
        public final Builder sourceShardId(int value) {
            this.sourceShardId = value;
            return this;
        }

        /**
         * Builds a {@link TieringShardRelocationStatus}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public TieringShardRelocationStatus build() {
            _checkSingleUse();

            return new TieringShardRelocationStatus(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link TieringShardRelocationStatus}
     */
    public static final JsonpDeserializer<TieringShardRelocationStatus> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        TieringShardRelocationStatus::setupTieringShardRelocationStatusDeserializer
    );

    protected static void setupTieringShardRelocationStatusDeserializer(ObjectDeserializer<TieringShardRelocationStatus.Builder> op) {
        op.add(Builder::relocatingNodeId, JsonpDeserializer.stringDeserializer(), "relocating_node_id");
        op.add(Builder::sourceShardId, JsonpDeserializer.integerDeserializer(), "source_shard_id");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.relocatingNodeId.hashCode();
        result = 31 * result + Integer.hashCode(this.sourceShardId);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        TieringShardRelocationStatus other = (TieringShardRelocationStatus) o;
        return this.relocatingNodeId.equals(other.relocatingNodeId) && this.sourceShardId == other.sourceShardId;
    }
}
