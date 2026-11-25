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

package org.opensearch.client.opensearch.indices;

import jakarta.json.stream.JsonGenerator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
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

// typedef: indices.scale.Request

/**
 * Scales an index to or from search-only mode.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class ScaleRequest extends RequestBase
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<ScaleRequest.Builder, ScaleRequest> {

    @Nonnull
    private final String index;

    private final boolean searchOnly;

    // ---------------------------------------------------------------------------------------------

    private ScaleRequest(Builder builder) {
        super(builder);
        this.index = ApiTypeHelper.requireNonNull(builder.index, this, "index");
        this.searchOnly = ApiTypeHelper.requireNonNull(builder.searchOnly, this, "searchOnly");
    }

    public static ScaleRequest of(Function<ScaleRequest.Builder, ObjectBuilder<ScaleRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The name of the index to scale.
     * <p>
     * API name: {@code index}
     * </p>
     */
    @Nonnull
    public final String index() {
        return this.index;
    }

    /**
     * Required - Whether to scale the index to search-only mode. Set to <code>false</code> to return the index to normal read-write
     * operation.
     * <p>
     * API name: {@code search_only}
     * </p>
     */
    public final boolean searchOnly() {
        return this.searchOnly;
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
        generator.writeKey("search_only");
        generator.write(this.searchOnly);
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
     * Builder for {@link ScaleRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, ScaleRequest> {
        private String index;
        private Boolean searchOnly;

        public Builder() {}

        private Builder(ScaleRequest o) {
            super(o);
            this.index = o.index;
            this.searchOnly = o.searchOnly;
        }

        private Builder(Builder o) {
            super(o);
            this.index = o.index;
            this.searchOnly = o.searchOnly;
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
         * Required - The name of the index to scale.
         * <p>
         * API name: {@code index}
         * </p>
         */
        @Nonnull
        public final Builder index(String value) {
            this.index = value;
            return this;
        }

        /**
         * Required - Whether to scale the index to search-only mode. Set to <code>false</code> to return the index to normal read-write
         * operation.
         * <p>
         * API name: {@code search_only}
         * </p>
         */
        @Nonnull
        public final Builder searchOnly(boolean value) {
            this.searchOnly = value;
            return this;
        }

        /**
         * Builds a {@link ScaleRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ScaleRequest build() {
            _checkSingleUse();

            return new ScaleRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link ScaleRequest}
     */
    public static final JsonpDeserializer<ScaleRequest> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        ScaleRequest::setupScaleRequestDeserializer
    );

    protected static void setupScaleRequestDeserializer(ObjectDeserializer<ScaleRequest.Builder> op) {
        op.add(Builder::searchOnly, JsonpDeserializer.booleanDeserializer(), "search_only");
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code indices.scale}".
     */
    public static final Endpoint<ScaleRequest, ScaleResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "POST",
        // Request path
        request -> {
            StringBuilder buf = new StringBuilder();
            buf.append("/");
            SimpleEndpoint.pathEncode(request.index, buf);
            buf.append("/_scale");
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
        ScaleResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.index.hashCode();
        result = 31 * result + Boolean.hashCode(this.searchOnly);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ScaleRequest other = (ScaleRequest) o;
        return this.index.equals(other.index) && this.searchOnly == other.searchOnly;
    }
}
