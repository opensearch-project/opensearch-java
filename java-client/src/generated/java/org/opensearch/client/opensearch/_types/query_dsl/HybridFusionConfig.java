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

package org.opensearch.client.opensearch._types.query_dsl;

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
import org.opensearch.client.opensearch.search_pipeline.ScoreNormalization;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: _types.query_dsl.HybridFusionConfig

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class HybridFusionConfig implements PlainJsonSerializable, ToCopyableBuilder<HybridFusionConfig.Builder, HybridFusionConfig> {

    @Nullable
    private final HybridFusionCombination combination;

    @Nullable
    private final ScoreNormalization normalization;

    @Nullable
    private final HybridFusionSource source;

    @Nullable
    private final Integer windowSize;

    // ---------------------------------------------------------------------------------------------

    private HybridFusionConfig(Builder builder) {
        this.combination = builder.combination;
        this.normalization = builder.normalization;
        this.source = builder.source;
        this.windowSize = builder.windowSize;
    }

    public static HybridFusionConfig of(Function<HybridFusionConfig.Builder, ObjectBuilder<HybridFusionConfig>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * API name: {@code combination}
     */
    @Nullable
    public final HybridFusionCombination combination() {
        return this.combination;
    }

    /**
     * API name: {@code normalization}
     */
    @Nullable
    public final ScoreNormalization normalization() {
        return this.normalization;
    }

    /**
     * Set to <code>pipeline</code> to read the normalization and combination from the search pipeline. Can't be combined with inline
     * <code>normalization</code> or <code>combination</code>.
     * <p>
     * API name: {@code source}
     * </p>
     */
    @Nullable
    public final HybridFusionSource source() {
        return this.source;
    }

    /**
     * The number of results that each sub-query contributes to fusion.
     * <p>
     * API name: {@code window_size}
     * </p>
     */
    @Nullable
    public final Integer windowSize() {
        return this.windowSize;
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
        if (this.combination != null) {
            generator.writeKey("combination");
            this.combination.serialize(generator, mapper);
        }

        if (this.normalization != null) {
            generator.writeKey("normalization");
            this.normalization.serialize(generator, mapper);
        }

        if (this.source != null) {
            generator.writeKey("source");
            this.source.serialize(generator, mapper);
        }

        if (this.windowSize != null) {
            generator.writeKey("window_size");
            generator.write(this.windowSize);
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
     * Builder for {@link HybridFusionConfig}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, HybridFusionConfig> {
        @Nullable
        private HybridFusionCombination combination;
        @Nullable
        private ScoreNormalization normalization;
        @Nullable
        private HybridFusionSource source;
        @Nullable
        private Integer windowSize;

        public Builder() {}

        private Builder(HybridFusionConfig o) {
            this.combination = o.combination;
            this.normalization = o.normalization;
            this.source = o.source;
            this.windowSize = o.windowSize;
        }

        private Builder(Builder o) {
            this.combination = o.combination;
            this.normalization = o.normalization;
            this.source = o.source;
            this.windowSize = o.windowSize;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * API name: {@code combination}
         */
        @Nonnull
        public final Builder combination(@Nullable HybridFusionCombination value) {
            this.combination = value;
            return this;
        }

        /**
         * API name: {@code combination}
         */
        @Nonnull
        public final Builder combination(Function<HybridFusionCombination.Builder, ObjectBuilder<HybridFusionCombination>> fn) {
            return combination(fn.apply(new HybridFusionCombination.Builder()).build());
        }

        /**
         * API name: {@code normalization}
         */
        @Nonnull
        public final Builder normalization(@Nullable ScoreNormalization value) {
            this.normalization = value;
            return this;
        }

        /**
         * API name: {@code normalization}
         */
        @Nonnull
        public final Builder normalization(Function<ScoreNormalization.Builder, ObjectBuilder<ScoreNormalization>> fn) {
            return normalization(fn.apply(new ScoreNormalization.Builder()).build());
        }

        /**
         * Set to <code>pipeline</code> to read the normalization and combination from the search pipeline. Can't be combined with inline
         * <code>normalization</code> or <code>combination</code>.
         * <p>
         * API name: {@code source}
         * </p>
         */
        @Nonnull
        public final Builder source(@Nullable HybridFusionSource value) {
            this.source = value;
            return this;
        }

        /**
         * The number of results that each sub-query contributes to fusion.
         * <p>
         * API name: {@code window_size}
         * </p>
         */
        @Nonnull
        public final Builder windowSize(@Nullable Integer value) {
            this.windowSize = value;
            return this;
        }

        /**
         * Builds a {@link HybridFusionConfig}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public HybridFusionConfig build() {
            _checkSingleUse();

            return new HybridFusionConfig(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link HybridFusionConfig}
     */
    public static final JsonpDeserializer<HybridFusionConfig> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        HybridFusionConfig::setupHybridFusionConfigDeserializer
    );

    protected static void setupHybridFusionConfigDeserializer(ObjectDeserializer<HybridFusionConfig.Builder> op) {
        op.add(Builder::combination, HybridFusionCombination._DESERIALIZER, "combination");
        op.add(Builder::normalization, ScoreNormalization._DESERIALIZER, "normalization");
        op.add(Builder::source, HybridFusionSource._DESERIALIZER, "source");
        op.add(Builder::windowSize, JsonpDeserializer.integerDeserializer(), "window_size");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.combination);
        result = 31 * result + Objects.hashCode(this.normalization);
        result = 31 * result + Objects.hashCode(this.source);
        result = 31 * result + Objects.hashCode(this.windowSize);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        HybridFusionConfig other = (HybridFusionConfig) o;
        return Objects.equals(this.combination, other.combination)
            && Objects.equals(this.normalization, other.normalization)
            && Objects.equals(this.source, other.source)
            && Objects.equals(this.windowSize, other.windowSize);
    }
}
