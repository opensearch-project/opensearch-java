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

// typedef: views.update.Request

/**
 * Updates a view.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class UpdateRequest extends RequestBase
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<UpdateRequest.Builder, UpdateRequest> {

    @Nullable
    private final String description;

    @Nonnull
    private final List<ViewTarget> targets;

    @Nonnull
    private final String viewName;

    // ---------------------------------------------------------------------------------------------

    private UpdateRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.targets = ApiTypeHelper.unmodifiableRequired(builder.targets, this, "targets");
        this.viewName = ApiTypeHelper.requireNonNull(builder.viewName, this, "viewName");
    }

    public static UpdateRequest of(Function<UpdateRequest.Builder, ObjectBuilder<UpdateRequest>> fn) {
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
     * Required - API name: {@code targets}
     */
    @Nonnull
    public final List<ViewTarget> targets() {
        return this.targets;
    }

    /**
     * Required - The view name.
     * <p>
     * API name: {@code view_name}
     * </p>
     */
    @Nonnull
    public final String viewName() {
        return this.viewName;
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
     * Builder for {@link UpdateRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, UpdateRequest> {
        @Nullable
        private String description;
        private List<ViewTarget> targets;
        private String viewName;

        public Builder() {}

        private Builder(UpdateRequest o) {
            super(o);
            this.description = o.description;
            this.targets = _listCopy(o.targets);
            this.viewName = o.viewName;
        }

        private Builder(Builder o) {
            super(o);
            this.description = o.description;
            this.targets = _listCopy(o.targets);
            this.viewName = o.viewName;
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
         * Required - The view name.
         * <p>
         * API name: {@code view_name}
         * </p>
         */
        @Nonnull
        public final Builder viewName(String value) {
            this.viewName = value;
            return this;
        }

        /**
         * Builds a {@link UpdateRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public UpdateRequest build() {
            _checkSingleUse();

            return new UpdateRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link UpdateRequest}
     */
    public static final JsonpDeserializer<UpdateRequest> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        UpdateRequest::setupUpdateRequestDeserializer
    );

    protected static void setupUpdateRequestDeserializer(ObjectDeserializer<UpdateRequest.Builder> op) {
        op.add(Builder::description, JsonpDeserializer.stringDeserializer(), "description");
        op.add(Builder::targets, JsonpDeserializer.arrayDeserializer(ViewTarget._DESERIALIZER), "targets");
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code views.update}".
     */
    public static final Endpoint<UpdateRequest, UpdateResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "PUT",
        // Request path
        request -> {
            StringBuilder buf = new StringBuilder();
            buf.append("/views/");
            SimpleEndpoint.pathEncode(request.viewName, buf);
            return buf.toString();
        },
        // Request parameters
        request -> {
            Map<String, String> params = new HashMap<>();
            request.applyQueryParameters(params);
            return params;
        },
        SimpleEndpoint.emptyMap(),
        true,
        UpdateResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.description);
        result = 31 * result + this.targets.hashCode();
        result = 31 * result + this.viewName.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        UpdateRequest other = (UpdateRequest) o;
        return Objects.equals(this.description, other.description)
            && this.targets.equals(other.targets)
            && this.viewName.equals(other.viewName);
    }
}
