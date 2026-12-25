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

package org.opensearch.client.opensearch.block_cache.prune;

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

// typedef: block_cache.prune.PruneBlockCacheFailure

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class PruneBlockCacheFailure
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<PruneBlockCacheFailure.Builder, PruneBlockCacheFailure> {

    @Nonnull
    private final String nodeId;

    @Nonnull
    private final String reason;

    // ---------------------------------------------------------------------------------------------

    private PruneBlockCacheFailure(Builder builder) {
        this.nodeId = ApiTypeHelper.requireNonNull(builder.nodeId, this, "nodeId");
        this.reason = ApiTypeHelper.requireNonNull(builder.reason, this, "reason");
    }

    public static PruneBlockCacheFailure of(Function<PruneBlockCacheFailure.Builder, ObjectBuilder<PruneBlockCacheFailure>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The ID of the node on which the operation failed.
     * <p>
     * API name: {@code node_id}
     * </p>
     */
    @Nonnull
    public final String nodeId() {
        return this.nodeId;
    }

    /**
     * Required - The detailed failure message.
     * <p>
     * API name: {@code reason}
     * </p>
     */
    @Nonnull
    public final String reason() {
        return this.reason;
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
        generator.writeKey("node_id");
        generator.write(this.nodeId);

        generator.writeKey("reason");
        generator.write(this.reason);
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
     * Builder for {@link PruneBlockCacheFailure}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, PruneBlockCacheFailure> {
        private String nodeId;
        private String reason;

        public Builder() {}

        private Builder(PruneBlockCacheFailure o) {
            this.nodeId = o.nodeId;
            this.reason = o.reason;
        }

        private Builder(Builder o) {
            this.nodeId = o.nodeId;
            this.reason = o.reason;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The ID of the node on which the operation failed.
         * <p>
         * API name: {@code node_id}
         * </p>
         */
        @Nonnull
        public final Builder nodeId(String value) {
            this.nodeId = value;
            return this;
        }

        /**
         * Required - The detailed failure message.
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
         * Builds a {@link PruneBlockCacheFailure}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public PruneBlockCacheFailure build() {
            _checkSingleUse();

            return new PruneBlockCacheFailure(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link PruneBlockCacheFailure}
     */
    public static final JsonpDeserializer<PruneBlockCacheFailure> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        PruneBlockCacheFailure::setupPruneBlockCacheFailureDeserializer
    );

    protected static void setupPruneBlockCacheFailureDeserializer(ObjectDeserializer<PruneBlockCacheFailure.Builder> op) {
        op.add(Builder::nodeId, JsonpDeserializer.stringDeserializer(), "node_id");
        op.add(Builder::reason, JsonpDeserializer.stringDeserializer(), "reason");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.nodeId.hashCode();
        result = 31 * result + this.reason.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        PruneBlockCacheFailure other = (PruneBlockCacheFailure) o;
        return this.nodeId.equals(other.nodeId) && this.reason.equals(other.reason);
    }
}
