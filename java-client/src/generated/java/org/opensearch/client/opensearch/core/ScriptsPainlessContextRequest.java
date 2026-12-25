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

package org.opensearch.client.opensearch.core;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.opensearch._types.ErrorResponse;
import org.opensearch.client.opensearch._types.RequestBase;
import org.opensearch.client.transport.Endpoint;
import org.opensearch.client.transport.endpoints.SimpleEndpoint;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: _global.scripts_painless_context.Request

/**
 * Returns Painless allowlist information for all script contexts or for a specified context.
 */
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class ScriptsPainlessContextRequest extends RequestBase
    implements
        ToCopyableBuilder<ScriptsPainlessContextRequest.Builder, ScriptsPainlessContextRequest> {

    @Nullable
    private final String context;

    // ---------------------------------------------------------------------------------------------

    private ScriptsPainlessContextRequest(Builder builder) {
        super(builder);
        this.context = builder.context;
    }

    public static ScriptsPainlessContextRequest of(
        Function<ScriptsPainlessContextRequest.Builder, ObjectBuilder<ScriptsPainlessContextRequest>> fn
    ) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The script context for which to return detailed Painless allowlist information. If omitted, returns the names of all contexts.
     * <p>
     * API name: {@code context}
     * </p>
     */
    @Nullable
    public final String context() {
        return this.context;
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
     * Builder for {@link ScriptsPainlessContextRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder>
        implements
            CopyableBuilder<Builder, ScriptsPainlessContextRequest> {
        @Nullable
        private String context;

        public Builder() {}

        private Builder(ScriptsPainlessContextRequest o) {
            super(o);
            this.context = o.context;
        }

        private Builder(Builder o) {
            super(o);
            this.context = o.context;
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
         * The script context for which to return detailed Painless allowlist information. If omitted, returns the names of all contexts.
         * <p>
         * API name: {@code context}
         * </p>
         */
        @Nonnull
        public final Builder context(@Nullable String value) {
            this.context = value;
            return this;
        }

        /**
         * Builds a {@link ScriptsPainlessContextRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ScriptsPainlessContextRequest build() {
            _checkSingleUse();

            return new ScriptsPainlessContextRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    @Override
    protected void applyQueryParameters(@Nonnull Map<String, String> params) {
        super.applyQueryParameters(params);
        if (this.context != null) {
            params.put("context", this.context);
        }
    }

    /**
     * Endpoint "{@code scripts_painless_context}".
     */
    public static final Endpoint<ScriptsPainlessContextRequest, ScriptsPainlessContextResponse, ErrorResponse> _ENDPOINT =
        new SimpleEndpoint<>(
            // Request method
            request -> "GET",
            // Request path
            request -> "/_scripts/painless/_context",
            // Request parameters
            request -> {
                Map<String, String> params = new HashMap<>();
                request.applyQueryParameters(params);
                return params;
            },
            SimpleEndpoint.emptyMap(),
            false,
            ScriptsPainlessContextResponse._DESERIALIZER
        );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.context);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ScriptsPainlessContextRequest other = (ScriptsPainlessContextRequest) o;
        return Objects.equals(this.context, other.context);
    }
}
