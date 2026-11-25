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

// typedef: rules.RulePrincipal

/**
 * The principal attribute of a rule, added by the Security plugin. A request matches the rule when it is made by one of the listed users or
 * roles.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class RulePrincipal implements PlainJsonSerializable, ToCopyableBuilder<RulePrincipal.Builder, RulePrincipal> {

    @Nonnull
    private final List<String> role;

    @Nonnull
    private final List<String> username;

    // ---------------------------------------------------------------------------------------------

    private RulePrincipal(Builder builder) {
        this.role = ApiTypeHelper.unmodifiable(builder.role);
        this.username = ApiTypeHelper.unmodifiable(builder.username);
    }

    public static RulePrincipal of(Function<RulePrincipal.Builder, ObjectBuilder<RulePrincipal>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The roles matched by the rule.
     * <p>
     * API name: {@code role}
     * </p>
     */
    @Nonnull
    public final List<String> role() {
        return this.role;
    }

    /**
     * The usernames matched by the rule.
     * <p>
     * API name: {@code username}
     * </p>
     */
    @Nonnull
    public final List<String> username() {
        return this.username;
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
        if (ApiTypeHelper.isDefined(this.role)) {
            generator.writeKey("role");
            generator.writeStartArray();
            for (String item0 : this.role) {
                generator.write(item0);
            }
            generator.writeEnd();
        }

        if (ApiTypeHelper.isDefined(this.username)) {
            generator.writeKey("username");
            generator.writeStartArray();
            for (String item0 : this.username) {
                generator.write(item0);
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
     * Builder for {@link RulePrincipal}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, RulePrincipal> {
        @Nullable
        private List<String> role;
        @Nullable
        private List<String> username;

        public Builder() {}

        private Builder(RulePrincipal o) {
            this.role = _listCopy(o.role);
            this.username = _listCopy(o.username);
        }

        private Builder(Builder o) {
            this.role = _listCopy(o.role);
            this.username = _listCopy(o.username);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The roles matched by the rule.
         * <p>
         * API name: {@code role}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>role</code>.
         * </p>
         */
        @Nonnull
        public final Builder role(List<String> list) {
            this.role = _listAddAll(this.role, list);
            return this;
        }

        /**
         * The roles matched by the rule.
         * <p>
         * API name: {@code role}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>role</code>.
         * </p>
         */
        @Nonnull
        public final Builder role(String value, String... values) {
            this.role = _listAdd(this.role, value, values);
            return this;
        }

        /**
         * The usernames matched by the rule.
         * <p>
         * API name: {@code username}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>username</code>.
         * </p>
         */
        @Nonnull
        public final Builder username(List<String> list) {
            this.username = _listAddAll(this.username, list);
            return this;
        }

        /**
         * The usernames matched by the rule.
         * <p>
         * API name: {@code username}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>username</code>.
         * </p>
         */
        @Nonnull
        public final Builder username(String value, String... values) {
            this.username = _listAdd(this.username, value, values);
            return this;
        }

        /**
         * Builds a {@link RulePrincipal}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public RulePrincipal build() {
            _checkSingleUse();

            return new RulePrincipal(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link RulePrincipal}
     */
    public static final JsonpDeserializer<RulePrincipal> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        RulePrincipal::setupRulePrincipalDeserializer
    );

    protected static void setupRulePrincipalDeserializer(ObjectDeserializer<RulePrincipal.Builder> op) {
        op.add(Builder::role, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "role");
        op.add(Builder::username, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "username");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.role);
        result = 31 * result + Objects.hashCode(this.username);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        RulePrincipal other = (RulePrincipal) o;
        return Objects.equals(this.role, other.role) && Objects.equals(this.username, other.username);
    }
}
