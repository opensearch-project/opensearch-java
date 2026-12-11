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

package org.opensearch.client.opensearch.security;

import jakarta.json.stream.JsonGenerator;
import java.util.List;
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

// typedef: security.ApiKeyIndexPermission

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class ApiKeyIndexPermission
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<ApiKeyIndexPermission.Builder, ApiKeyIndexPermission> {

    @Nonnull
    private final List<String> allowedActions;

    @Nonnull
    private final List<String> indexPattern;

    // ---------------------------------------------------------------------------------------------

    private ApiKeyIndexPermission(Builder builder) {
        this.allowedActions = ApiTypeHelper.unmodifiableRequired(builder.allowedActions, this, "allowedActions");
        this.indexPattern = ApiTypeHelper.unmodifiableRequired(builder.indexPattern, this, "indexPattern");
    }

    public static ApiKeyIndexPermission of(Function<ApiKeyIndexPermission.Builder, ObjectBuilder<ApiKeyIndexPermission>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - API name: {@code allowed_actions}
     */
    @Nonnull
    public final List<String> allowedActions() {
        return this.allowedActions;
    }

    /**
     * Required - API name: {@code index_pattern}
     */
    @Nonnull
    public final List<String> indexPattern() {
        return this.indexPattern;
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
        generator.writeKey("allowed_actions");
        generator.writeStartArray();
        for (String item0 : this.allowedActions) {
            generator.write(item0);
        }
        generator.writeEnd();

        generator.writeKey("index_pattern");
        generator.writeStartArray();
        for (String item0 : this.indexPattern) {
            generator.write(item0);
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
     * Builder for {@link ApiKeyIndexPermission}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, ApiKeyIndexPermission> {
        private List<String> allowedActions;
        private List<String> indexPattern;

        public Builder() {}

        private Builder(ApiKeyIndexPermission o) {
            this.allowedActions = _listCopy(o.allowedActions);
            this.indexPattern = _listCopy(o.indexPattern);
        }

        private Builder(Builder o) {
            this.allowedActions = _listCopy(o.allowedActions);
            this.indexPattern = _listCopy(o.indexPattern);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - API name: {@code allowed_actions}
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>allowedActions</code>.
         * </p>
         */
        @Nonnull
        public final Builder allowedActions(List<String> list) {
            this.allowedActions = _listAddAll(this.allowedActions, list);
            return this;
        }

        /**
         * Required - API name: {@code allowed_actions}
         *
         * <p>
         * Adds one or more values to <code>allowedActions</code>.
         * </p>
         */
        @Nonnull
        public final Builder allowedActions(String value, String... values) {
            this.allowedActions = _listAdd(this.allowedActions, value, values);
            return this;
        }

        /**
         * Required - API name: {@code index_pattern}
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
         * Required - API name: {@code index_pattern}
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
         * Builds a {@link ApiKeyIndexPermission}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ApiKeyIndexPermission build() {
            _checkSingleUse();

            return new ApiKeyIndexPermission(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link ApiKeyIndexPermission}
     */
    public static final JsonpDeserializer<ApiKeyIndexPermission> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        ApiKeyIndexPermission::setupApiKeyIndexPermissionDeserializer
    );

    protected static void setupApiKeyIndexPermissionDeserializer(ObjectDeserializer<ApiKeyIndexPermission.Builder> op) {
        op.add(Builder::allowedActions, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "allowed_actions");
        op.add(Builder::indexPattern, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "index_pattern");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.allowedActions.hashCode();
        result = 31 * result + this.indexPattern.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ApiKeyIndexPermission other = (ApiKeyIndexPermission) o;
        return this.allowedActions.equals(other.allowedActions) && this.indexPattern.equals(other.indexPattern);
    }
}
