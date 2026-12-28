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

package org.opensearch.client.opensearch.cluster;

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
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: cluster.get_deployment.Request

/**
 * Returns current cluster deployments, optionally filtered by deployment ID. A missing or finished deployment ID returns an empty
 * deployments object.
 */
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class GetDeploymentRequest extends RequestBase
    implements
        ToCopyableBuilder<GetDeploymentRequest.Builder, GetDeploymentRequest> {

    @Nullable
    private final String deploymentId;

    // ---------------------------------------------------------------------------------------------

    private GetDeploymentRequest(Builder builder) {
        super(builder);
        this.deploymentId = builder.deploymentId;
    }

    public static GetDeploymentRequest of(Function<GetDeploymentRequest.Builder, ObjectBuilder<GetDeploymentRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The deployment ID.
     * <p>
     * API name: {@code deployment_id}
     * </p>
     */
    @Nullable
    public final String deploymentId() {
        return this.deploymentId;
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
     * Builder for {@link GetDeploymentRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, GetDeploymentRequest> {
        @Nullable
        private String deploymentId;

        public Builder() {}

        private Builder(GetDeploymentRequest o) {
            super(o);
            this.deploymentId = o.deploymentId;
        }

        private Builder(Builder o) {
            super(o);
            this.deploymentId = o.deploymentId;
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
         * The deployment ID.
         * <p>
         * API name: {@code deployment_id}
         * </p>
         */
        @Nonnull
        public final Builder deploymentId(@Nullable String value) {
            this.deploymentId = value;
            return this;
        }

        /**
         * Builds a {@link GetDeploymentRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public GetDeploymentRequest build() {
            _checkSingleUse();

            return new GetDeploymentRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code cluster.get_deployment}".
     */
    public static final Endpoint<GetDeploymentRequest, GetDeploymentResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "GET",
        // Request path
        request -> {
            final int _deploymentId = 1 << 0;

            int propsSet = 0;

            if (request.deploymentId() != null) propsSet |= _deploymentId;

            if (propsSet == 0) {
                return "/_cluster/deployment";
            }
            if (propsSet == (_deploymentId)) {
                StringBuilder buf = new StringBuilder();
                buf.append("/_cluster/deployment/");
                SimpleEndpoint.pathEncode(request.deploymentId, buf);
                return buf.toString();
            }

            throw SimpleEndpoint.noPathTemplateFound("path");
        },
        // Request parameters
        request -> {
            Map<String, String> params = new HashMap<>();
            request.applyQueryParameters(params);
            return params;
        },
        SimpleEndpoint.emptyMap(),
        false,
        GetDeploymentResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.deploymentId);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        GetDeploymentRequest other = (GetDeploymentRequest) o;
        return Objects.equals(this.deploymentId, other.deploymentId);
    }
}
