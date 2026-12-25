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

// typedef: security.CreateActionGroupParams

/**
 * The action group definition accepted by the create action group APIs.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class CreateActionGroupParams
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<CreateActionGroupParams.Builder, CreateActionGroupParams> {

    @Nonnull
    private final List<String> allowedActions;

    @Nullable
    private final String description;

    @Nullable
    private final Boolean hidden;

    @Nullable
    private final Boolean reserved;

    @Nullable
    private final String type;

    // ---------------------------------------------------------------------------------------------

    private CreateActionGroupParams(Builder builder) {
        this.allowedActions = ApiTypeHelper.unmodifiable(builder.allowedActions);
        this.description = builder.description;
        this.hidden = builder.hidden;
        this.reserved = builder.reserved;
        this.type = builder.type;
    }

    public static CreateActionGroupParams of(Function<CreateActionGroupParams.Builder, ObjectBuilder<CreateActionGroupParams>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * API name: {@code allowed_actions}
     */
    @Nonnull
    public final List<String> allowedActions() {
        return this.allowedActions;
    }

    /**
     * API name: {@code description}
     */
    @Nullable
    public final String description() {
        return this.description;
    }

    /**
     * Whether the action group is hidden. Only accepted from a super admin (admin certificate) or a REST API admin, on version 2.15 and
     * later.
     * <p>
     * API name: {@code hidden}
     * </p>
     */
    @Nullable
    public final Boolean hidden() {
        return this.hidden;
    }

    /**
     * Whether the action group is reserved. Only accepted from a super admin (admin certificate) or a REST API admin; otherwise rejected as
     * an invalid key.
     * <p>
     * API name: {@code reserved}
     * </p>
     */
    @Nullable
    public final Boolean reserved() {
        return this.reserved;
    }

    /**
     * API name: {@code type}
     */
    @Nullable
    public final String type() {
        return this.type;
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
        if (ApiTypeHelper.isDefined(this.allowedActions)) {
            generator.writeKey("allowed_actions");
            generator.writeStartArray();
            for (String item0 : this.allowedActions) {
                generator.write(item0);
            }
            generator.writeEnd();
        }

        if (this.description != null) {
            generator.writeKey("description");
            generator.write(this.description);
        }

        if (this.hidden != null) {
            generator.writeKey("hidden");
            generator.write(this.hidden);
        }

        if (this.reserved != null) {
            generator.writeKey("reserved");
            generator.write(this.reserved);
        }

        if (this.type != null) {
            generator.writeKey("type");
            generator.write(this.type);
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
     * Builder for {@link CreateActionGroupParams}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, CreateActionGroupParams> {
        @Nullable
        private List<String> allowedActions;
        @Nullable
        private String description;
        @Nullable
        private Boolean hidden;
        @Nullable
        private Boolean reserved;
        @Nullable
        private String type;

        public Builder() {}

        private Builder(CreateActionGroupParams o) {
            this.allowedActions = _listCopy(o.allowedActions);
            this.description = o.description;
            this.hidden = o.hidden;
            this.reserved = o.reserved;
            this.type = o.type;
        }

        private Builder(Builder o) {
            this.allowedActions = _listCopy(o.allowedActions);
            this.description = o.description;
            this.hidden = o.hidden;
            this.reserved = o.reserved;
            this.type = o.type;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * API name: {@code allowed_actions}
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
         * API name: {@code allowed_actions}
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
         * API name: {@code description}
         */
        @Nonnull
        public final Builder description(@Nullable String value) {
            this.description = value;
            return this;
        }

        /**
         * Whether the action group is hidden. Only accepted from a super admin (admin certificate) or a REST API admin, on version 2.15 and
         * later.
         * <p>
         * API name: {@code hidden}
         * </p>
         */
        @Nonnull
        public final Builder hidden(@Nullable Boolean value) {
            this.hidden = value;
            return this;
        }

        /**
         * Whether the action group is reserved. Only accepted from a super admin (admin certificate) or a REST API admin; otherwise
         * rejected as an invalid key.
         * <p>
         * API name: {@code reserved}
         * </p>
         */
        @Nonnull
        public final Builder reserved(@Nullable Boolean value) {
            this.reserved = value;
            return this;
        }

        /**
         * API name: {@code type}
         */
        @Nonnull
        public final Builder type(@Nullable String value) {
            this.type = value;
            return this;
        }

        /**
         * Builds a {@link CreateActionGroupParams}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CreateActionGroupParams build() {
            _checkSingleUse();

            return new CreateActionGroupParams(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CreateActionGroupParams}
     */
    public static final JsonpDeserializer<CreateActionGroupParams> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CreateActionGroupParams::setupCreateActionGroupParamsDeserializer
    );

    protected static void setupCreateActionGroupParamsDeserializer(ObjectDeserializer<CreateActionGroupParams.Builder> op) {
        op.add(Builder::allowedActions, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "allowed_actions");
        op.add(Builder::description, JsonpDeserializer.stringDeserializer(), "description");
        op.add(Builder::hidden, JsonpDeserializer.booleanDeserializer(), "hidden");
        op.add(Builder::reserved, JsonpDeserializer.booleanDeserializer(), "reserved");
        op.add(Builder::type, JsonpDeserializer.stringDeserializer(), "type");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.allowedActions);
        result = 31 * result + Objects.hashCode(this.description);
        result = 31 * result + Objects.hashCode(this.hidden);
        result = 31 * result + Objects.hashCode(this.reserved);
        result = 31 * result + Objects.hashCode(this.type);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateActionGroupParams other = (CreateActionGroupParams) o;
        return Objects.equals(this.allowedActions, other.allowedActions)
            && Objects.equals(this.description, other.description)
            && Objects.equals(this.hidden, other.hidden)
            && Objects.equals(this.reserved, other.reserved)
            && Objects.equals(this.type, other.type);
    }
}
