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

package org.opensearch.client.opensearch.cluster.deployment;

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
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: cluster.deployment.Deployment

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class Deployment implements PlainJsonSerializable, ToCopyableBuilder<Deployment.Builder, Deployment> {

    @Nonnull
    private final Map<String, String> attributes;

    @Nonnull
    private final DeploymentState state;

    // ---------------------------------------------------------------------------------------------

    private Deployment(Builder builder) {
        this.attributes = ApiTypeHelper.unmodifiableRequired(builder.attributes, this, "attributes");
        this.state = ApiTypeHelper.requireNonNull(builder.state, this, "state");
    }

    public static Deployment of(Function<Deployment.Builder, ObjectBuilder<Deployment>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The node attributes that select the nodes in this deployment.
     * <p>
     * API name: {@code attributes}
     * </p>
     */
    @Nonnull
    public final Map<String, String> attributes() {
        return this.attributes;
    }

    /**
     * Required - The current state of the deployment.
     * <p>
     * API name: {@code state}
     * </p>
     */
    @Nonnull
    public final DeploymentState state() {
        return this.state;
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
        generator.writeKey("attributes");
        generator.writeStartObject();
        for (Map.Entry<String, String> item0 : this.attributes.entrySet()) {
            generator.writeKey(item0.getKey());
            generator.write(item0.getValue());
        }
        generator.writeEnd();

        generator.writeKey("state");
        this.state.serialize(generator, mapper);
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
     * Builder for {@link Deployment}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, Deployment> {
        private Map<String, String> attributes;
        private DeploymentState state;

        public Builder() {}

        private Builder(Deployment o) {
            this.attributes = _mapCopy(o.attributes);
            this.state = o.state;
        }

        private Builder(Builder o) {
            this.attributes = _mapCopy(o.attributes);
            this.state = o.state;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The node attributes that select the nodes in this deployment.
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
         * Required - The node attributes that select the nodes in this deployment.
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
         * Required - The current state of the deployment.
         * <p>
         * API name: {@code state}
         * </p>
         */
        @Nonnull
        public final Builder state(DeploymentState value) {
            this.state = value;
            return this;
        }

        /**
         * Builds a {@link Deployment}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public Deployment build() {
            _checkSingleUse();

            return new Deployment(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link Deployment}
     */
    public static final JsonpDeserializer<Deployment> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        Deployment::setupDeploymentDeserializer
    );

    protected static void setupDeploymentDeserializer(ObjectDeserializer<Deployment.Builder> op) {
        op.add(Builder::attributes, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.stringDeserializer()), "attributes");
        op.add(Builder::state, DeploymentState._DESERIALIZER, "state");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.attributes.hashCode();
        result = 31 * result + this.state.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Deployment other = (Deployment) o;
        return this.attributes.equals(other.attributes) && this.state.equals(other.state);
    }
}
