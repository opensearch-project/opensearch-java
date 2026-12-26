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

package org.opensearch.client.opensearch.views;

import jakarta.json.stream.JsonGenerator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import org.opensearch.client.opensearch._types.ErrorResponse;
import org.opensearch.client.opensearch._types.RequestBase;
import org.opensearch.client.transport.Endpoint;
import org.opensearch.client.transport.endpoints.SimpleEndpoint;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: views.create.Request

/**
 * Creates a view.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class CreateViewsRequest extends RequestBase
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<CreateViewsRequest.Builder, CreateViewsRequest> {

    @Nullable
    private final String description;

    @Nonnull
    private final String name;

    @Nonnull
    private final List<ViewTarget> targets;

    // ---------------------------------------------------------------------------------------------

    private CreateViewsRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.name = ApiTypeHelper.requireNonNull(builder.name, this, "name");
        this.targets = ApiTypeHelper.unmodifiableRequired(builder.targets, this, "targets");
    }

    public static CreateViewsRequest of(Function<CreateViewsRequest.Builder, ObjectBuilder<CreateViewsRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * A description of the view.
     * <p>
     * API name: {@code description}
     * </p>
     */
    @Nullable
    public final String description() {
        return this.description;
    }

    /**
     * Required - The view name.
     * <p>
     * API name: {@code name}
     * </p>
     */
    @Nonnull
    public final String name() {
        return this.name;
    }

    /**
     * Required - API name: {@code targets}
     */
    @Nonnull
    public final List<ViewTarget> targets() {
        return this.targets;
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
        if (this.description != null) {
            generator.writeKey("description");
            generator.write(this.description);
        }

        generator.writeKey("name");
        generator.write(this.name);

        generator.writeKey("targets");
        generator.writeStartArray();
        for (ViewTarget item0 : this.targets) {
            item0.serialize(generator, mapper);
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
     * Builder for {@link CreateViewsRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, CreateViewsRequest> {
        @Nullable
        private String description;
        private String name;
        private List<ViewTarget> targets;

        public Builder() {}

        private Builder(CreateViewsRequest o) {
            super(o);
            this.description = o.description;
            this.name = o.name;
            this.targets = _listCopy(o.targets);
        }

        private Builder(Builder o) {
            super(o);
            this.description = o.description;
            this.name = o.name;
            this.targets = _listCopy(o.targets);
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
         * A description of the view.
         * <p>
         * API name: {@code description}
         * </p>
         */
        @Nonnull
        public final Builder description(@Nullable String value) {
            this.description = value;
            return this;
        }

        /**
         * Required - The view name.
         * <p>
         * API name: {@code name}
         * </p>
         */
        @Nonnull
        public final Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required - API name: {@code targets}
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>targets</code>.
         * </p>
         */
        @Nonnull
        public final Builder targets(List<ViewTarget> list) {
            this.targets = _listAddAll(this.targets, list);
            return this;
        }

        /**
         * Required - API name: {@code targets}
         *
         * <p>
         * Adds one or more values to <code>targets</code>.
         * </p>
         */
        @Nonnull
        public final Builder targets(ViewTarget value, ViewTarget... values) {
            this.targets = _listAdd(this.targets, value, values);
            return this;
        }

        /**
         * Required - API name: {@code targets}
         *
         * <p>
         * Adds a value to <code>targets</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder targets(Function<ViewTarget.Builder, ObjectBuilder<ViewTarget>> fn) {
            return targets(fn.apply(new ViewTarget.Builder()).build());
        }

        /**
         * Builds a {@link CreateViewsRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CreateViewsRequest build() {
            _checkSingleUse();

            return new CreateViewsRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CreateViewsRequest}
     */
    public static final JsonpDeserializer<CreateViewsRequest> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CreateViewsRequest::setupCreateViewsRequestDeserializer
    );

    protected static void setupCreateViewsRequestDeserializer(ObjectDeserializer<CreateViewsRequest.Builder> op) {
        op.add(Builder::description, JsonpDeserializer.stringDeserializer(), "description");
        op.add(Builder::name, JsonpDeserializer.stringDeserializer(), "name");
        op.add(Builder::targets, JsonpDeserializer.arrayDeserializer(ViewTarget._DESERIALIZER), "targets");
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code views.create}".
     */
    public static final Endpoint<CreateViewsRequest, CreateViewsResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "POST",
        // Request path
        request -> "/views",
        // Request parameters
        request -> {
            Map<String, String> params = new HashMap<>();
            request.applyQueryParameters(params);
            return params;
        },
        SimpleEndpoint.emptyMap(),
        true,
        CreateViewsResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.description);
        result = 31 * result + this.name.hashCode();
        result = 31 * result + this.targets.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateViewsRequest other = (CreateViewsRequest) o;
        return Objects.equals(this.description, other.description) && this.name.equals(other.name) && this.targets.equals(other.targets);
    }
}
