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
import javax.annotation.Nullable;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: _types.analysis.HyphenationDecompounderTokenFilter

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class HyphenationDecompounderTokenFilter extends CompoundWordTokenFilterBase
    implements
        TokenFilterDefinitionVariant,
        ToCopyableBuilder<HyphenationDecompounderTokenFilter.Builder, HyphenationDecompounderTokenFilter> {

    @Nullable
    private final Boolean noOverlappingMatches;

    @Nullable
    private final Boolean noSubMatches;

    // ---------------------------------------------------------------------------------------------

    private HyphenationDecompounderTokenFilter(Builder builder) {
        super(builder);
        this.noOverlappingMatches = builder.noOverlappingMatches;
        this.noSubMatches = builder.noSubMatches;
    }

    public static HyphenationDecompounderTokenFilter of(
        Function<HyphenationDecompounderTokenFilter.Builder, ObjectBuilder<HyphenationDecompounderTokenFilter>> fn
    ) {
        return fn.apply(new Builder()).build();
    }

    /**
     * {@link TokenFilterDefinition} variant kind.
     */
    @Override
    public TokenFilterDefinition.Kind _tokenFilterDefinitionKind() {
        return TokenFilterDefinition.Kind.HyphenationDecompounder;
    }

    /**
     * If <code>true</code>, subwords that overlap with another subword are not emitted.
     * <p>
     * API name: {@code no_overlapping_matches}
     * </p>
     */
    @Nullable
    public final Boolean noOverlappingMatches() {
        return this.noOverlappingMatches;
    }

    /**
     * If <code>true</code>, subwords that are contained in a longer subword are not emitted.
     * <p>
     * API name: {@code no_sub_matches}
     * </p>
     */
    @Nullable
    public final Boolean noSubMatches() {
        return this.noSubMatches;
    }

    protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {
        generator.write("type", "hyphenation_decompounder");
        super.serializeInternal(generator, mapper);
        if (this.noOverlappingMatches != null) {
            generator.writeKey("no_overlapping_matches");
            generator.write(this.noOverlappingMatches);
        }

        if (this.noSubMatches != null) {
            generator.writeKey("no_sub_matches");
            generator.write(this.noSubMatches);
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
     * Builder for {@link HyphenationDecompounderTokenFilter}.
     */
    public static class Builder extends CompoundWordTokenFilterBase.AbstractBuilder<Builder>
        implements
            CopyableBuilder<Builder, HyphenationDecompounderTokenFilter> {
        @Nullable
        private Boolean noOverlappingMatches;
        @Nullable
        private Boolean noSubMatches;

        public Builder() {}

        private Builder(HyphenationDecompounderTokenFilter o) {
            super(o);
            this.noOverlappingMatches = o.noOverlappingMatches;
            this.noSubMatches = o.noSubMatches;
        }

        private Builder(Builder o) {
            super(o);
            this.noOverlappingMatches = o.noOverlappingMatches;
            this.noSubMatches = o.noSubMatches;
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
         * If <code>true</code>, subwords that overlap with another subword are not emitted.
         * <p>
         * API name: {@code no_overlapping_matches}
         * </p>
         */
        @Nonnull
        public final Builder noOverlappingMatches(@Nullable Boolean value) {
            this.noOverlappingMatches = value;
            return this;
        }

        /**
         * If <code>true</code>, subwords that are contained in a longer subword are not emitted.
         * <p>
         * API name: {@code no_sub_matches}
         * </p>
         */
        @Nonnull
        public final Builder noSubMatches(@Nullable Boolean value) {
            this.noSubMatches = value;
            return this;
        }

        /**
         * Builds a {@link HyphenationDecompounderTokenFilter}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public HyphenationDecompounderTokenFilter build() {
            _checkSingleUse();

            return new HyphenationDecompounderTokenFilter(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link HyphenationDecompounderTokenFilter}
     */
    public static final JsonpDeserializer<HyphenationDecompounderTokenFilter> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        HyphenationDecompounderTokenFilter::setupHyphenationDecompounderTokenFilterDeserializer
    );

    protected static void setupHyphenationDecompounderTokenFilterDeserializer(
        ObjectDeserializer<HyphenationDecompounderTokenFilter.Builder> op
    ) {
        setupCompoundWordTokenFilterBaseDeserializer(op);
        op.add(Builder::noOverlappingMatches, JsonpDeserializer.booleanDeserializer(), "no_overlapping_matches");
        op.add(Builder::noSubMatches, JsonpDeserializer.booleanDeserializer(), "no_sub_matches");

        op.ignore("type");
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(this.noOverlappingMatches);
        result = 31 * result + Objects.hashCode(this.noSubMatches);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        HyphenationDecompounderTokenFilter other = (HyphenationDecompounderTokenFilter) o;
        return Objects.equals(this.noOverlappingMatches, other.noOverlappingMatches)
            && Objects.equals(this.noSubMatches, other.noSubMatches);
    }
}
