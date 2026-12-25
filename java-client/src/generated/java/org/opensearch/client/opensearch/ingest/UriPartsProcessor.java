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

package org.opensearch.client.opensearch.ingest;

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
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: ingest.UriPartsProcessor

/**
 * Parses a URI and writes its parts to <code>target_field</code>: <code>original</code>, <code>scheme</code>, <code>domain</code>,
 * <code>port</code>, <code>path</code>, <code>extension</code>, <code>query</code>, <code>fragment</code>, <code>user_info</code>,
 * <code>username</code> and <code>password</code>. A part that is absent or empty is omitted. <code>port</code> is an integer, every other
 * part is a string, and for an IPv6 host <code>domain</code> keeps its brackets. <code>path</code>, <code>query</code>,
 * <code>fragment</code>, <code>user_info</code>, <code>username</code> and <code>password</code> are not percent-decoded.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class UriPartsProcessor extends ProcessorBase
    implements
        ProcessorVariant,
        ToCopyableBuilder<UriPartsProcessor.Builder, UriPartsProcessor> {

    @Nonnull
    private final String field;

    @Nullable
    private final Boolean ignoreMissing;

    @Nullable
    private final Boolean keepOriginal;

    @Nullable
    private final Boolean removeIfSuccessful;

    @Nullable
    private final String targetField;

    // ---------------------------------------------------------------------------------------------

    private UriPartsProcessor(Builder builder) {
        super(builder);
        this.field = ApiTypeHelper.requireNonNull(builder.field, this, "field");
        this.ignoreMissing = builder.ignoreMissing;
        this.keepOriginal = builder.keepOriginal;
        this.removeIfSuccessful = builder.removeIfSuccessful;
        this.targetField = builder.targetField;
    }

    public static UriPartsProcessor of(Function<UriPartsProcessor.Builder, ObjectBuilder<UriPartsProcessor>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * {@link Processor} variant kind.
     */
    @Override
    public Processor.Kind _processorKind() {
        return Processor.Kind.UriParts;
    }

    /**
     * Required - The field that contains the URI. The processor fails if the field is missing or <code>null</code> (unless
     * <code>ignore_missing</code> is <code>true</code>), or if the value is not a string, is empty, is not a valid URI, is an opaque URI
     * such as <code>mailto:</code>, or has a port above 65535.
     * <p>
     * API name: {@code field}
     * </p>
     */
    @Nonnull
    public final String field() {
        return this.field;
    }

    /**
     * If <code>true</code> and <code>field</code> does not exist or is <code>null</code>, the processor quietly exits without modifying the
     * document.
     * <p>
     * API name: {@code ignore_missing}
     * </p>
     */
    @Nullable
    public final Boolean ignoreMissing() {
        return this.ignoreMissing;
    }

    /**
     * If <code>true</code>, the processor copies the URI as it was given to <code>&lt;target_field&gt;.original</code>.
     * <p>
     * API name: {@code keep_original}
     * </p>
     */
    @Nullable
    public final Boolean keepOriginal() {
        return this.keepOriginal;
    }

    /**
     * If <code>true</code>, the processor removes <code>field</code> after it parses the URI. The pipeline cannot be created if
     * <code>field</code> is the same as <code>target_field</code> or is nested in it.
     * <p>
     * API name: {@code remove_if_successful}
     * </p>
     */
    @Nullable
    public final Boolean removeIfSuccessful() {
        return this.removeIfSuccessful;
    }

    /**
     * The field that receives the parts of the URI. The processor replaces an existing value of this field.
     * <p>
     * API name: {@code target_field}
     * </p>
     */
    @Nullable
    public final String targetField() {
        return this.targetField;
    }

    protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {
        super.serializeInternal(generator, mapper);
        generator.writeKey("field");
        generator.write(this.field);

        if (this.ignoreMissing != null) {
            generator.writeKey("ignore_missing");
            generator.write(this.ignoreMissing);
        }

        if (this.keepOriginal != null) {
            generator.writeKey("keep_original");
            generator.write(this.keepOriginal);
        }

        if (this.removeIfSuccessful != null) {
            generator.writeKey("remove_if_successful");
            generator.write(this.removeIfSuccessful);
        }

        if (this.targetField != null) {
            generator.writeKey("target_field");
            generator.write(this.targetField);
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
     * Builder for {@link UriPartsProcessor}.
     */
    public static class Builder extends ProcessorBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, UriPartsProcessor> {
        private String field;
        @Nullable
        private Boolean ignoreMissing;
        @Nullable
        private Boolean keepOriginal;
        @Nullable
        private Boolean removeIfSuccessful;
        @Nullable
        private String targetField;

        public Builder() {}

        private Builder(UriPartsProcessor o) {
            super(o);
            this.field = o.field;
            this.ignoreMissing = o.ignoreMissing;
            this.keepOriginal = o.keepOriginal;
            this.removeIfSuccessful = o.removeIfSuccessful;
            this.targetField = o.targetField;
        }

        private Builder(Builder o) {
            super(o);
            this.field = o.field;
            this.ignoreMissing = o.ignoreMissing;
            this.keepOriginal = o.keepOriginal;
            this.removeIfSuccessful = o.removeIfSuccessful;
            this.targetField = o.targetField;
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
         * Required - The field that contains the URI. The processor fails if the field is missing or <code>null</code> (unless
         * <code>ignore_missing</code> is <code>true</code>), or if the value is not a string, is empty, is not a valid URI, is an opaque
         * URI such as <code>mailto:</code>, or has a port above 65535.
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
         * If <code>true</code> and <code>field</code> does not exist or is <code>null</code>, the processor quietly exits without modifying
         * the document.
         * <p>
         * API name: {@code ignore_missing}
         * </p>
         */
        @Nonnull
        public final Builder ignoreMissing(@Nullable Boolean value) {
            this.ignoreMissing = value;
            return this;
        }

        /**
         * If <code>true</code>, the processor copies the URI as it was given to <code>&lt;target_field&gt;.original</code>.
         * <p>
         * API name: {@code keep_original}
         * </p>
         */
        @Nonnull
        public final Builder keepOriginal(@Nullable Boolean value) {
            this.keepOriginal = value;
            return this;
        }

        /**
         * If <code>true</code>, the processor removes <code>field</code> after it parses the URI. The pipeline cannot be created if
         * <code>field</code> is the same as <code>target_field</code> or is nested in it.
         * <p>
         * API name: {@code remove_if_successful}
         * </p>
         */
        @Nonnull
        public final Builder removeIfSuccessful(@Nullable Boolean value) {
            this.removeIfSuccessful = value;
            return this;
        }

        /**
         * The field that receives the parts of the URI. The processor replaces an existing value of this field.
         * <p>
         * API name: {@code target_field}
         * </p>
         */
        @Nonnull
        public final Builder targetField(@Nullable String value) {
            this.targetField = value;
            return this;
        }

        /**
         * Builds a {@link UriPartsProcessor}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public UriPartsProcessor build() {
            _checkSingleUse();

            return new UriPartsProcessor(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link UriPartsProcessor}
     */
    public static final JsonpDeserializer<UriPartsProcessor> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        UriPartsProcessor::setupUriPartsProcessorDeserializer
    );

    protected static void setupUriPartsProcessorDeserializer(ObjectDeserializer<UriPartsProcessor.Builder> op) {
        setupProcessorBaseDeserializer(op);
        op.add(Builder::field, JsonpDeserializer.stringDeserializer(), "field");
        op.add(Builder::ignoreMissing, JsonpDeserializer.booleanDeserializer(), "ignore_missing");
        op.add(Builder::keepOriginal, JsonpDeserializer.booleanDeserializer(), "keep_original");
        op.add(Builder::removeIfSuccessful, JsonpDeserializer.booleanDeserializer(), "remove_if_successful");
        op.add(Builder::targetField, JsonpDeserializer.stringDeserializer(), "target_field");
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + this.field.hashCode();
        result = 31 * result + Objects.hashCode(this.ignoreMissing);
        result = 31 * result + Objects.hashCode(this.keepOriginal);
        result = 31 * result + Objects.hashCode(this.removeIfSuccessful);
        result = 31 * result + Objects.hashCode(this.targetField);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        UriPartsProcessor other = (UriPartsProcessor) o;
        return this.field.equals(other.field)
            && Objects.equals(this.ignoreMissing, other.ignoreMissing)
            && Objects.equals(this.keepOriginal, other.keepOriginal)
            && Objects.equals(this.removeIfSuccessful, other.removeIfSuccessful)
            && Objects.equals(this.targetField, other.targetField);
    }
}
