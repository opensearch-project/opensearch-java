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

// typedef: rules.create.Response

/**
 * An automatic tagging rule for a workload group.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class CreateRulesResponse implements PlainJsonSerializable, ToCopyableBuilder<CreateRulesResponse.Builder, CreateRulesResponse> {

    @Nonnull
    private final String description;

    @Nonnull
    private final String id;

    @Nonnull
    private final List<String> indexPattern;

    @Nullable
    private final RulePrincipal principal;

    @Nonnull
    private final String updatedAt;

    @Nonnull
    private final String workloadGroup;

    // ---------------------------------------------------------------------------------------------

    private CreateRulesResponse(Builder builder) {
        this.description = ApiTypeHelper.requireNonNull(builder.description, this, "description");
        this.id = ApiTypeHelper.requireNonNull(builder.id, this, "id");
        this.indexPattern = ApiTypeHelper.unmodifiable(builder.indexPattern);
        this.principal = builder.principal;
        this.updatedAt = ApiTypeHelper.requireNonNull(builder.updatedAt, this, "updatedAt");
        this.workloadGroup = ApiTypeHelper.requireNonNull(builder.workloadGroup, this, "workloadGroup");
    }

    public static CreateRulesResponse of(Function<CreateRulesResponse.Builder, ObjectBuilder<CreateRulesResponse>> fn) {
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
     * Required - The computed rule ID.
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
     * Required - The time at which the rule was last updated.
     * <p>
     * API name: {@code updated_at}
     * </p>
     */
    @Nonnull
    public final String updatedAt() {
        return this.updatedAt;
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

        generator.writeKey("id");
        generator.write(this.id);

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

        generator.writeKey("updated_at");
        generator.write(this.updatedAt);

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
     * Builder for {@link CreateRulesResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, CreateRulesResponse> {
        private String description;
        private String id;
        @Nullable
        private List<String> indexPattern;
        @Nullable
        private RulePrincipal principal;
        private String updatedAt;
        private String workloadGroup;

        public Builder() {}

        private Builder(CreateRulesResponse o) {
            this.description = o.description;
            this.id = o.id;
            this.indexPattern = _listCopy(o.indexPattern);
            this.principal = o.principal;
            this.updatedAt = o.updatedAt;
            this.workloadGroup = o.workloadGroup;
        }

        private Builder(Builder o) {
            this.description = o.description;
            this.id = o.id;
            this.indexPattern = _listCopy(o.indexPattern);
            this.principal = o.principal;
            this.updatedAt = o.updatedAt;
            this.workloadGroup = o.workloadGroup;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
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
         * Required - The computed rule ID.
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
         * Required - The time at which the rule was last updated.
         * <p>
         * API name: {@code updated_at}
         * </p>
         */
        @Nonnull
        public final Builder updatedAt(String value) {
            this.updatedAt = value;
            return this;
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
         * Builds a {@link CreateRulesResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CreateRulesResponse build() {
            _checkSingleUse();

            return new CreateRulesResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CreateRulesResponse}
     */
    public static final JsonpDeserializer<CreateRulesResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CreateRulesResponse::setupCreateRulesResponseDeserializer
    );

    protected static void setupCreateRulesResponseDeserializer(ObjectDeserializer<CreateRulesResponse.Builder> op) {
        op.add(Builder::description, JsonpDeserializer.stringDeserializer(), "description");
        op.add(Builder::id, JsonpDeserializer.stringDeserializer(), "id");
        op.add(Builder::indexPattern, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "index_pattern");
        op.add(Builder::principal, RulePrincipal._DESERIALIZER, "principal");
        op.add(Builder::updatedAt, JsonpDeserializer.stringDeserializer(), "updated_at");
        op.add(Builder::workloadGroup, JsonpDeserializer.stringDeserializer(), "workload_group");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.description.hashCode();
        result = 31 * result + this.id.hashCode();
        result = 31 * result + Objects.hashCode(this.indexPattern);
        result = 31 * result + Objects.hashCode(this.principal);
        result = 31 * result + this.updatedAt.hashCode();
        result = 31 * result + this.workloadGroup.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateRulesResponse other = (CreateRulesResponse) o;
        return this.description.equals(other.description)
            && this.id.equals(other.id)
            && Objects.equals(this.indexPattern, other.indexPattern)
            && Objects.equals(this.principal, other.principal)
            && this.updatedAt.equals(other.updatedAt)
            && this.workloadGroup.equals(other.workloadGroup);
    }
}
