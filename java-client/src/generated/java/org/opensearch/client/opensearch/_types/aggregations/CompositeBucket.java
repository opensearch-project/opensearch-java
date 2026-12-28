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

package org.opensearch.client.opensearch._types.aggregations;

import jakarta.json.stream.JsonGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.json.ExternallyTaggedUnion;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.opensearch._types.FieldValue;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: _types.aggregations.CompositeBucket

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class CompositeBucket implements PlainJsonSerializable, ToCopyableBuilder<CompositeBucket.Builder, CompositeBucket> {

    @Nonnull
    private final Map<String, Aggregate> aggregations;

    private final long docCount;

    @Nonnull
    private final Map<String, FieldValue> key;

    // ---------------------------------------------------------------------------------------------

    private CompositeBucket(Builder builder) {
        this.aggregations = ApiTypeHelper.unmodifiable(builder.aggregations);
        this.docCount = ApiTypeHelper.requireNonNull(builder.docCount, this, "docCount");
        this.key = ApiTypeHelper.unmodifiableRequired(builder.key, this, "key");
    }

    public static CompositeBucket of(Function<CompositeBucket.Builder, ObjectBuilder<CompositeBucket>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Nested aggregations.
     */
    @Nonnull
    public final Map<String, Aggregate> aggregations() {
        return this.aggregations;
    }

    /**
     * Required - API name: {@code doc_count}
     */
    public final long docCount() {
        return this.docCount;
    }

    /**
     * Required - API name: {@code key}
     */
    @Nonnull
    public final Map<String, FieldValue> key() {
        return this.key;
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
        ExternallyTaggedUnion.serializeTypedKeysInner(this.aggregations, generator, mapper);
        generator.writeKey("doc_count");
        generator.write(this.docCount);

        generator.writeKey("key");
        generator.writeStartObject();
        for (Map.Entry<String, FieldValue> item0 : this.key.entrySet()) {
            generator.writeKey(item0.getKey());
            item0.getValue().serialize(generator, mapper);
        }
        generator.writeEnd();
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
     * Builder for {@link CompositeBucket}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, CompositeBucket> {
        @Nullable
        private Map<String, Aggregate> aggregations;
        private Long docCount;
        private Map<String, FieldValue> key;

        public Builder() {}

        private Builder(CompositeBucket o) {
            this.aggregations = _mapCopy(o.aggregations);
            this.docCount = o.docCount;
            this.key = _mapCopy(o.key);
        }

        private Builder(Builder o) {
            this.aggregations = _mapCopy(o.aggregations);
            this.docCount = o.docCount;
            this.key = _mapCopy(o.key);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Nested aggregations.
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>aggregations</code>.
         * </p>
         */
        @Nonnull
        public final Builder aggregations(Map<String, Aggregate> map) {
            this.aggregations = _mapPutAll(this.aggregations, map);
            return this;
        }

        /**
         * Nested aggregations.
         *
         * <p>
         * Adds an entry to <code>aggregations</code>.
         * </p>
         */
        @Nonnull
        public final Builder aggregations(String key, Aggregate value) {
            this.aggregations = _mapPut(this.aggregations, key, value);
            return this;
        }

        /**
         * Nested aggregations.
         *
         * <p>
         * Adds a value to <code>aggregations</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder aggregations(String key, Function<Aggregate.Builder, ObjectBuilder<Aggregate>> fn) {
            return aggregations(key, fn.apply(new Aggregate.Builder()).build());
        }

        /**
         * Required - API name: {@code doc_count}
         */
        @Nonnull
        public final Builder docCount(long value) {
            this.docCount = value;
            return this;
        }

        /**
         * Required - API name: {@code key}
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>key</code>.
         * </p>
         */
        @Nonnull
        public final Builder key(Map<String, FieldValue> map) {
            this.key = _mapPutAll(this.key, map);
            return this;
        }

        /**
         * Required - API name: {@code key}
         *
         * <p>
         * Adds an entry to <code>key</code>.
         * </p>
         */
        @Nonnull
        public final Builder key(String key, FieldValue value) {
            this.key = _mapPut(this.key, key, value);
            return this;
        }

        /**
         * Required - API name: {@code key}
         *
         * <p>
         * Adds a value to <code>key</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder key(String key, Function<FieldValue.Builder, ObjectBuilder<FieldValue>> fn) {
            return key(key, fn.apply(new FieldValue.Builder()).build());
        }

        /**
         * Builds a {@link CompositeBucket}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CompositeBucket build() {
            _checkSingleUse();

            return new CompositeBucket(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CompositeBucket}
     */
    public static final JsonpDeserializer<CompositeBucket> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CompositeBucket::setupCompositeBucketDeserializer
    );

    protected static void setupCompositeBucketDeserializer(ObjectDeserializer<CompositeBucket.Builder> op) {
        op.add(Builder::docCount, JsonpDeserializer.longDeserializer(), "doc_count");
        op.add(Builder::key, JsonpDeserializer.stringMapDeserializer(FieldValue._DESERIALIZER), "key");
        op.setUnknownFieldHandler((builder, name, parser, mapper) -> {
            if (builder.aggregations == null) {
                builder.aggregations = new HashMap<>();
            }
            Aggregate._TYPED_KEYS_DESERIALIZER.deserializeEntry(name, parser, mapper, builder.aggregations);
        });
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.aggregations);
        result = 31 * result + Long.hashCode(this.docCount);
        result = 31 * result + this.key.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CompositeBucket other = (CompositeBucket) o;
        return Objects.equals(this.aggregations, other.aggregations) && this.docCount == other.docCount && this.key.equals(other.key);
    }
}
