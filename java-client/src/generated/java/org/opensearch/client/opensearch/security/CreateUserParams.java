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
import java.util.Map;
import java.util.Objects;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.ObjectBuilderBase;

// typedef: security.CreateUserParams

@Generated("org.opensearch.client.codegen.CodeGenerator")
public abstract class CreateUserParams implements PlainJsonSerializable {

    @Nonnull
    private final Map<String, String> attributes;

    @Nonnull
    private final List<String> backendRoles;

    @Nullable
    private final String description;

    @Nullable
    private final String hash;

    @Nullable
    private final Boolean hidden;

    @Nonnull
    private final List<String> opendistroSecurityRoles;

    @Nullable
    private final String password;

    @Nullable
    private final Boolean reserved;

    // ---------------------------------------------------------------------------------------------

    protected CreateUserParams(AbstractBuilder<?> builder) {
        this.attributes = ApiTypeHelper.unmodifiable(builder.attributes);
        this.backendRoles = ApiTypeHelper.unmodifiable(builder.backendRoles);
        this.description = builder.description;
        this.hash = builder.hash;
        this.hidden = builder.hidden;
        this.opendistroSecurityRoles = ApiTypeHelper.unmodifiable(builder.opendistroSecurityRoles);
        this.password = builder.password;
        this.reserved = builder.reserved;
    }

    /**
     * API name: {@code attributes}
     */
    @Nonnull
    public final Map<String, String> attributes() {
        return this.attributes;
    }

    /**
     * API name: {@code backend_roles}
     */
    @Nonnull
    public final List<String> backendRoles() {
        return this.backendRoles;
    }

    /**
     * API name: {@code description}
     */
    @Nullable
    public final String description() {
        return this.description;
    }

    /**
     * API name: {@code hash}
     */
    @Nullable
    public final String hash() {
        return this.hash;
    }

    /**
     * Whether the user is hidden. Only accepted from a super admin (admin certificate) or a REST API admin, on version 2.16 and later.
     * <p>
     * API name: {@code hidden}
     * </p>
     */
    @Nullable
    public final Boolean hidden() {
        return this.hidden;
    }

    /**
     * API name: {@code opendistro_security_roles}
     */
    @Nonnull
    public final List<String> opendistroSecurityRoles() {
        return this.opendistroSecurityRoles;
    }

    /**
     * API name: {@code password}
     */
    @Nullable
    public final String password() {
        return this.password;
    }

    /**
     * Whether the user is reserved. Only accepted from a super admin (admin certificate) or a REST API admin; otherwise rejected as an
     * invalid key.
     * <p>
     * API name: {@code reserved}
     * </p>
     */
    @Nullable
    public final Boolean reserved() {
        return this.reserved;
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

        if (ApiTypeHelper.isDefined(this.backendRoles)) {
            generator.writeKey("backend_roles");
            generator.writeStartArray();
            for (String item0 : this.backendRoles) {
                generator.write(item0);
            }
            generator.writeEnd();
        }

        if (this.description != null) {
            generator.writeKey("description");
            generator.write(this.description);
        }

        if (this.hash != null) {
            generator.writeKey("hash");
            generator.write(this.hash);
        }

        if (this.hidden != null) {
            generator.writeKey("hidden");
            generator.write(this.hidden);
        }

        if (ApiTypeHelper.isDefined(this.opendistroSecurityRoles)) {
            generator.writeKey("opendistro_security_roles");
            generator.writeStartArray();
            for (String item0 : this.opendistroSecurityRoles) {
                generator.write(item0);
            }
            generator.writeEnd();
        }

        if (this.password != null) {
            generator.writeKey("password");
            generator.write(this.password);
        }

        if (this.reserved != null) {
            generator.writeKey("reserved");
            generator.write(this.reserved);
        }
    }

    // ---------------------------------------------------------------------------------------------

    public abstract static class AbstractBuilder<BuilderT extends AbstractBuilder<BuilderT>> extends ObjectBuilderBase {
        @Nullable
        private Map<String, String> attributes;
        @Nullable
        private List<String> backendRoles;
        @Nullable
        private String description;
        @Nullable
        private String hash;
        @Nullable
        private Boolean hidden;
        @Nullable
        private List<String> opendistroSecurityRoles;
        @Nullable
        private String password;
        @Nullable
        private Boolean reserved;

        protected AbstractBuilder() {}

        protected AbstractBuilder(CreateUserParams o) {
            this.attributes = _mapCopy(o.attributes);
            this.backendRoles = _listCopy(o.backendRoles);
            this.description = o.description;
            this.hash = o.hash;
            this.hidden = o.hidden;
            this.opendistroSecurityRoles = _listCopy(o.opendistroSecurityRoles);
            this.password = o.password;
            this.reserved = o.reserved;
        }

        protected AbstractBuilder(AbstractBuilder<BuilderT> o) {
            this.attributes = _mapCopy(o.attributes);
            this.backendRoles = _listCopy(o.backendRoles);
            this.description = o.description;
            this.hash = o.hash;
            this.hidden = o.hidden;
            this.opendistroSecurityRoles = _listCopy(o.opendistroSecurityRoles);
            this.password = o.password;
            this.reserved = o.reserved;
        }

        @Nonnull
        protected abstract BuilderT self();

        /**
         * API name: {@code attributes}
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>attributes</code>.
         * </p>
         */
        @Nonnull
        public final BuilderT attributes(Map<String, String> map) {
            this.attributes = _mapPutAll(this.attributes, map);
            return self();
        }

        /**
         * API name: {@code attributes}
         *
         * <p>
         * Adds an entry to <code>attributes</code>.
         * </p>
         */
        @Nonnull
        public final BuilderT attributes(String key, String value) {
            this.attributes = _mapPut(this.attributes, key, value);
            return self();
        }

        /**
         * API name: {@code backend_roles}
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>backendRoles</code>.
         * </p>
         */
        @Nonnull
        public final BuilderT backendRoles(List<String> list) {
            this.backendRoles = _listAddAll(this.backendRoles, list);
            return self();
        }

        /**
         * API name: {@code backend_roles}
         *
         * <p>
         * Adds one or more values to <code>backendRoles</code>.
         * </p>
         */
        @Nonnull
        public final BuilderT backendRoles(String value, String... values) {
            this.backendRoles = _listAdd(this.backendRoles, value, values);
            return self();
        }

        /**
         * API name: {@code description}
         */
        @Nonnull
        public final BuilderT description(@Nullable String value) {
            this.description = value;
            return self();
        }

        /**
         * API name: {@code hash}
         */
        @Nonnull
        public final BuilderT hash(@Nullable String value) {
            this.hash = value;
            return self();
        }

        /**
         * Whether the user is hidden. Only accepted from a super admin (admin certificate) or a REST API admin, on version 2.16 and later.
         * <p>
         * API name: {@code hidden}
         * </p>
         */
        @Nonnull
        public final BuilderT hidden(@Nullable Boolean value) {
            this.hidden = value;
            return self();
        }

        /**
         * API name: {@code opendistro_security_roles}
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>opendistroSecurityRoles</code>.
         * </p>
         */
        @Nonnull
        public final BuilderT opendistroSecurityRoles(List<String> list) {
            this.opendistroSecurityRoles = _listAddAll(this.opendistroSecurityRoles, list);
            return self();
        }

        /**
         * API name: {@code opendistro_security_roles}
         *
         * <p>
         * Adds one or more values to <code>opendistroSecurityRoles</code>.
         * </p>
         */
        @Nonnull
        public final BuilderT opendistroSecurityRoles(String value, String... values) {
            this.opendistroSecurityRoles = _listAdd(this.opendistroSecurityRoles, value, values);
            return self();
        }

        /**
         * API name: {@code password}
         */
        @Nonnull
        public final BuilderT password(@Nullable String value) {
            this.password = value;
            return self();
        }

        /**
         * Whether the user is reserved. Only accepted from a super admin (admin certificate) or a REST API admin; otherwise rejected as an
         * invalid key.
         * <p>
         * API name: {@code reserved}
         * </p>
         */
        @Nonnull
        public final BuilderT reserved(@Nullable Boolean value) {
            this.reserved = value;
            return self();
        }
    }

    // ---------------------------------------------------------------------------------------------

    protected static <BuilderT extends AbstractBuilder<BuilderT>> void setupCreateUserParamsDeserializer(ObjectDeserializer<BuilderT> op) {
        op.add(AbstractBuilder::attributes, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.stringDeserializer()), "attributes");
        op.add(AbstractBuilder::backendRoles, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "backend_roles");
        op.add(AbstractBuilder::description, JsonpDeserializer.stringDeserializer(), "description");
        op.add(AbstractBuilder::hash, JsonpDeserializer.stringDeserializer(), "hash");
        op.add(AbstractBuilder::hidden, JsonpDeserializer.booleanDeserializer(), "hidden");
        op.add(
            AbstractBuilder::opendistroSecurityRoles,
            JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()),
            "opendistro_security_roles"
        );
        op.add(AbstractBuilder::password, JsonpDeserializer.stringDeserializer(), "password");
        op.add(AbstractBuilder::reserved, JsonpDeserializer.booleanDeserializer(), "reserved");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.attributes);
        result = 31 * result + Objects.hashCode(this.backendRoles);
        result = 31 * result + Objects.hashCode(this.description);
        result = 31 * result + Objects.hashCode(this.hash);
        result = 31 * result + Objects.hashCode(this.hidden);
        result = 31 * result + Objects.hashCode(this.opendistroSecurityRoles);
        result = 31 * result + Objects.hashCode(this.password);
        result = 31 * result + Objects.hashCode(this.reserved);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateUserParams other = (CreateUserParams) o;
        return Objects.equals(this.attributes, other.attributes)
            && Objects.equals(this.backendRoles, other.backendRoles)
            && Objects.equals(this.description, other.description)
            && Objects.equals(this.hash, other.hash)
            && Objects.equals(this.hidden, other.hidden)
            && Objects.equals(this.opendistroSecurityRoles, other.opendistroSecurityRoles)
            && Objects.equals(this.password, other.password)
            && Objects.equals(this.reserved, other.reserved);
    }
}
