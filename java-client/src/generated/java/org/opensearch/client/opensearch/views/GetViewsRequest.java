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

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import org.opensearch.client.opensearch._types.ErrorResponse;
import org.opensearch.client.opensearch._types.RequestBase;
import org.opensearch.client.transport.Endpoint;
import org.opensearch.client.transport.endpoints.SimpleEndpoint;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: views.get.Request

/**
 * Returns a view by name.
 */
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class GetViewsRequest extends RequestBase implements ToCopyableBuilder<GetViewsRequest.Builder, GetViewsRequest> {

    @Nonnull
    private final String viewName;

    // ---------------------------------------------------------------------------------------------

    private GetViewsRequest(Builder builder) {
        super(builder);
        this.viewName = ApiTypeHelper.requireNonNull(builder.viewName, this, "viewName");
    }

    public static GetViewsRequest of(Function<GetViewsRequest.Builder, ObjectBuilder<GetViewsRequest>> fn) {
        return fn.apply(new Builder()).build();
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
     * Builder for {@link GetViewsRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, GetViewsRequest> {
        private String viewName;

        public Builder() {}

        private Builder(GetViewsRequest o) {
            super(o);
            this.viewName = o.viewName;
        }

        private Builder(Builder o) {
            super(o);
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
         * Builds a {@link GetViewsRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public GetViewsRequest build() {
            _checkSingleUse();

            return new GetViewsRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code views.get}".
     */
    public static final Endpoint<GetViewsRequest, GetViewsResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "GET",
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
        false,
        GetViewsResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.viewName.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        GetViewsRequest other = (GetViewsRequest) o;
        return this.viewName.equals(other.viewName);
    }
}
