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
import org.opensearch.client.json.JsonData;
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

// typedef: _types.query_dsl.KnnMethodParameters

/**
 * Additional parameters for fine-tuning vector search. <code>ef_search</code> sets the number of vectors to examine with HNSW.
 * <code>nprobes</code> sets the number of buckets to examine with IVF. Starting with k-NN 3.9, engines may accept additional
 * engine-specific parameters, so other keys are allowed.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class KnnMethodParameters implements PlainJsonSerializable, ToCopyableBuilder<KnnMethodParameters.Builder, KnnMethodParameters> {

    @Nullable
    private final Integer efSearch;

    @Nonnull
    private final String key;

    @Nonnull
    private final JsonData metadata;

    @Nullable
    private final Integer nprobes;

    // ---------------------------------------------------------------------------------------------

    private KnnMethodParameters(Builder builder) {
        this.efSearch = builder.efSearch;
        this.key = ApiTypeHelper.requireNonNull(builder.key, this, "key");
        this.metadata = ApiTypeHelper.requireNonNull(builder.metadata, this, "metadata");
        this.nprobes = builder.nprobes;
    }

    public static KnnMethodParameters of(Function<KnnMethodParameters.Builder, ObjectBuilder<KnnMethodParameters>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The number of candidate vectors to examine during HNSW search. Higher <code>ef_search</code> values improve recall at the cost of
     * increased search latency.
     * <p>
     * API name: {@code ef_search}
     * </p>
     */
    @Nullable
    public final Integer efSearch() {
        return this.efSearch;
    }

    /**
     * Required -
     */
    @Nonnull
    public final String key() {
        return this.key;
    }

    /**
     * Required -
     */
    @Nonnull
    public final JsonData metadata() {
        return this.metadata;
    }

    /**
     * The number of buckets to examine during Faiss IVF search. Higher <code>nprobes</code> values improve recall at the cost of increased
     * search latency.
     * <p>
     * API name: {@code nprobes}
     * </p>
     */
    @Nullable
    public final Integer nprobes() {
        return this.nprobes;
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
        generator.writeKey(this.key);
        this.metadata.serialize(generator, mapper);
        if (this.efSearch != null) {
            generator.writeKey("ef_search");
            generator.write(this.efSearch);
        }

        if (this.nprobes != null) {
            generator.writeKey("nprobes");
            generator.write(this.nprobes);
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
     * Builder for {@link KnnMethodParameters}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, KnnMethodParameters> {
        @Nullable
        private Integer efSearch;
        private String key;
        private JsonData metadata;
        @Nullable
        private Integer nprobes;

        public Builder() {}

        private Builder(KnnMethodParameters o) {
            this.efSearch = o.efSearch;
            this.key = o.key;
            this.metadata = o.metadata;
            this.nprobes = o.nprobes;
        }

        private Builder(Builder o) {
            this.efSearch = o.efSearch;
            this.key = o.key;
            this.metadata = o.metadata;
            this.nprobes = o.nprobes;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The number of candidate vectors to examine during HNSW search. Higher <code>ef_search</code> values improve recall at the cost of
         * increased search latency.
         * <p>
         * API name: {@code ef_search}
         * </p>
         */
        @Nonnull
        public final Builder efSearch(@Nullable Integer value) {
            this.efSearch = value;
            return this;
        }

        /**
         * Required -
         */
        @Nonnull
        public final Builder key(String value) {
            this.key = value;
            return this;
        }

        /**
         * Required -
         */
        @Nonnull
        public final Builder metadata(JsonData value) {
            this.metadata = value;
            return this;
        }

        /**
         * The number of buckets to examine during Faiss IVF search. Higher <code>nprobes</code> values improve recall at the cost of
         * increased search latency.
         * <p>
         * API name: {@code nprobes}
         * </p>
         */
        @Nonnull
        public final Builder nprobes(@Nullable Integer value) {
            this.nprobes = value;
            return this;
        }

        /**
         * Builds a {@link KnnMethodParameters}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public KnnMethodParameters build() {
            _checkSingleUse();

            return new KnnMethodParameters(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link KnnMethodParameters}
     */
    public static final JsonpDeserializer<KnnMethodParameters> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        KnnMethodParameters::setupKnnMethodParametersDeserializer
    );

    protected static void setupKnnMethodParametersDeserializer(ObjectDeserializer<KnnMethodParameters.Builder> op) {
        op.add(Builder::efSearch, JsonpDeserializer.integerDeserializer(), "ef_search");
        op.add(Builder::nprobes, JsonpDeserializer.integerDeserializer(), "nprobes");
        op.setUnknownFieldHandler((builder, name, parser, mapper) -> {
            builder.key(name);
            builder.metadata(JsonData._DESERIALIZER.deserialize(parser, mapper));
        });
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.efSearch);
        result = 31 * result + this.key.hashCode();
        result = 31 * result + this.metadata.hashCode();
        result = 31 * result + Objects.hashCode(this.nprobes);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        KnnMethodParameters other = (KnnMethodParameters) o;
        return Objects.equals(this.efSearch, other.efSearch)
            && this.key.equals(other.key)
            && this.metadata.equals(other.metadata)
            && Objects.equals(this.nprobes, other.nprobes);
    }
}
