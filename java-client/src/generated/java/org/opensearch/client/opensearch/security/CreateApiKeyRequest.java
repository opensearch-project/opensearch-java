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

package org.opensearch.client.opensearch.security;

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

// typedef: security.create_api_key.Request

/**
 * Creates a new API key with the specified permissions and duration.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class CreateApiKeyRequest extends RequestBase
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<CreateApiKeyRequest.Builder, CreateApiKeyRequest> {

    @Nonnull
    private final List<String> clusterPermissions;

    @Nullable
    private final Long durationSeconds;

    @Nonnull
    private final List<ApiKeyIndexPermission> indexPermissions;

    @Nonnull
    private final String name;

    // ---------------------------------------------------------------------------------------------

    private CreateApiKeyRequest(Builder builder) {
        super(builder);
        this.clusterPermissions = ApiTypeHelper.unmodifiable(builder.clusterPermissions);
        this.durationSeconds = builder.durationSeconds;
        this.indexPermissions = ApiTypeHelper.unmodifiable(builder.indexPermissions);
        this.name = ApiTypeHelper.requireNonNull(builder.name, this, "name");
    }

    public static CreateApiKeyRequest of(Function<CreateApiKeyRequest.Builder, ObjectBuilder<CreateApiKeyRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * API name: {@code cluster_permissions}
     */
    @Nonnull
    public final List<String> clusterPermissions() {
        return this.clusterPermissions;
    }

    /**
     * Duration in seconds until the key expires.
     * <p>
     * API name: {@code duration_seconds}
     * </p>
     */
    @Nullable
    public final Long durationSeconds() {
        return this.durationSeconds;
    }

    /**
     * API name: {@code index_permissions}
     */
    @Nonnull
    public final List<ApiKeyIndexPermission> indexPermissions() {
        return this.indexPermissions;
    }

    /**
     * Required - A unique name for the API key.
     * <p>
     * API name: {@code name}
     * </p>
     */
    @Nonnull
    public final String name() {
        return this.name;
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
        if (ApiTypeHelper.isDefined(this.clusterPermissions)) {
            generator.writeKey("cluster_permissions");
            generator.writeStartArray();
            for (String item0 : this.clusterPermissions) {
                generator.write(item0);
            }
            generator.writeEnd();
        }

        if (this.durationSeconds != null) {
            generator.writeKey("duration_seconds");
            generator.write(this.durationSeconds);
        }

        if (ApiTypeHelper.isDefined(this.indexPermissions)) {
            generator.writeKey("index_permissions");
            generator.writeStartArray();
            for (ApiKeyIndexPermission item0 : this.indexPermissions) {
                item0.serialize(generator, mapper);
            }
            generator.writeEnd();
        }

        generator.writeKey("name");
        generator.write(this.name);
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
     * Builder for {@link CreateApiKeyRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, CreateApiKeyRequest> {
        @Nullable
        private List<String> clusterPermissions;
        @Nullable
        private Long durationSeconds;
        @Nullable
        private List<ApiKeyIndexPermission> indexPermissions;
        private String name;

        public Builder() {}

        private Builder(CreateApiKeyRequest o) {
            super(o);
            this.clusterPermissions = _listCopy(o.clusterPermissions);
            this.durationSeconds = o.durationSeconds;
            this.indexPermissions = _listCopy(o.indexPermissions);
            this.name = o.name;
        }

        private Builder(Builder o) {
            super(o);
            this.clusterPermissions = _listCopy(o.clusterPermissions);
            this.durationSeconds = o.durationSeconds;
            this.indexPermissions = _listCopy(o.indexPermissions);
            this.name = o.name;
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
         * API name: {@code cluster_permissions}
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>clusterPermissions</code>.
         * </p>
         */
        @Nonnull
        public final Builder clusterPermissions(List<String> list) {
            this.clusterPermissions = _listAddAll(this.clusterPermissions, list);
            return this;
        }

        /**
         * API name: {@code cluster_permissions}
         *
         * <p>
         * Adds one or more values to <code>clusterPermissions</code>.
         * </p>
         */
        @Nonnull
        public final Builder clusterPermissions(String value, String... values) {
            this.clusterPermissions = _listAdd(this.clusterPermissions, value, values);
            return this;
        }

        /**
         * Duration in seconds until the key expires.
         * <p>
         * API name: {@code duration_seconds}
         * </p>
         */
        @Nonnull
        public final Builder durationSeconds(@Nullable Long value) {
            this.durationSeconds = value;
            return this;
        }

        /**
         * API name: {@code index_permissions}
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>indexPermissions</code>.
         * </p>
         */
        @Nonnull
        public final Builder indexPermissions(List<ApiKeyIndexPermission> list) {
            this.indexPermissions = _listAddAll(this.indexPermissions, list);
            return this;
        }

        /**
         * API name: {@code index_permissions}
         *
         * <p>
         * Adds one or more values to <code>indexPermissions</code>.
         * </p>
         */
        @Nonnull
        public final Builder indexPermissions(ApiKeyIndexPermission value, ApiKeyIndexPermission... values) {
            this.indexPermissions = _listAdd(this.indexPermissions, value, values);
            return this;
        }

        /**
         * API name: {@code index_permissions}
         *
         * <p>
         * Adds a value to <code>indexPermissions</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder indexPermissions(Function<ApiKeyIndexPermission.Builder, ObjectBuilder<ApiKeyIndexPermission>> fn) {
            return indexPermissions(fn.apply(new ApiKeyIndexPermission.Builder()).build());
        }

        /**
         * Required - A unique name for the API key.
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
         * Builds a {@link CreateApiKeyRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CreateApiKeyRequest build() {
            _checkSingleUse();

            return new CreateApiKeyRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CreateApiKeyRequest}
     */
    public static final JsonpDeserializer<CreateApiKeyRequest> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CreateApiKeyRequest::setupCreateApiKeyRequestDeserializer
    );

    protected static void setupCreateApiKeyRequestDeserializer(ObjectDeserializer<CreateApiKeyRequest.Builder> op) {
        op.add(
            Builder::clusterPermissions,
            JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()),
            "cluster_permissions"
        );
        op.add(Builder::durationSeconds, JsonpDeserializer.longDeserializer(), "duration_seconds");
        op.add(Builder::indexPermissions, JsonpDeserializer.arrayDeserializer(ApiKeyIndexPermission._DESERIALIZER), "index_permissions");
        op.add(Builder::name, JsonpDeserializer.stringDeserializer(), "name");
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code security.create_api_key}".
     */
    public static final Endpoint<CreateApiKeyRequest, CreateApiKeyResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "POST",
        // Request path
        request -> "/_plugins/_security/api/apitokens",
        // Request parameters
        request -> {
            Map<String, String> params = new HashMap<>();
            request.applyQueryParameters(params);
            return params;
        },
        SimpleEndpoint.emptyMap(),
        true,
        CreateApiKeyResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.clusterPermissions);
        result = 31 * result + Objects.hashCode(this.durationSeconds);
        result = 31 * result + Objects.hashCode(this.indexPermissions);
        result = 31 * result + this.name.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateApiKeyRequest other = (CreateApiKeyRequest) o;
        return Objects.equals(this.clusterPermissions, other.clusterPermissions)
            && Objects.equals(this.durationSeconds, other.durationSeconds)
            && Objects.equals(this.indexPermissions, other.indexPermissions)
            && this.name.equals(other.name);
    }
}
