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
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.JsonpSerializable;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.json.UnionDeserializer;
import org.opensearch.client.opensearch.search_pipeline.ScoreCombination;
import org.opensearch.client.opensearch.search_pipeline.ScoreRankerCombination;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.TaggedUnion;
import org.opensearch.client.util.TaggedUnionUtils;

// typedef: _types.query_dsl.HybridFusionCombination

/**
 * The score combination configuration, in the form used by either the normalization processor or the score ranker processor.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class HybridFusionCombination implements TaggedUnion<HybridFusionCombination.Kind, Object>, PlainJsonSerializable {
    /**
     * {@link HybridFusionCombination} variant kinds.
     */
    public enum Kind {
        Rank,
        Score
    }

    private final Kind _kind;
    private final Object _value;

    @Override
    public final Kind _kind() {
        return _kind;
    }

    @Override
    public final Object _get() {
        return _value;
    }

    private HybridFusionCombination(Kind kind, Object value) {
        this._kind = kind;
        this._value = value;
    }

    private HybridFusionCombination(Builder builder) {
        this._kind = ApiTypeHelper.requireNonNull(builder._kind, builder, "<variant kind>");
        this._value = ApiTypeHelper.requireNonNull(builder._value, builder, "<variant value>");
    }

    public static HybridFusionCombination of(Function<HybridFusionCombination.Builder, ObjectBuilder<HybridFusionCombination>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Is this variant instance of kind {@code rank}?
     */
    public boolean isRank() {
        return _kind == Kind.Rank;
    }

    /**
     * Get the {@code rank} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code rank} kind.
     */
    public ScoreRankerCombination rank() {
        return TaggedUnionUtils.get(this, Kind.Rank);
    }

    /**
     * Is this variant instance of kind {@code score}?
     */
    public boolean isScore() {
        return _kind == Kind.Score;
    }

    /**
     * Get the {@code score} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code score} kind.
     */
    public ScoreCombination score() {
        return TaggedUnionUtils.get(this, Kind.Score);
    }

    @Override
    public void serialize(JsonGenerator generator, JsonpMapper mapper) {
        if (_value instanceof JsonpSerializable) {
            ((JsonpSerializable) _value).serialize(generator, mapper);
        }
    }

    @Nonnull
    public Builder toBuilder() {
        return new Builder(this);
    }

    @Nonnull
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends ObjectBuilderBase implements ObjectBuilder<HybridFusionCombination> {
        private Kind _kind;
        private Object _value;

        public Builder() {}

        private Builder(HybridFusionCombination o) {
            this._kind = o._kind;
            this._value = o._value;
        }

        public ObjectBuilder<HybridFusionCombination> rank(ScoreRankerCombination v) {
            this._kind = Kind.Rank;
            this._value = v;
            return this;
        }

        public ObjectBuilder<HybridFusionCombination> rank(
            Function<ScoreRankerCombination.Builder, ObjectBuilder<ScoreRankerCombination>> fn
        ) {
            return this.rank(fn.apply(new ScoreRankerCombination.Builder()).build());
        }

        public ObjectBuilder<HybridFusionCombination> score(ScoreCombination v) {
            this._kind = Kind.Score;
            this._value = v;
            return this;
        }

        public ObjectBuilder<HybridFusionCombination> score(Function<ScoreCombination.Builder, ObjectBuilder<ScoreCombination>> fn) {
            return this.score(fn.apply(new ScoreCombination.Builder()).build());
        }

        @Override
        public HybridFusionCombination build() {
            _checkSingleUse();
            return new HybridFusionCombination(this);
        }
    }

    private static JsonpDeserializer<HybridFusionCombination> buildHybridFusionCombinationDeserializer() {
        return new UnionDeserializer.Builder<HybridFusionCombination, Kind, Object>(HybridFusionCombination::new, false).addMember(
            Kind.Rank,
            ScoreRankerCombination._DESERIALIZER
        ).addMember(Kind.Score, ScoreCombination._DESERIALIZER).build();
    }

    public static final JsonpDeserializer<HybridFusionCombination> _DESERIALIZER = JsonpDeserializer.lazy(
        HybridFusionCombination::buildHybridFusionCombinationDeserializer
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this._kind);
        result = 31 * result + Objects.hashCode(this._value);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        HybridFusionCombination other = (HybridFusionCombination) o;
        return Objects.equals(this._kind, other._kind) && Objects.equals(this._value, other._value);
    }
}
