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

package org.opensearch.client.opensearch.indices.list_tier_status;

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
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: indices.list_tier_status.TieringStatusRecord

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class TieringStatusRecord implements PlainJsonSerializable, ToCopyableBuilder<TieringStatusRecord.Builder, TieringStatusRecord> {

    @Nullable
    private final String index;

    @Nullable
    private final String source;

    @Nullable
    private final String state;

    @Nullable
    private final String target;

    // ---------------------------------------------------------------------------------------------

    private TieringStatusRecord(Builder builder) {
        this.index = builder.index;
        this.source = builder.source;
        this.state = builder.state;
        this.target = builder.target;
    }

    public static TieringStatusRecord of(Function<TieringStatusRecord.Builder, ObjectBuilder<TieringStatusRecord>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The name of the index being tiered.
     * <p>
     * API name: {@code index}
     * </p>
     */
    @Nullable
    public final String index() {
        return this.index;
    }

    /**
     * The tier the index is moving from.
     * <p>
     * API name: {@code source}
     * </p>
     */
    @Nullable
    public final String source() {
        return this.source;
    }

    /**
     * The current state of the tiering operation.
     * <p>
     * API name: {@code state}
     * </p>
     */
    @Nullable
    public final String state() {
        return this.state;
    }

    /**
     * The tier the index is moving to.
     * <p>
     * API name: {@code target}
     * </p>
     */
    @Nullable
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
        if (this.index != null) {
            generator.writeKey("index");
            generator.write(this.index);
        }

        if (this.source != null) {
            generator.writeKey("source");
            generator.write(this.source);
        }

        if (this.state != null) {
            generator.writeKey("state");
            generator.write(this.state);
        }

        if (this.target != null) {
            generator.writeKey("target");
            generator.write(this.target);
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
     * Builder for {@link TieringStatusRecord}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, TieringStatusRecord> {
        @Nullable
        private String index;
        @Nullable
        private String source;
        @Nullable
        private String state;
        @Nullable
        private String target;

        public Builder() {}

        private Builder(TieringStatusRecord o) {
            this.index = o.index;
            this.source = o.source;
            this.state = o.state;
            this.target = o.target;
        }

        private Builder(Builder o) {
            this.index = o.index;
            this.source = o.source;
            this.state = o.state;
            this.target = o.target;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The name of the index being tiered.
         * <p>
         * API name: {@code index}
         * </p>
         */
        @Nonnull
        public final Builder index(@Nullable String value) {
            this.index = value;
            return this;
        }

        /**
         * The tier the index is moving from.
         * <p>
         * API name: {@code source}
         * </p>
         */
        @Nonnull
        public final Builder source(@Nullable String value) {
            this.source = value;
            return this;
        }

        /**
         * The current state of the tiering operation.
         * <p>
         * API name: {@code state}
         * </p>
         */
        @Nonnull
        public final Builder state(@Nullable String value) {
            this.state = value;
            return this;
        }

        /**
         * The tier the index is moving to.
         * <p>
         * API name: {@code target}
         * </p>
         */
        @Nonnull
        public final Builder target(@Nullable String value) {
            this.target = value;
            return this;
        }

        /**
         * Builds a {@link TieringStatusRecord}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public TieringStatusRecord build() {
            _checkSingleUse();

            return new TieringStatusRecord(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link TieringStatusRecord}
     */
    public static final JsonpDeserializer<TieringStatusRecord> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        TieringStatusRecord::setupTieringStatusRecordDeserializer
    );

    protected static void setupTieringStatusRecordDeserializer(ObjectDeserializer<TieringStatusRecord.Builder> op) {
        op.add(Builder::index, JsonpDeserializer.stringDeserializer(), "index");
        op.add(Builder::source, JsonpDeserializer.stringDeserializer(), "source");
        op.add(Builder::state, JsonpDeserializer.stringDeserializer(), "state");
        op.add(Builder::target, JsonpDeserializer.stringDeserializer(), "target");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.index);
        result = 31 * result + Objects.hashCode(this.source);
        result = 31 * result + Objects.hashCode(this.state);
        result = 31 * result + Objects.hashCode(this.target);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        TieringStatusRecord other = (TieringStatusRecord) o;
        return Objects.equals(this.index, other.index)
            && Objects.equals(this.source, other.source)
            && Objects.equals(this.state, other.state)
            && Objects.equals(this.target, other.target);
    }
}
