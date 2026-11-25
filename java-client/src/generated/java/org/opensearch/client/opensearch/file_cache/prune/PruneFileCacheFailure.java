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

// typedef: file_cache.prune.PruneFileCacheFailure

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class PruneFileCacheFailure
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<PruneFileCacheFailure.Builder, PruneFileCacheFailure> {

    @Nullable
    private final String causedBy;

    @Nonnull
    private final String nodeId;

    @Nonnull
    private final String reason;

    // ---------------------------------------------------------------------------------------------

    private PruneFileCacheFailure(Builder builder) {
        this.causedBy = builder.causedBy;
        this.nodeId = ApiTypeHelper.requireNonNull(builder.nodeId, this, "nodeId");
        this.reason = ApiTypeHelper.requireNonNull(builder.reason, this, "reason");
    }

    public static PruneFileCacheFailure of(Function<PruneFileCacheFailure.Builder, ObjectBuilder<PruneFileCacheFailure>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The simple class name of the underlying cause, or <code>null</code> when no cause is available.
     * <p>
     * API name: {@code caused_by}
     * </p>
     */
    @Nullable
    public final String causedBy() {
        return this.causedBy;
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
        if (this.causedBy != null) {
            generator.writeKey("caused_by");
            generator.write(this.causedBy);
        }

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
     * Builder for {@link PruneFileCacheFailure}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, PruneFileCacheFailure> {
        @Nullable
        private String causedBy;
        private String nodeId;
        private String reason;

        public Builder() {}

        private Builder(PruneFileCacheFailure o) {
            this.causedBy = o.causedBy;
            this.nodeId = o.nodeId;
            this.reason = o.reason;
        }

        private Builder(Builder o) {
            this.causedBy = o.causedBy;
            this.nodeId = o.nodeId;
            this.reason = o.reason;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The simple class name of the underlying cause, or <code>null</code> when no cause is available.
         * <p>
         * API name: {@code caused_by}
         * </p>
         */
        @Nonnull
        public final Builder causedBy(@Nullable String value) {
            this.causedBy = value;
            return this;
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
         * Builds a {@link PruneFileCacheFailure}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public PruneFileCacheFailure build() {
            _checkSingleUse();

            return new PruneFileCacheFailure(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link PruneFileCacheFailure}
     */
    public static final JsonpDeserializer<PruneFileCacheFailure> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        PruneFileCacheFailure::setupPruneFileCacheFailureDeserializer
    );

    protected static void setupPruneFileCacheFailureDeserializer(ObjectDeserializer<PruneFileCacheFailure.Builder> op) {
        op.add(Builder::causedBy, JsonpDeserializer.stringDeserializer(), "caused_by");
        op.add(Builder::nodeId, JsonpDeserializer.stringDeserializer(), "node_id");
        op.add(Builder::reason, JsonpDeserializer.stringDeserializer(), "reason");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.causedBy);
        result = 31 * result + this.nodeId.hashCode();
        result = 31 * result + this.reason.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        PruneFileCacheFailure other = (PruneFileCacheFailure) o;
        return Objects.equals(this.causedBy, other.causedBy) && this.nodeId.equals(other.nodeId) && this.reason.equals(other.reason);
    }
}
