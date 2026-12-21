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

// typedef: rules.update.Request

/**
 * Updates an automatic tagging rule.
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
    private final String featureType;

    @Nonnull
    private final String id;

    @Nonnull
    private final List<String> indexPattern;

    @Nullable
    private final RulePrincipal principal;

    @Nullable
    private final String workloadGroup;

    // ---------------------------------------------------------------------------------------------

    private UpdateRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.featureType = ApiTypeHelper.requireNonNull(builder.featureType, this, "featureType");
        this.id = ApiTypeHelper.requireNonNull(builder.id, this, "id");
        this.indexPattern = ApiTypeHelper.unmodifiable(builder.indexPattern);
        this.principal = builder.principal;
        this.workloadGroup = builder.workloadGroup;
    }

    public static UpdateRequest of(Function<UpdateRequest.Builder, ObjectBuilder<UpdateRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * A description of the rule.
     * <p>
     * API name: {@code description}
     * </p>
     */
    @Nullable
    public final String description() {
        return this.description;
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
     * Required - The rule ID.
     * <p>
     * API name: {@code id}
     * </p>
     */
    @Nonnull
    public final String id() {
        return this.id;
    }

    /**
     * Index patterns matched by the rule.
     * <p>
     * API name: {@code index_pattern}
     * </p>
     */
    @Nonnull
    public final List<String> indexPattern() {
        return this.indexPattern;
    }

    /**
     * API name: {@code principal}
     */
    @Nullable
    public final RulePrincipal principal() {
        return this.principal;
    }

    /**
     * The workload group ID assigned by the rule.
     * <p>
     * API name: {@code workload_group}
     * </p>
     */
    @Nullable
    public final String workloadGroup() {
        return this.workloadGroup;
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

        if (ApiTypeHelper.isDefined(this.indexPattern)) {
            generator.writeKey("index_pattern");
            generator.writeStartArray();
            for (String item0 : this.indexPattern) {
                generator.write(item0);
            }
            generator.writeEnd();
        }

        if (this.principal != null) {
            generator.writeKey("principal");
            this.principal.serialize(generator, mapper);
        }

        if (this.workloadGroup != null) {
            generator.writeKey("workload_group");
            generator.write(this.workloadGroup);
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
     * Builder for {@link UpdateRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, UpdateRequest> {
        @Nullable
        private String description;
        private String featureType;
        private String id;
        @Nullable
        private List<String> indexPattern;
        @Nullable
        private RulePrincipal principal;
        @Nullable
        private String workloadGroup;

        public Builder() {}

        private Builder(UpdateRequest o) {
            super(o);
            this.description = o.description;
            this.featureType = o.featureType;
            this.id = o.id;
            this.indexPattern = _listCopy(o.indexPattern);
            this.principal = o.principal;
            this.workloadGroup = o.workloadGroup;
        }

        private Builder(Builder o) {
            super(o);
            this.description = o.description;
            this.featureType = o.featureType;
            this.id = o.id;
            this.indexPattern = _listCopy(o.indexPattern);
            this.principal = o.principal;
            this.workloadGroup = o.workloadGroup;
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
         * A description of the rule.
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
         * Required - The rule ID.
         * <p>
         * API name: {@code id}
         * </p>
         */
        @Nonnull
        public final Builder id(String value) {
            this.id = value;
            return this;
        }

        /**
         * Index patterns matched by the rule.
         * <p>
         * API name: {@code index_pattern}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>indexPattern</code>.
         * </p>
         */
        @Nonnull
        public final Builder indexPattern(List<String> list) {
            this.indexPattern = _listAddAll(this.indexPattern, list);
            return this;
        }

        /**
         * Index patterns matched by the rule.
         * <p>
         * API name: {@code index_pattern}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>indexPattern</code>.
         * </p>
         */
        @Nonnull
        public final Builder indexPattern(String value, String... values) {
            this.indexPattern = _listAdd(this.indexPattern, value, values);
            return this;
        }

        /**
         * API name: {@code principal}
         */
        @Nonnull
        public final Builder principal(@Nullable RulePrincipal value) {
            this.principal = value;
            return this;
        }

        /**
         * API name: {@code principal}
         */
        @Nonnull
        public final Builder principal(Function<RulePrincipal.Builder, ObjectBuilder<RulePrincipal>> fn) {
            return principal(fn.apply(new RulePrincipal.Builder()).build());
        }

        /**
         * The workload group ID assigned by the rule.
         * <p>
         * API name: {@code workload_group}
         * </p>
         */
        @Nonnull
        public final Builder workloadGroup(@Nullable String value) {
            this.workloadGroup = value;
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
        op.add(Builder::indexPattern, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "index_pattern");
        op.add(Builder::principal, RulePrincipal._DESERIALIZER, "principal");
        op.add(Builder::workloadGroup, JsonpDeserializer.stringDeserializer(), "workload_group");
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code rules.update}".
     */
    public static final Endpoint<UpdateRequest, UpdateResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "PUT",
        // Request path
        request -> {
            StringBuilder buf = new StringBuilder();
            buf.append("/_rules/");
            SimpleEndpoint.pathEncode(request.featureType, buf);
            buf.append("/");
            SimpleEndpoint.pathEncode(request.id, buf);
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
        result = 31 * result + this.featureType.hashCode();
        result = 31 * result + this.id.hashCode();
        result = 31 * result + Objects.hashCode(this.indexPattern);
        result = 31 * result + Objects.hashCode(this.principal);
        result = 31 * result + Objects.hashCode(this.workloadGroup);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        UpdateRequest other = (UpdateRequest) o;
        return Objects.equals(this.description, other.description)
            && this.featureType.equals(other.featureType)
            && this.id.equals(other.id)
            && Objects.equals(this.indexPattern, other.indexPattern)
            && Objects.equals(this.principal, other.principal)
            && Objects.equals(this.workloadGroup, other.workloadGroup);
    }
}
