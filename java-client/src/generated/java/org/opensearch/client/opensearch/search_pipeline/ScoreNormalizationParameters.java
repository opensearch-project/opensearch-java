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

package org.opensearch.client.opensearch.search_pipeline;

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

// typedef: search_pipeline.ScoreNormalizationParameters

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class ScoreNormalizationParameters
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<ScoreNormalizationParameters.Builder, ScoreNormalizationParameters> {

    @Nullable
    private final Integer rankConstant;

    // ---------------------------------------------------------------------------------------------

    private ScoreNormalizationParameters(Builder builder) {
        this.rankConstant = builder.rankConstant;
    }

    public static ScoreNormalizationParameters of(
        Function<ScoreNormalizationParameters.Builder, ObjectBuilder<ScoreNormalizationParameters>> fn
    ) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The constant added to each document's rank when the normalization technique is <code>rrf</code>.
     * <p>
     * API name: {@code rank_constant}
     * </p>
     */
    @Nullable
    public final Integer rankConstant() {
        return this.rankConstant;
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
        if (this.rankConstant != null) {
            generator.writeKey("rank_constant");
            generator.write(this.rankConstant);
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
     * Builder for {@link ScoreNormalizationParameters}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, ScoreNormalizationParameters> {
        @Nullable
        private Integer rankConstant;

        public Builder() {}

        private Builder(ScoreNormalizationParameters o) {
            this.rankConstant = o.rankConstant;
        }

        private Builder(Builder o) {
            this.rankConstant = o.rankConstant;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The constant added to each document's rank when the normalization technique is <code>rrf</code>.
         * <p>
         * API name: {@code rank_constant}
         * </p>
         */
        @Nonnull
        public final Builder rankConstant(@Nullable Integer value) {
            this.rankConstant = value;
            return this;
        }

        /**
         * Builds a {@link ScoreNormalizationParameters}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ScoreNormalizationParameters build() {
            _checkSingleUse();

            return new ScoreNormalizationParameters(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link ScoreNormalizationParameters}
     */
    public static final JsonpDeserializer<ScoreNormalizationParameters> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        ScoreNormalizationParameters::setupScoreNormalizationParametersDeserializer
    );

    protected static void setupScoreNormalizationParametersDeserializer(ObjectDeserializer<ScoreNormalizationParameters.Builder> op) {
        op.add(Builder::rankConstant, JsonpDeserializer.integerDeserializer(), "rank_constant");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.rankConstant);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ScoreNormalizationParameters other = (ScoreNormalizationParameters) o;
        return Objects.equals(this.rankConstant, other.rankConstant);
    }
}
