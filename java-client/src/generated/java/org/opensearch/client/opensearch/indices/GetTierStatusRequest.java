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

package org.opensearch.client.opensearch.indices;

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

// typedef: indices.get_tier_status.Request

/**
 * Returns the tiering status of an index. This is an experimental API. It requires the
 * <code>opensearch.experimental.feature.writable_warm_index.enabled</code> feature flag.
 */
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class GetTierStatusRequest extends RequestBase
    implements
        ToCopyableBuilder<GetTierStatusRequest.Builder, GetTierStatusRequest> {

    @Nullable
    private final Boolean detailed;

    @Nonnull
    private final String index;

    // ---------------------------------------------------------------------------------------------

    private GetTierStatusRequest(Builder builder) {
        super(builder);
        this.detailed = builder.detailed;
        this.index = ApiTypeHelper.requireNonNull(builder.index, this, "index");
    }

    public static GetTierStatusRequest of(Function<GetTierStatusRequest.Builder, ObjectBuilder<GetTierStatusRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * When <code>true</code>, includes the shards that are relocating (<code>shard_relocation_status</code>) in the response.
     * <p>
     * API name: {@code detailed}
     * </p>
     */
    @Nullable
    public final Boolean detailed() {
        return this.detailed;
    }

    /**
     * Required - The name of the index.
     * <p>
     * API name: {@code index}
     * </p>
     */
    @Nonnull
    public final String index() {
        return this.index;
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
     * Builder for {@link GetTierStatusRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, GetTierStatusRequest> {
        @Nullable
        private Boolean detailed;
        private String index;

        public Builder() {}

        private Builder(GetTierStatusRequest o) {
            super(o);
            this.detailed = o.detailed;
            this.index = o.index;
        }

        private Builder(Builder o) {
            super(o);
            this.detailed = o.detailed;
            this.index = o.index;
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
         * When <code>true</code>, includes the shards that are relocating (<code>shard_relocation_status</code>) in the response.
         * <p>
         * API name: {@code detailed}
         * </p>
         */
        @Nonnull
        public final Builder detailed(@Nullable Boolean value) {
            this.detailed = value;
            return this;
        }

        /**
         * Required - The name of the index.
         * <p>
         * API name: {@code index}
         * </p>
         */
        @Nonnull
        public final Builder index(String value) {
            this.index = value;
            return this;
        }

        /**
         * Builds a {@link GetTierStatusRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public GetTierStatusRequest build() {
            _checkSingleUse();

            return new GetTierStatusRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    @Override
    protected void applyQueryParameters(@Nonnull Map<String, String> params) {
        super.applyQueryParameters(params);
        if (this.detailed != null) {
            params.put("detailed", String.valueOf(this.detailed));
        }
    }

    /**
     * Endpoint "{@code indices.get_tier_status}".
     */
    public static final Endpoint<GetTierStatusRequest, GetTierStatusResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "GET",
        // Request path
        request -> {
            StringBuilder buf = new StringBuilder();
            buf.append("/");
            SimpleEndpoint.pathEncode(request.index, buf);
            buf.append("/_tier");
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
        GetTierStatusResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.detailed);
        result = 31 * result + this.index.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        GetTierStatusRequest other = (GetTierStatusRequest) o;
        return Objects.equals(this.detailed, other.detailed) && this.index.equals(other.index);
    }
}
