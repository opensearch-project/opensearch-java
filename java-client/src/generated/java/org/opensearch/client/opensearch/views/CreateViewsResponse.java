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

// typedef: views.create.Response

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class CreateViewsResponse implements PlainJsonSerializable, ToCopyableBuilder<CreateViewsResponse.Builder, CreateViewsResponse> {

    @Nonnull
    private final View view;

    // ---------------------------------------------------------------------------------------------

    private CreateViewsResponse(Builder builder) {
        this.view = ApiTypeHelper.requireNonNull(builder.view, this, "view");
    }

    public static CreateViewsResponse of(Function<CreateViewsResponse.Builder, ObjectBuilder<CreateViewsResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - API name: {@code view}
     */
    @Nonnull
    public final View view() {
        return this.view;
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
        generator.writeKey("view");
        this.view.serialize(generator, mapper);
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
     * Builder for {@link CreateViewsResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, CreateViewsResponse> {
        private View view;

        public Builder() {}

        private Builder(CreateViewsResponse o) {
            this.view = o.view;
        }

        private Builder(Builder o) {
            this.view = o.view;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - API name: {@code view}
         */
        @Nonnull
        public final Builder view(View value) {
            this.view = value;
            return this;
        }

        /**
         * Required - API name: {@code view}
         */
        @Nonnull
        public final Builder view(Function<View.Builder, ObjectBuilder<View>> fn) {
            return view(fn.apply(new View.Builder()).build());
        }

        /**
         * Builds a {@link CreateViewsResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CreateViewsResponse build() {
            _checkSingleUse();

            return new CreateViewsResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CreateViewsResponse}
     */
    public static final JsonpDeserializer<CreateViewsResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CreateViewsResponse::setupCreateViewsResponseDeserializer
    );

    protected static void setupCreateViewsResponseDeserializer(ObjectDeserializer<CreateViewsResponse.Builder> op) {
        op.add(Builder::view, View._DESERIALIZER, "view");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.view.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateViewsResponse other = (CreateViewsResponse) o;
        return this.view.equals(other.view);
    }
}
