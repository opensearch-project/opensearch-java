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
import org.opensearch.client.json.JsonEnum;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.JsonpSerializable;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.TaggedUnion;
import org.opensearch.client.util.TaggedUnionUtils;

// typedef: _types.query_dsl.TermsLookup

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class TermsLookup implements TaggedUnion<TermsLookup.Kind, Object>, PlainJsonSerializable {
    /**
     * {@link TermsLookup} variant kinds.
     */
    public enum Kind implements JsonEnum {
        Id("id"),
        Query("query");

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
    private final Object _value;

    @Override
    public final Kind _kind() {
        return _kind;
    }

    @Override
    public final Object _get() {
        return _value;
    }

    @Nonnull
    private final String index;

    @Nonnull
    private final String path;

    @Nullable
    private final String routing;

    @Nullable
    private final Boolean store;

    private TermsLookup(Builder builder) {
        this.index = ApiTypeHelper.requireNonNull(builder.index, this, "index");
        this.path = ApiTypeHelper.requireNonNull(builder.path, this, "path");
        this.routing = builder.routing;
        this.store = builder.store;
        this._kind = ApiTypeHelper.requireNonNull(builder._kind, builder, "<variant kind>");
        this._value = ApiTypeHelper.requireNonNull(builder._value, builder, "<variant value>");
    }

    public static TermsLookup of(Function<TermsLookup.Builder, ObjectBuilder<TermsLookup>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - API name: {@code index}
     */
    @Nonnull
    public final String index() {
        return this.index;
    }

    /**
     * Required - API name: {@code path}
     */
    @Nonnull
    public final String path() {
        return this.path;
    }

    /**
     * API name: {@code routing}
     */
    @Nullable
    public final String routing() {
        return this.routing;
    }

    /**
     * API name: {@code store}
     */
    @Nullable
    public final Boolean store() {
        return this.store;
    }

    /**
     * Is this variant instance of kind {@code id}?
     */
    public boolean isId() {
        return _kind == Kind.Id;
    }

    /**
     * Get the {@code id} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code id} kind.
     */
    public String id() {
        return TaggedUnionUtils.get(this, Kind.Id);
    }

    /**
     * Is this variant instance of kind {@code query}?
     */
    public boolean isQuery() {
        return _kind == Kind.Query;
    }

    /**
     * Get the {@code query} variant value.
     *
     * @throws IllegalStateException if the current variant is not the {@code query} kind.
     */
    public Query query() {
        return TaggedUnionUtils.get(this, Kind.Query);
    }

    @Override
    public void serialize(JsonGenerator generator, JsonpMapper mapper) {
        generator.writeStartObject();
        generator.writeKey("index");
        generator.write(this.index);

        generator.writeKey("path");
        generator.write(this.path);

        if (this.routing != null) {
            generator.writeKey("routing");
            generator.write(this.routing);
        }

        if (this.store != null) {
            generator.writeKey("store");
            generator.write(this.store);
        }
        generator.writeKey(_kind.jsonValue());
        if (_value instanceof JsonpSerializable) {
            ((JsonpSerializable) _value).serialize(generator, mapper);
        } else {
            switch (_kind) {
                case Id:
                    generator.write(((String) this._value));
                    break;
            }
        }
        generator.writeEnd();
    }

    @Nonnull
    public Builder toBuilder() {
        return new Builder(this);
    }

    @Nonnull
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder extends ObjectBuilderBase {
        private Kind _kind;
        private Object _value;
        private String index;
        private String path;
        @Nullable
        private String routing;
        @Nullable
        private Boolean store;

        public Builder() {}

        private Builder(TermsLookup o) {
            this.index = o.index;
            this.path = o.path;
            this.routing = o.routing;
            this.store = o.store;
            this._kind = o._kind;
            this._value = o._value;
        }

        /**
         * Required - API name: {@code index}
         */
        @Nonnull
        public final Builder index(String value) {
            this.index = value;
            return this;
        }

        /**
         * Required - API name: {@code path}
         */
        @Nonnull
        public final Builder path(String value) {
            this.path = value;
            return this;
        }

        /**
         * API name: {@code routing}
         */
        @Nonnull
        public final Builder routing(@Nullable String value) {
            this.routing = value;
            return this;
        }

        /**
         * API name: {@code store}
         */
        @Nonnull
        public final Builder store(@Nullable Boolean value) {
            this.store = value;
            return this;
        }

        public ContainerBuilder id(String v) {
            this._kind = Kind.Id;
            this._value = v;
            return new ContainerBuilder();
        }

        public ContainerBuilder query(Query v) {
            this._kind = Kind.Query;
            this._value = v;
            return new ContainerBuilder();
        }

        public ContainerBuilder query(Function<Query.Builder, ObjectBuilder<Query>> fn) {
            return this.query(fn.apply(new Query.Builder()).build());
        }

        protected TermsLookup build() {
            _checkSingleUse();
            return new TermsLookup(this);
        }

        public class ContainerBuilder implements ObjectBuilder<TermsLookup> {
            private ContainerBuilder() {}

            /**
             * Required - API name: {@code index}
             */
            @Nonnull
            public final ContainerBuilder index(String value) {
                Builder.this.index = value;
                return this;
            }

            /**
             * Required - API name: {@code path}
             */
            @Nonnull
            public final ContainerBuilder path(String value) {
                Builder.this.path = value;
                return this;
            }

            /**
             * API name: {@code routing}
             */
            @Nonnull
            public final ContainerBuilder routing(@Nullable String value) {
                Builder.this.routing = value;
                return this;
            }

            /**
             * API name: {@code store}
             */
            @Nonnull
            public final ContainerBuilder store(@Nullable Boolean value) {
                Builder.this.store = value;
                return this;
            }

            @Override
            public TermsLookup build() {
                return Builder.this.build();
            }
        }
    }

    protected static void setupTermsLookupDeserializer(ObjectDeserializer<Builder> op) {
        op.add(Builder::index, JsonpDeserializer.stringDeserializer(), "index");
        op.add(Builder::path, JsonpDeserializer.stringDeserializer(), "path");
        op.add(Builder::routing, JsonpDeserializer.stringDeserializer(), "routing");
        op.add(Builder::store, JsonpDeserializer.booleanDeserializer(), "store");
        op.add(Builder::id, JsonpDeserializer.stringDeserializer(), "id");
        op.add(Builder::query, Query._DESERIALIZER, "query");
    }

    public static final JsonpDeserializer<TermsLookup> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        TermsLookup::setupTermsLookupDeserializer,
        Builder::build
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this._kind);
        result = 31 * result + Objects.hashCode(this._value);
        result = 31 * result + this.index.hashCode();
        result = 31 * result + this.path.hashCode();
        result = 31 * result + Objects.hashCode(this.routing);
        result = 31 * result + Objects.hashCode(this.store);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        TermsLookup other = (TermsLookup) o;
        return Objects.equals(this._kind, other._kind)
            && Objects.equals(this._value, other._value)
            && this.index.equals(other.index)
            && this.path.equals(other.path)
            && Objects.equals(this.routing, other.routing)
            && Objects.equals(this.store, other.store);
    }
}
