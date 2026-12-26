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
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: security.create_api_key.Response

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class CreateApiKeyResponse implements PlainJsonSerializable, ToCopyableBuilder<CreateApiKeyResponse.Builder, CreateApiKeyResponse> {

    @Nullable
    private final String id;

    @Nullable
    private final String token;

    // ---------------------------------------------------------------------------------------------

    private CreateApiKeyResponse(Builder builder) {
        this.id = builder.id;
        this.token = builder.token;
    }

    public static CreateApiKeyResponse of(Function<CreateApiKeyResponse.Builder, ObjectBuilder<CreateApiKeyResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The unique identifier for the key (used for revocation).
     * <p>
     * API name: {@code id}
     * </p>
     */
    @Nullable
    public final String id() {
        return this.id;
    }

    /**
     * The plaintext API key. Only returned once at creation time.
     * <p>
     * API name: {@code token}
     * </p>
     */
    @Nullable
    public final String token() {
        return this.token;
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
        if (this.id != null) {
            generator.writeKey("id");
            generator.write(this.id);
        }

        if (this.token != null) {
            generator.writeKey("token");
            generator.write(this.token);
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
     * Builder for {@link CreateApiKeyResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, CreateApiKeyResponse> {
        @Nullable
        private String id;
        @Nullable
        private String token;

        public Builder() {}

        private Builder(CreateApiKeyResponse o) {
            this.id = o.id;
            this.token = o.token;
        }

        private Builder(Builder o) {
            this.id = o.id;
            this.token = o.token;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The unique identifier for the key (used for revocation).
         * <p>
         * API name: {@code id}
         * </p>
         */
        @Nonnull
        public final Builder id(@Nullable String value) {
            this.id = value;
            return this;
        }

        /**
         * The plaintext API key. Only returned once at creation time.
         * <p>
         * API name: {@code token}
         * </p>
         */
        @Nonnull
        public final Builder token(@Nullable String value) {
            this.token = value;
            return this;
        }

        /**
         * Builds a {@link CreateApiKeyResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CreateApiKeyResponse build() {
            _checkSingleUse();

            return new CreateApiKeyResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CreateApiKeyResponse}
     */
    public static final JsonpDeserializer<CreateApiKeyResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CreateApiKeyResponse::setupCreateApiKeyResponseDeserializer
    );

    protected static void setupCreateApiKeyResponseDeserializer(ObjectDeserializer<CreateApiKeyResponse.Builder> op) {
        op.add(Builder::id, JsonpDeserializer.stringDeserializer(), "id");
        op.add(Builder::token, JsonpDeserializer.stringDeserializer(), "token");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.id);
        result = 31 * result + Objects.hashCode(this.token);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateApiKeyResponse other = (CreateApiKeyResponse) o;
        return Objects.equals(this.id, other.id) && Objects.equals(this.token, other.token);
    }
}
