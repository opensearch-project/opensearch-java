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

package org.opensearch.client.opensearch.views;

import jakarta.json.stream.JsonGenerator;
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

// typedef: views.ViewTarget

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class ViewTarget implements PlainJsonSerializable, ToCopyableBuilder<ViewTarget.Builder, ViewTarget> {

    @Nonnull
    private final String indexPattern;

    // ---------------------------------------------------------------------------------------------

    private ViewTarget(Builder builder) {
        this.indexPattern = ApiTypeHelper.requireNonNull(builder.indexPattern, this, "indexPattern");
    }

    public static ViewTarget of(Function<ViewTarget.Builder, ObjectBuilder<ViewTarget>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - An index pattern included in the view.
     * <p>
     * API name: {@code indexPattern}
     * </p>
     */
    @Nonnull
    public final String indexPattern() {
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
        generator.writeKey("indexPattern");
        generator.write(this.indexPattern);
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
     * Builder for {@link ViewTarget}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, ViewTarget> {
        private String indexPattern;

        public Builder() {}

        private Builder(ViewTarget o) {
            this.indexPattern = o.indexPattern;
        }

        private Builder(Builder o) {
            this.indexPattern = o.indexPattern;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - An index pattern included in the view.
         * <p>
         * API name: {@code indexPattern}
         * </p>
         */
        @Nonnull
        public final Builder indexPattern(String value) {
            this.indexPattern = value;
            return this;
        }

        /**
         * Builds a {@link ViewTarget}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ViewTarget build() {
            _checkSingleUse();

            return new ViewTarget(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link ViewTarget}
     */
    public static final JsonpDeserializer<ViewTarget> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        ViewTarget::setupViewTargetDeserializer
    );

    protected static void setupViewTargetDeserializer(ObjectDeserializer<ViewTarget.Builder> op) {
        op.add(Builder::indexPattern, JsonpDeserializer.stringDeserializer(), "indexPattern");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.indexPattern.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ViewTarget other = (ViewTarget) o;
        return this.indexPattern.equals(other.indexPattern);
    }
}
