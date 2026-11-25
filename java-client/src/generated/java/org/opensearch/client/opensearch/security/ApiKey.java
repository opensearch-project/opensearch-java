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
import java.util.List;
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
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: security.ApiKey

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class ApiKey implements PlainJsonSerializable, ToCopyableBuilder<ApiKey.Builder, ApiKey> {

    @Nonnull
    private final List<String> clusterPermissions;

    @Nullable
    private final String createdBy;

    @Nullable
    private final Long expiresAt;

    @Nullable
    private final Long iat;

    @Nullable
    private final String id;

    @Nonnull
    private final List<ApiKeyIndexPermission> indexPermissions;

    @Nullable
    private final String name;

    @Nullable
    private final Long revokedAt;

    // ---------------------------------------------------------------------------------------------

    private ApiKey(Builder builder) {
        this.clusterPermissions = ApiTypeHelper.unmodifiable(builder.clusterPermissions);
        this.createdBy = builder.createdBy;
        this.expiresAt = builder.expiresAt;
        this.iat = builder.iat;
        this.id = builder.id;
        this.indexPermissions = ApiTypeHelper.unmodifiable(builder.indexPermissions);
        this.name = builder.name;
        this.revokedAt = builder.revokedAt;
    }

    public static ApiKey of(Function<ApiKey.Builder, ObjectBuilder<ApiKey>> fn) {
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
     * API name: {@code created_by}
     */
    @Nullable
    public final String createdBy() {
        return this.createdBy;
    }

    /**
     * API name: {@code expires_at}
     */
    @Nullable
    public final Long expiresAt() {
        return this.expiresAt;
    }

    /**
     * API name: {@code iat}
     */
    @Nullable
    public final Long iat() {
        return this.iat;
    }

    /**
     * API name: {@code id}
     */
    @Nullable
    public final String id() {
        return this.id;
    }

    /**
     * API name: {@code index_permissions}
     */
    @Nonnull
    public final List<ApiKeyIndexPermission> indexPermissions() {
        return this.indexPermissions;
    }

    /**
     * API name: {@code name}
     */
    @Nullable
    public final String name() {
        return this.name;
    }

    /**
     * API name: {@code revoked_at}
     */
    @Nullable
    public final Long revokedAt() {
        return this.revokedAt;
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

        if (this.createdBy != null) {
            generator.writeKey("created_by");
            generator.write(this.createdBy);
        }

        if (this.expiresAt != null) {
            generator.writeKey("expires_at");
            generator.write(this.expiresAt);
        }

        if (this.iat != null) {
            generator.writeKey("iat");
            generator.write(this.iat);
        }

        if (this.id != null) {
            generator.writeKey("id");
            generator.write(this.id);
        }

        if (ApiTypeHelper.isDefined(this.indexPermissions)) {
            generator.writeKey("index_permissions");
            generator.writeStartArray();
            for (ApiKeyIndexPermission item0 : this.indexPermissions) {
                item0.serialize(generator, mapper);
            }
            generator.writeEnd();
        }

        if (this.name != null) {
            generator.writeKey("name");
            generator.write(this.name);
        }

        if (this.revokedAt != null) {
            generator.writeKey("revoked_at");
            generator.write(this.revokedAt);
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
     * Builder for {@link ApiKey}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, ApiKey> {
        @Nullable
        private List<String> clusterPermissions;
        @Nullable
        private String createdBy;
        @Nullable
        private Long expiresAt;
        @Nullable
        private Long iat;
        @Nullable
        private String id;
        @Nullable
        private List<ApiKeyIndexPermission> indexPermissions;
        @Nullable
        private String name;
        @Nullable
        private Long revokedAt;

        public Builder() {}

        private Builder(ApiKey o) {
            this.clusterPermissions = _listCopy(o.clusterPermissions);
            this.createdBy = o.createdBy;
            this.expiresAt = o.expiresAt;
            this.iat = o.iat;
            this.id = o.id;
            this.indexPermissions = _listCopy(o.indexPermissions);
            this.name = o.name;
            this.revokedAt = o.revokedAt;
        }

        private Builder(Builder o) {
            this.clusterPermissions = _listCopy(o.clusterPermissions);
            this.createdBy = o.createdBy;
            this.expiresAt = o.expiresAt;
            this.iat = o.iat;
            this.id = o.id;
            this.indexPermissions = _listCopy(o.indexPermissions);
            this.name = o.name;
            this.revokedAt = o.revokedAt;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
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
         * API name: {@code created_by}
         */
        @Nonnull
        public final Builder createdBy(@Nullable String value) {
            this.createdBy = value;
            return this;
        }

        /**
         * API name: {@code expires_at}
         */
        @Nonnull
        public final Builder expiresAt(@Nullable Long value) {
            this.expiresAt = value;
            return this;
        }

        /**
         * API name: {@code iat}
         */
        @Nonnull
        public final Builder iat(@Nullable Long value) {
            this.iat = value;
            return this;
        }

        /**
         * API name: {@code id}
         */
        @Nonnull
        public final Builder id(@Nullable String value) {
            this.id = value;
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
         * API name: {@code name}
         */
        @Nonnull
        public final Builder name(@Nullable String value) {
            this.name = value;
            return this;
        }

        /**
         * API name: {@code revoked_at}
         */
        @Nonnull
        public final Builder revokedAt(@Nullable Long value) {
            this.revokedAt = value;
            return this;
        }

        /**
         * Builds a {@link ApiKey}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ApiKey build() {
            _checkSingleUse();

            return new ApiKey(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link ApiKey}
     */
    public static final JsonpDeserializer<ApiKey> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        ApiKey::setupApiKeyDeserializer
    );

    protected static void setupApiKeyDeserializer(ObjectDeserializer<ApiKey.Builder> op) {
        op.add(
            Builder::clusterPermissions,
            JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()),
            "cluster_permissions"
        );
        op.add(Builder::createdBy, JsonpDeserializer.stringDeserializer(), "created_by");
        op.add(Builder::expiresAt, JsonpDeserializer.longDeserializer(), "expires_at");
        op.add(Builder::iat, JsonpDeserializer.longDeserializer(), "iat");
        op.add(Builder::id, JsonpDeserializer.stringDeserializer(), "id");
        op.add(Builder::indexPermissions, JsonpDeserializer.arrayDeserializer(ApiKeyIndexPermission._DESERIALIZER), "index_permissions");
        op.add(Builder::name, JsonpDeserializer.stringDeserializer(), "name");
        op.add(Builder::revokedAt, JsonpDeserializer.longDeserializer(), "revoked_at");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.clusterPermissions);
        result = 31 * result + Objects.hashCode(this.createdBy);
        result = 31 * result + Objects.hashCode(this.expiresAt);
        result = 31 * result + Objects.hashCode(this.iat);
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.indexPermissions);
        result = 31 * result + Objects.hashCode(this.name);
        result = 31 * result + Objects.hashCode(this.revokedAt);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ApiKey other = (ApiKey) o;
        return Objects.equals(this.clusterPermissions, other.clusterPermissions)
            && Objects.equals(this.createdBy, other.createdBy)
            && Objects.equals(this.expiresAt, other.expiresAt)
            && Objects.equals(this.iat, other.iat)
            && Objects.equals(this.id, other.id)
            && Objects.equals(this.indexPermissions, other.indexPermissions)
            && Objects.equals(this.name, other.name)
            && Objects.equals(this.revokedAt, other.revokedAt);
    }
}
