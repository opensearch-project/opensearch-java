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

package org.opensearch.client.opensearch.rules;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.opensearch._types.ErrorResponse;
import org.opensearch.client.opensearch._types.RequestBase;
import org.opensearch.client.transport.Endpoint;
import org.opensearch.client.transport.endpoints.SimpleEndpoint;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: rules.list.Request

/**
 * Returns rules for a feature type, optionally filtered by registered rule attributes.
 */
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class ListRequest extends RequestBase implements ToCopyableBuilder<ListRequest.Builder, ListRequest> {

    @Nonnull
    private final String featureType;

    @Nullable
    private final String indexPattern;

    @Nullable
    private final String principalRole;

    @Nullable
    private final String principalUsername;

    @Nullable
    private final String searchAfter;

    // ---------------------------------------------------------------------------------------------

    private ListRequest(Builder builder) {
        super(builder);
        this.featureType = ApiTypeHelper.requireNonNull(builder.featureType, this, "featureType");
        this.indexPattern = builder.indexPattern;
        this.principalRole = builder.principalRole;
        this.principalUsername = builder.principalUsername;
        this.searchAfter = builder.searchAfter;
    }

    public static ListRequest of(Function<ListRequest.Builder, ObjectBuilder<ListRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The registered feature type whose rules are managed.
     * <p>
     * API name: {@code feature_type}
     * </p>
     */
    @Nonnull
    public final String featureType() {
        return this.featureType;
    }

    /**
     * A comma-separated list of index patterns. Returns only rules whose <code>index_pattern</code> attribute matches one of the values.
     * <p>
     * API name: {@code index_pattern}
     * </p>
     */
    @Nullable
    public final String indexPattern() {
        return this.indexPattern;
    }

    /**
     * A comma-separated list of roles. Returns only rules whose <code>principal.role</code> attribute matches one of the values. Available
     * when the Security plugin is installed.
     * <p>
     * API name: {@code principal.role}
     * </p>
     */
    @Nullable
    public final String principalRole() {
        return this.principalRole;
    }

    /**
     * A comma-separated list of usernames. Returns only rules whose <code>principal.username</code> attribute matches one of the values.
     * Available when the Security plugin is installed.
     * <p>
     * API name: {@code principal.username}
     * </p>
     */
    @Nullable
    public final String principalUsername() {
        return this.principalUsername;
    }

    /**
     * The sort value returned by a previous request, used to retrieve the next page.
     * <p>
     * API name: {@code search_after}
     * </p>
     */
    @Nullable
    public final String searchAfter() {
        return this.searchAfter;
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
     * Builder for {@link ListRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, ListRequest> {
        private String featureType;
        @Nullable
        private String indexPattern;
        @Nullable
        private String principalRole;
        @Nullable
        private String principalUsername;
        @Nullable
        private String searchAfter;

        public Builder() {}

        private Builder(ListRequest o) {
            super(o);
            this.featureType = o.featureType;
            this.indexPattern = o.indexPattern;
            this.principalRole = o.principalRole;
            this.principalUsername = o.principalUsername;
            this.searchAfter = o.searchAfter;
        }

        private Builder(Builder o) {
            super(o);
            this.featureType = o.featureType;
            this.indexPattern = o.indexPattern;
            this.principalRole = o.principalRole;
            this.principalUsername = o.principalUsername;
            this.searchAfter = o.searchAfter;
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
         * Required - The registered feature type whose rules are managed.
         * <p>
         * API name: {@code feature_type}
         * </p>
         */
        @Nonnull
        public final Builder featureType(String value) {
            this.featureType = value;
            return this;
        }

        /**
         * A comma-separated list of index patterns. Returns only rules whose <code>index_pattern</code> attribute matches one of the
         * values.
         * <p>
         * API name: {@code index_pattern}
         * </p>
         */
        @Nonnull
        public final Builder indexPattern(@Nullable String value) {
            this.indexPattern = value;
            return this;
        }

        /**
         * A comma-separated list of roles. Returns only rules whose <code>principal.role</code> attribute matches one of the values.
         * Available when the Security plugin is installed.
         * <p>
         * API name: {@code principal.role}
         * </p>
         */
        @Nonnull
        public final Builder principalRole(@Nullable String value) {
            this.principalRole = value;
            return this;
        }

        /**
         * A comma-separated list of usernames. Returns only rules whose <code>principal.username</code> attribute matches one of the
         * values. Available when the Security plugin is installed.
         * <p>
         * API name: {@code principal.username}
         * </p>
         */
        @Nonnull
        public final Builder principalUsername(@Nullable String value) {
            this.principalUsername = value;
            return this;
        }

        /**
         * The sort value returned by a previous request, used to retrieve the next page.
         * <p>
         * API name: {@code search_after}
         * </p>
         */
        @Nonnull
        public final Builder searchAfter(@Nullable String value) {
            this.searchAfter = value;
            return this;
        }

        /**
         * Builds a {@link ListRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ListRequest build() {
            _checkSingleUse();

            return new ListRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    @Override
    protected void applyQueryParameters(@Nonnull Map<String, String> params) {
        super.applyQueryParameters(params);
        if (this.indexPattern != null) {
            params.put("index_pattern", this.indexPattern);
        }
        if (this.principalRole != null) {
            params.put("principal.role", this.principalRole);
        }
        if (this.principalUsername != null) {
            params.put("principal.username", this.principalUsername);
        }
        if (this.searchAfter != null) {
            params.put("search_after", this.searchAfter);
        }
    }

    /**
     * Endpoint "{@code rules.list}".
     */
    public static final Endpoint<ListRequest, ListResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "GET",
        // Request path
        request -> {
            StringBuilder buf = new StringBuilder();
            buf.append("/_rules/");
            SimpleEndpoint.pathEncode(request.featureType, buf);
            buf.append("/");
            return buf.toString();
        },
        // Request parameters
        request -> {
            Map<String, String> params = new HashMap<>();
            request.applyQueryParameters(params);
            return params;
        },
        SimpleEndpoint.emptyMap(),
        false,
        ListResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.featureType.hashCode();
        result = 31 * result + Objects.hashCode(this.indexPattern);
        result = 31 * result + Objects.hashCode(this.principalRole);
        result = 31 * result + Objects.hashCode(this.principalUsername);
        result = 31 * result + Objects.hashCode(this.searchAfter);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ListRequest other = (ListRequest) o;
        return this.featureType.equals(other.featureType)
            && Objects.equals(this.indexPattern, other.indexPattern)
            && Objects.equals(this.principalRole, other.principalRole)
            && Objects.equals(this.principalUsername, other.principalUsername)
            && Objects.equals(this.searchAfter, other.searchAfter);
    }
}
