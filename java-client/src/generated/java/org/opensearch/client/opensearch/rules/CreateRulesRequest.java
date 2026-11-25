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

// typedef: rules.create.Request

/**
 * Creates an automatic tagging rule for a feature type.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class CreateRulesRequest extends RequestBase
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<CreateRulesRequest.Builder, CreateRulesRequest> {

    @Nonnull
    private final String description;

    @Nonnull
    private final String featureType;

    @Nonnull
    private final List<String> indexPattern;

    @Nullable
    private final RulePrincipal principal;

    @Nonnull
    private final String workloadGroup;

    // ---------------------------------------------------------------------------------------------

    private CreateRulesRequest(Builder builder) {
        super(builder);
        this.description = ApiTypeHelper.requireNonNull(builder.description, this, "description");
        this.featureType = ApiTypeHelper.requireNonNull(builder.featureType, this, "featureType");
        this.indexPattern = ApiTypeHelper.unmodifiable(builder.indexPattern);
        this.principal = builder.principal;
        this.workloadGroup = ApiTypeHelper.requireNonNull(builder.workloadGroup, this, "workloadGroup");
    }

    public static CreateRulesRequest of(Function<CreateRulesRequest.Builder, ObjectBuilder<CreateRulesRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - A description of the rule.
     * <p>
     * API name: {@code description}
     * </p>
     */
    @Nonnull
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
     * Required - The workload group ID assigned by the rule.
     * <p>
     * API name: {@code workload_group}
     * </p>
     */
    @Nonnull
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
        generator.writeKey("description");
        generator.write(this.description);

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

        generator.writeKey("workload_group");
        generator.write(this.workloadGroup);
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
     * Builder for {@link CreateRulesRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, CreateRulesRequest> {
        private String description;
        private String featureType;
        @Nullable
        private List<String> indexPattern;
        @Nullable
        private RulePrincipal principal;
        private String workloadGroup;

        public Builder() {}

        private Builder(CreateRulesRequest o) {
            super(o);
            this.description = o.description;
            this.featureType = o.featureType;
            this.indexPattern = _listCopy(o.indexPattern);
            this.principal = o.principal;
            this.workloadGroup = o.workloadGroup;
        }

        private Builder(Builder o) {
            super(o);
            this.description = o.description;
            this.featureType = o.featureType;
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
         * Required - A description of the rule.
         * <p>
         * API name: {@code description}
         * </p>
         */
        @Nonnull
        public final Builder description(String value) {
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
         * Required - The workload group ID assigned by the rule.
         * <p>
         * API name: {@code workload_group}
         * </p>
         */
        @Nonnull
        public final Builder workloadGroup(String value) {
            this.workloadGroup = value;
            return this;
        }

        /**
         * Builds a {@link CreateRulesRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CreateRulesRequest build() {
            _checkSingleUse();

            return new CreateRulesRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CreateRulesRequest}
     */
    public static final JsonpDeserializer<CreateRulesRequest> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CreateRulesRequest::setupCreateRulesRequestDeserializer
    );

    protected static void setupCreateRulesRequestDeserializer(ObjectDeserializer<CreateRulesRequest.Builder> op) {
        op.add(Builder::description, JsonpDeserializer.stringDeserializer(), "description");
        op.add(Builder::indexPattern, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "index_pattern");
        op.add(Builder::principal, RulePrincipal._DESERIALIZER, "principal");
        op.add(Builder::workloadGroup, JsonpDeserializer.stringDeserializer(), "workload_group");
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code rules.create}".
     */
    public static final Endpoint<CreateRulesRequest, CreateRulesResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "PUT",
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
        true,
        CreateRulesResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.description.hashCode();
        result = 31 * result + this.featureType.hashCode();
        result = 31 * result + Objects.hashCode(this.indexPattern);
        result = 31 * result + Objects.hashCode(this.principal);
        result = 31 * result + this.workloadGroup.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateRulesRequest other = (CreateRulesRequest) o;
        return this.description.equals(other.description)
            && this.featureType.equals(other.featureType)
            && Objects.equals(this.indexPattern, other.indexPattern)
            && Objects.equals(this.principal, other.principal)
            && this.workloadGroup.equals(other.workloadGroup);
    }
}
