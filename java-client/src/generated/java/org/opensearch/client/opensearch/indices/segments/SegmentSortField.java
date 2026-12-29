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

package org.opensearch.client.opensearch.indices.segments;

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
import org.opensearch.client.opensearch.indices.SegmentSortMode;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: indices.segments.SegmentSortField

/**
 * The sort metadata for one field in the segment.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class SegmentSortField implements PlainJsonSerializable, ToCopyableBuilder<SegmentSortField.Builder, SegmentSortField> {

    @Nonnull
    private final String field;

    @Nullable
    private final String missing;

    @Nullable
    private final SegmentSortMode mode;

    private final boolean reverse;

    // ---------------------------------------------------------------------------------------------

    private SegmentSortField(Builder builder) {
        this.field = ApiTypeHelper.requireNonNull(builder.field, this, "field");
        this.missing = builder.missing;
        this.mode = builder.mode;
        this.reverse = ApiTypeHelper.requireNonNull(builder.reverse, this, "reverse");
    }

    public static SegmentSortField of(Function<SegmentSortField.Builder, ObjectBuilder<SegmentSortField>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The name of the sorted field.
     * <p>
     * API name: {@code field}
     * </p>
     */
    @Nonnull
    public final String field() {
        return this.field;
    }

    /**
     * The string representation of the sort value used for missing fields.
     * <p>
     * API name: {@code missing}
     * </p>
     */
    @Nullable
    public final String missing() {
        return this.missing;
    }

    /**
     * Which value to use when a field has multiple values.
     * <p>
     * API name: {@code mode}
     * </p>
     */
    @Nullable
    public final SegmentSortMode mode() {
        return this.mode;
    }

    /**
     * Required - Whether the sort order is reversed.
     * <p>
     * API name: {@code reverse}
     * </p>
     */
    public final boolean reverse() {
        return this.reverse;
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
        generator.writeKey("field");
        generator.write(this.field);

        if (this.missing != null) {
            generator.writeKey("missing");
            generator.write(this.missing);
        }

        if (this.mode != null) {
            generator.writeKey("mode");
            this.mode.serialize(generator, mapper);
        }

        generator.writeKey("reverse");
        generator.write(this.reverse);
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
     * Builder for {@link SegmentSortField}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, SegmentSortField> {
        private String field;
        @Nullable
        private String missing;
        @Nullable
        private SegmentSortMode mode;
        private Boolean reverse;

        public Builder() {}

        private Builder(SegmentSortField o) {
            this.field = o.field;
            this.missing = o.missing;
            this.mode = o.mode;
            this.reverse = o.reverse;
        }

        private Builder(Builder o) {
            this.field = o.field;
            this.missing = o.missing;
            this.mode = o.mode;
            this.reverse = o.reverse;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The name of the sorted field.
         * <p>
         * API name: {@code field}
         * </p>
         */
        @Nonnull
        public final Builder field(String value) {
            this.field = value;
            return this;
        }

        /**
         * The string representation of the sort value used for missing fields.
         * <p>
         * API name: {@code missing}
         * </p>
         */
        @Nonnull
        public final Builder missing(@Nullable String value) {
            this.missing = value;
            return this;
        }

        /**
         * Which value to use when a field has multiple values.
         * <p>
         * API name: {@code mode}
         * </p>
         */
        @Nonnull
        public final Builder mode(@Nullable SegmentSortMode value) {
            this.mode = value;
            return this;
        }

        /**
         * Required - Whether the sort order is reversed.
         * <p>
         * API name: {@code reverse}
         * </p>
         */
        @Nonnull
        public final Builder reverse(boolean value) {
            this.reverse = value;
            return this;
        }

        /**
         * Builds a {@link SegmentSortField}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public SegmentSortField build() {
            _checkSingleUse();

            return new SegmentSortField(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link SegmentSortField}
     */
    public static final JsonpDeserializer<SegmentSortField> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        SegmentSortField::setupSegmentSortFieldDeserializer
    );

    protected static void setupSegmentSortFieldDeserializer(ObjectDeserializer<SegmentSortField.Builder> op) {
        op.add(Builder::field, JsonpDeserializer.stringDeserializer(), "field");
        op.add(Builder::missing, JsonpDeserializer.stringDeserializer(), "missing");
        op.add(Builder::mode, SegmentSortMode._DESERIALIZER, "mode");
        op.add(Builder::reverse, JsonpDeserializer.booleanDeserializer(), "reverse");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.field.hashCode();
        result = 31 * result + Objects.hashCode(this.missing);
        result = 31 * result + Objects.hashCode(this.mode);
        result = 31 * result + Boolean.hashCode(this.reverse);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        SegmentSortField other = (SegmentSortField) o;
        return this.field.equals(other.field)
            && Objects.equals(this.missing, other.missing)
            && Objects.equals(this.mode, other.mode)
            && this.reverse == other.reverse;
    }
}
