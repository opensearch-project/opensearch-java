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
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: security.ActionGroup

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class ActionGroup extends ActionGroupBase implements ToCopyableBuilder<ActionGroup.Builder, ActionGroup> {

    @Nullable
    private final Boolean static_;

    // ---------------------------------------------------------------------------------------------

    private ActionGroup(Builder builder) {
        super(builder);
        this.static_ = builder.static_;
    }

    public static ActionGroup of(Function<ActionGroup.Builder, ObjectBuilder<ActionGroup>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * API name: {@code static}
     */
    @Nullable
    public final Boolean static_() {
        return this.static_;
    }

    protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {
        super.serializeInternal(generator, mapper);
        if (this.static_ != null) {
            generator.writeKey("static");
            generator.write(this.static_);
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
     * Builder for {@link ActionGroup}.
     */
    public static class Builder extends ActionGroupBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, ActionGroup> {
        @Nullable
        private Boolean static_;

        public Builder() {}

        private Builder(ActionGroup o) {
            super(o);
            this.static_ = o.static_;
        }

        private Builder(Builder o) {
            super(o);
            this.static_ = o.static_;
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
         * API name: {@code static}
         */
        @Nonnull
        public final Builder static_(@Nullable Boolean value) {
            this.static_ = value;
            return this;
        }

        /**
         * Builds a {@link ActionGroup}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ActionGroup build() {
            _checkSingleUse();

            return new ActionGroup(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link ActionGroup}
     */
    public static final JsonpDeserializer<ActionGroup> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        ActionGroup::setupActionGroupDeserializer
    );

    protected static void setupActionGroupDeserializer(ObjectDeserializer<ActionGroup.Builder> op) {
        setupActionGroupBaseDeserializer(op);
        op.add(Builder::static_, JsonpDeserializer.booleanDeserializer(), "static");
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + Objects.hashCode(this.static_);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ActionGroup other = (ActionGroup) o;
        return Objects.equals(this.static_, other.static_);
    }
}
