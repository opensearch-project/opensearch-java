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

package org.opensearch.client.opensearch._types.analysis;

import jakarta.json.stream.JsonGenerator;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import org.opensearch.client.json.JsonData;
import org.opensearch.client.json.JsonEnum;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.JsonpUtils;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.TaggedUnion;
import org.opensearch.client.util.TaggedUnionUtils;

// typedef: _types.analysis.CharFilterDefinition

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class CharFilterDefinition implements TaggedUnion<CharFilterDefinition.Kind, CharFilterDefinitionVariant>, PlainJsonSerializable {
    /**
     * {@link CharFilterDefinition} variant kinds.
     */
    public enum Kind implements JsonEnum {
        HtmlStrip("html_strip"),
        IcuNormalizer("icu_normalizer"),
        KuromojiIterationMark("kuromoji_iteration_mark"),
        Mapping("mapping"),
        PatternReplace("pattern_replace"),
        /** A custom variant type not natively supported by this client. */
        _Custom(null);

        private final String jsonValue;

        Kind(String jsonValue) {
            this.jsonValue = jsonValue;
        }

        @Override
        public String jsonValue() {
            return jsonValue;
        }
    }

    private final Kind _kind;
    private final CharFilterDefinitionVariant _value;
    private final String _customKind;

    @Override
    public final Kind _kind() {
        return _kind;
    }

    @Override
    public final CharFilterDefinitionVariant _get() {
        return _value;
    }

    /**
     * Returns the actual type name when {@code _kind() == Kind._Custom}, otherwise {@code null}.
     */
    public final String _customKind() {
        return _customKind;
    }

    public CharFilterDefinition(CharFilterDefinitionVariant value) {
        this._kind = ApiTypeHelper.requireNonNull(value._charFilterDefinitionKind(), this, "<variant kind>");
        this._value = ApiTypeHelper.requireNonNull(value, this, "<variant value>");
        this._customKind = null;
    }

    private CharFilterDefinition(Builder builder) {
        this._kind = ApiTypeHelper.requireNonNull(builder._kind, builder, "<variant kind>");
        this._value = ApiTypeHelper.requireNonNull(builder._value, builder, "<variant value>");
        this._customKind = builder._customKind;
    }

    public static CharFilterDefinition of(Function<CharFilterDefinition.Builder, ObjectBuilder<CharFilterDefinition>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Is this variant instance of kind {@code html_strip}?
     */
    public boolean isHtmlStrip() {
        return _kind == Kind.HtmlStrip;
    }

    /**
     * Get the {@code html_strip} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code html_strip} kind.
     */
    public HtmlStripCharFilter htmlStrip() {
        return TaggedUnionUtils.get(this, Kind.HtmlStrip);
    }

    /**
     * Is this variant instance of kind {@code icu_normalizer}?
     */
    public boolean isIcuNormalizer() {
        return _kind == Kind.IcuNormalizer;
    }

    /**
     * Get the {@code icu_normalizer} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code icu_normalizer} kind.
     */
    public IcuNormalizationCharFilter icuNormalizer() {
        return TaggedUnionUtils.get(this, Kind.IcuNormalizer);
    }

    /**
     * Is this variant instance of kind {@code kuromoji_iteration_mark}?
     */
    public boolean isKuromojiIterationMark() {
        return _kind == Kind.KuromojiIterationMark;
    }

    /**
     * Get the {@code kuromoji_iteration_mark} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code kuromoji_iteration_mark} kind.
     */
    public KuromojiIterationMarkCharFilter kuromojiIterationMark() {
        return TaggedUnionUtils.get(this, Kind.KuromojiIterationMark);
    }

    /**
     * Is this variant instance of kind {@code mapping}?
     */
    public boolean isMapping() {
        return _kind == Kind.Mapping;
    }

    /**
     * Get the {@code mapping} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code mapping} kind.
     */
    public MappingCharFilter mapping() {
        return TaggedUnionUtils.get(this, Kind.Mapping);
    }

    /**
     * Is this variant instance of kind {@code pattern_replace}?
     */
    public boolean isPatternReplace() {
        return _kind == Kind.PatternReplace;
    }

    /**
     * Get the {@code pattern_replace} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code pattern_replace} kind.
     */
    public PatternReplaceCharFilter patternReplace() {
        return TaggedUnionUtils.get(this, Kind.PatternReplace);
    }

    /**
     * Is this variant instance of kind {@code _custom}?
     */
    public boolean _isCustom() {
        return _kind == Kind._Custom;
    }

    /**
     * Get the raw JSON data for a custom (plugin-provided) variant type.
     *
     * @throws IllegalStateException if the current variant is not the {@code _custom} kind.
     */
    public JsonData _custom() {
        if (_kind != Kind._Custom) {
            throw new IllegalStateException("Expected variant kind '_custom' but got '" + _kind + "'");
        }
        return ((CustomVariant) _value).data();
    }

    @Override
    public void serialize(JsonGenerator generator, JsonpMapper mapper) {
        if (_kind == Kind._Custom) {
            JsonpUtils.serializeCustomVariant("type", _customKind, _custom(), generator, mapper);
            return;
        }
        mapper.serialize(_value, generator);
    }

    @Nonnull
    public Builder toBuilder() {
        return new Builder(this);
    }

    @Nonnull
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends ObjectBuilderBase implements ObjectBuilder<CharFilterDefinition> {
        private Kind _kind;
        private CharFilterDefinitionVariant _value;
        private String _customKind;

        public Builder() {}

        private Builder(CharFilterDefinition o) {
            this._kind = o._kind;
            this._value = o._value;
            this._customKind = o._customKind;
        }

        public ObjectBuilder<CharFilterDefinition> htmlStrip(HtmlStripCharFilter v) {
            this._kind = Kind.HtmlStrip;
            this._value = v;
            return this;
        }

        public ObjectBuilder<CharFilterDefinition> htmlStrip(Function<HtmlStripCharFilter.Builder, ObjectBuilder<HtmlStripCharFilter>> fn) {
            return this.htmlStrip(fn.apply(new HtmlStripCharFilter.Builder()).build());
        }

        public ObjectBuilder<CharFilterDefinition> icuNormalizer(IcuNormalizationCharFilter v) {
            this._kind = Kind.IcuNormalizer;
            this._value = v;
            return this;
        }

        public ObjectBuilder<CharFilterDefinition> icuNormalizer(
            Function<IcuNormalizationCharFilter.Builder, ObjectBuilder<IcuNormalizationCharFilter>> fn
        ) {
            return this.icuNormalizer(fn.apply(new IcuNormalizationCharFilter.Builder()).build());
        }

        public ObjectBuilder<CharFilterDefinition> kuromojiIterationMark(KuromojiIterationMarkCharFilter v) {
            this._kind = Kind.KuromojiIterationMark;
            this._value = v;
            return this;
        }

        public ObjectBuilder<CharFilterDefinition> kuromojiIterationMark(
            Function<KuromojiIterationMarkCharFilter.Builder, ObjectBuilder<KuromojiIterationMarkCharFilter>> fn
        ) {
            return this.kuromojiIterationMark(fn.apply(new KuromojiIterationMarkCharFilter.Builder()).build());
        }

        public ObjectBuilder<CharFilterDefinition> mapping(MappingCharFilter v) {
            this._kind = Kind.Mapping;
            this._value = v;
            return this;
        }

        public ObjectBuilder<CharFilterDefinition> mapping(Function<MappingCharFilter.Builder, ObjectBuilder<MappingCharFilter>> fn) {
            return this.mapping(fn.apply(new MappingCharFilter.Builder()).build());
        }

        public ObjectBuilder<CharFilterDefinition> patternReplace(PatternReplaceCharFilter v) {
            this._kind = Kind.PatternReplace;
            this._value = v;
            return this;
        }

        public ObjectBuilder<CharFilterDefinition> patternReplace(
            Function<PatternReplaceCharFilter.Builder, ObjectBuilder<PatternReplaceCharFilter>> fn
        ) {
            return this.patternReplace(fn.apply(new PatternReplaceCharFilter.Builder()).build());
        }

        /**
         * Set a custom (plugin-provided) variant.
         *
         * @param type the variant type name as returned by the server
         * @param data the raw JSON body of the variant result
         */
        public ObjectBuilder<CharFilterDefinition> _custom(String type, JsonData data) {
            this._kind = Kind._Custom;
            this._customKind = ApiTypeHelper.requireNonNull(type, this, "<custom variant type>");
            this._value = new CustomVariant(ApiTypeHelper.requireNonNull(data, this, "<custom variant data>"));
            return this;
        }

        @Override
        public CharFilterDefinition build() {
            _checkSingleUse();
            return new CharFilterDefinition(this);
        }
    }

    protected static void setupCharFilterDefinitionDeserializer(ObjectDeserializer<Builder> op) {
        op.add(Builder::htmlStrip, HtmlStripCharFilter._DESERIALIZER, "html_strip");
        op.add(Builder::icuNormalizer, IcuNormalizationCharFilter._DESERIALIZER, "icu_normalizer");
        op.add(Builder::kuromojiIterationMark, KuromojiIterationMarkCharFilter._DESERIALIZER, "kuromoji_iteration_mark");
        op.add(Builder::mapping, MappingCharFilter._DESERIALIZER, "mapping");
        op.add(Builder::patternReplace, PatternReplaceCharFilter._DESERIALIZER, "pattern_replace");
        op.setTypeProperty("type", null);
        op.setUnknownFieldHandler(
            (builder, name, parser, mapper) -> builder._custom(name, JsonData._DESERIALIZER.deserialize(parser, mapper))
        );
    }

    public static final JsonpDeserializer<CharFilterDefinition> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CharFilterDefinition::setupCharFilterDefinitionDeserializer,
        Builder::build
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this._kind);
        result = 31 * result + Objects.hashCode(this._value);
        result = 31 * result + Objects.hashCode(this._customKind);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CharFilterDefinition other = (CharFilterDefinition) o;
        return Objects.equals(this._kind, other._kind)
            && Objects.equals(this._value, other._value)
            && Objects.equals(this._customKind, other._customKind);
    }

    // Wrapper so JsonData fits the variant interface slot for custom/plugin types
    private static final class CustomVariant implements CharFilterDefinitionVariant, PlainJsonSerializable {
        private final JsonData data;

        CustomVariant(JsonData data) {
            this.data = data;
        }

        public JsonData data() {
            return data;
        }

        @Override
        public Kind _charFilterDefinitionKind() {
            return Kind._Custom;
        }

        @Override
        public void serialize(JsonGenerator generator, JsonpMapper mapper) {
            data.serialize(generator, mapper);
        }

        @Override
        public int hashCode() {
            return data.hashCode();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            return data.equals(((CustomVariant) o).data);
        }
    }
}
