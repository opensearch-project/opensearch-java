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

import jakarta.json.stream.JsonGenerator;
import java.util.HashMap;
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
import org.opensearch.client.opensearch.cluster.deployment.DeploymentAction;
import org.opensearch.client.transport.Endpoint;
import org.opensearch.client.transport.endpoints.SimpleEndpoint;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: cluster.transition_deployment.Request

/**
 * Drains nodes matching the supplied attributes or finishes a deployment. Finishing a missing deployment succeeds.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class TransitionDeploymentRequest extends RequestBase
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<TransitionDeploymentRequest.Builder, TransitionDeploymentRequest> {

    @Nonnull
    private final DeploymentAction action;

    @Nonnull
    private final Map<String, String> attributes;

    @Nonnull
    private final String deploymentId;

    // ---------------------------------------------------------------------------------------------

    private TransitionDeploymentRequest(Builder builder) {
        super(builder);
        this.action = ApiTypeHelper.requireNonNull(builder.action, this, "action");
        this.attributes = ApiTypeHelper.unmodifiable(builder.attributes);
        this.deploymentId = ApiTypeHelper.requireNonNull(builder.deploymentId, this, "deploymentId");
    }

    public static TransitionDeploymentRequest of(
        Function<TransitionDeploymentRequest.Builder, ObjectBuilder<TransitionDeploymentRequest>> fn
    ) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The deployment action.
     * <p>
     * API name: {@code action}
     * </p>
     */
    @Nonnull
    public final DeploymentAction action() {
        return this.action;
    }

    /**
     * Required for <code>drain</code>. Specifies the node attributes used to select nodes to drain. The keys must match those used by any
     * current deployments, and each key-value pair must be unique across deployments.
     * <p>
     * API name: {@code attributes}
     * </p>
     */
    @Nonnull
    public final Map<String, String> attributes() {
        return this.attributes;
    }

    /**
     * Required - The deployment ID. For <code>drain</code>, it must not start with an underscore or contain whitespace.
     * <p>
     * API name: {@code deployment_id}
     * </p>
     */
    @Nonnull
    public final String deploymentId() {
        return this.deploymentId;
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
        if (ApiTypeHelper.isDefined(this.attributes)) {
            generator.writeKey("attributes");
            generator.writeStartObject();
            for (Map.Entry<String, String> item0 : this.attributes.entrySet()) {
                generator.writeKey(item0.getKey());
                generator.write(item0.getValue());
            }
            generator.writeEnd();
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
     * Builder for {@link TransitionDeploymentRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder>
        implements
            CopyableBuilder<Builder, TransitionDeploymentRequest> {
        private DeploymentAction action;
        @Nullable
        private Map<String, String> attributes;
        private String deploymentId;

        public Builder() {}

        private Builder(TransitionDeploymentRequest o) {
            super(o);
            this.action = o.action;
            this.attributes = _mapCopy(o.attributes);
            this.deploymentId = o.deploymentId;
        }

        private Builder(Builder o) {
            super(o);
            this.action = o.action;
            this.attributes = _mapCopy(o.attributes);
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
         * Required - The deployment action.
         * <p>
         * API name: {@code action}
         * </p>
         */
        @Nonnull
        public final Builder action(DeploymentAction value) {
            this.action = value;
            return this;
        }

        /**
         * Required for <code>drain</code>. Specifies the node attributes used to select nodes to drain. The keys must match those used by
         * any current deployments, and each key-value pair must be unique across deployments.
         * <p>
         * API name: {@code attributes}
         * </p>
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>attributes</code>.
         * </p>
         */
        @Nonnull
        public final Builder attributes(Map<String, String> map) {
            this.attributes = _mapPutAll(this.attributes, map);
            return this;
        }

        /**
         * Required for <code>drain</code>. Specifies the node attributes used to select nodes to drain. The keys must match those used by
         * any current deployments, and each key-value pair must be unique across deployments.
         * <p>
         * API name: {@code attributes}
         * </p>
         *
         * <p>
         * Adds an entry to <code>attributes</code>.
         * </p>
         */
        @Nonnull
        public final Builder attributes(String key, String value) {
            this.attributes = _mapPut(this.attributes, key, value);
            return this;
        }

        /**
         * Required - The deployment ID. For <code>drain</code>, it must not start with an underscore or contain whitespace.
         * <p>
         * API name: {@code deployment_id}
         * </p>
         */
        @Nonnull
        public final Builder deploymentId(String value) {
            this.deploymentId = value;
            return this;
        }

        /**
         * Builds a {@link TransitionDeploymentRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public TransitionDeploymentRequest build() {
            _checkSingleUse();

            return new TransitionDeploymentRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link TransitionDeploymentRequest}
     */
    public static final JsonpDeserializer<TransitionDeploymentRequest> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        TransitionDeploymentRequest::setupTransitionDeploymentRequestDeserializer
    );

    protected static void setupTransitionDeploymentRequestDeserializer(ObjectDeserializer<TransitionDeploymentRequest.Builder> op) {
        op.add(Builder::attributes, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.stringDeserializer()), "attributes");
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code cluster.transition_deployment}".
     */
    public static final Endpoint<TransitionDeploymentRequest, TransitionDeploymentResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "POST",
        // Request path
        request -> {
            StringBuilder buf = new StringBuilder();
            buf.append("/_cluster/deployment/");
            SimpleEndpoint.pathEncode(request.deploymentId, buf);
            buf.append("/");
            SimpleEndpoint.pathEncode(request.action.jsonValue(), buf);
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
        TransitionDeploymentResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.action.hashCode();
        result = 31 * result + Objects.hashCode(this.attributes);
        result = 31 * result + this.deploymentId.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        TransitionDeploymentRequest other = (TransitionDeploymentRequest) o;
        return this.action.equals(other.action)
            && Objects.equals(this.attributes, other.attributes)
            && this.deploymentId.equals(other.deploymentId);
    }
}
