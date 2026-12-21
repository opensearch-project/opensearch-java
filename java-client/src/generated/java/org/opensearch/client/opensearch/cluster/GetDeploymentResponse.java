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
import java.util.Map;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.opensearch.cluster.deployment.Deployment;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: cluster.get_deployment.Response

/**
 * The current cluster deployments returned by the get deployment API.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class GetDeploymentResponse
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<GetDeploymentResponse.Builder, GetDeploymentResponse> {

    @Nonnull
    private final Map<String, Deployment> deployments;

    // ---------------------------------------------------------------------------------------------

    private GetDeploymentResponse(Builder builder) {
        this.deployments = ApiTypeHelper.unmodifiableRequired(builder.deployments, this, "deployments");
    }

    public static GetDeploymentResponse of(Function<GetDeploymentResponse.Builder, ObjectBuilder<GetDeploymentResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - Current deployments keyed by deployment ID.
     * <p>
     * API name: {@code deployments}
     * </p>
     */
    @Nonnull
    public final Map<String, Deployment> deployments() {
        return this.deployments;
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
        generator.writeKey("deployments");
        generator.writeStartObject();
        for (Map.Entry<String, Deployment> item0 : this.deployments.entrySet()) {
            generator.writeKey(item0.getKey());
            item0.getValue().serialize(generator, mapper);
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
     * Builder for {@link GetDeploymentResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, GetDeploymentResponse> {
        private Map<String, Deployment> deployments;

        public Builder() {}

        private Builder(GetDeploymentResponse o) {
            this.deployments = _mapCopy(o.deployments);
        }

        private Builder(Builder o) {
            this.deployments = _mapCopy(o.deployments);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - Current deployments keyed by deployment ID.
         * <p>
         * API name: {@code deployments}
         * </p>
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>deployments</code>.
         * </p>
         */
        @Nonnull
        public final Builder deployments(Map<String, Deployment> map) {
            this.deployments = _mapPutAll(this.deployments, map);
            return this;
        }

        /**
         * Required - Current deployments keyed by deployment ID.
         * <p>
         * API name: {@code deployments}
         * </p>
         *
         * <p>
         * Adds an entry to <code>deployments</code>.
         * </p>
         */
        @Nonnull
        public final Builder deployments(String key, Deployment value) {
            this.deployments = _mapPut(this.deployments, key, value);
            return this;
        }

        /**
         * Required - Current deployments keyed by deployment ID.
         * <p>
         * API name: {@code deployments}
         * </p>
         *
         * <p>
         * Adds a value to <code>deployments</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder deployments(String key, Function<Deployment.Builder, ObjectBuilder<Deployment>> fn) {
            return deployments(key, fn.apply(new Deployment.Builder()).build());
        }

        /**
         * Builds a {@link GetDeploymentResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public GetDeploymentResponse build() {
            _checkSingleUse();

            return new GetDeploymentResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link GetDeploymentResponse}
     */
    public static final JsonpDeserializer<GetDeploymentResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        GetDeploymentResponse::setupGetDeploymentResponseDeserializer
    );

    protected static void setupGetDeploymentResponseDeserializer(ObjectDeserializer<GetDeploymentResponse.Builder> op) {
        op.add(Builder::deployments, JsonpDeserializer.stringMapDeserializer(Deployment._DESERIALIZER), "deployments");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.deployments.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        GetDeploymentResponse other = (GetDeploymentResponse) o;
        return this.deployments.equals(other.deployments);
    }
}
