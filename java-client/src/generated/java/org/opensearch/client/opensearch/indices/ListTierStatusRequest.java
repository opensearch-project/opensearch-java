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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.opensearch._types.ErrorResponse;
import org.opensearch.client.opensearch._types.RequestBase;
import org.opensearch.client.opensearch.cat.ResponseFormat;
import org.opensearch.client.opensearch.indices.list_tier_status.TieringTargetTierFilter;
import org.opensearch.client.transport.Endpoint;
import org.opensearch.client.transport.endpoints.SimpleEndpoint;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: indices.list_tier_status.Request

/**
 * Lists the in-progress tiering operations in the cluster. This is an experimental API. It requires the
 * <code>opensearch.experimental.feature.writable_warm_index.enabled</code> feature flag.
 */
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class ListTierStatusRequest extends RequestBase
    implements
        ToCopyableBuilder<ListTierStatusRequest.Builder, ListTierStatusRequest> {

    @Nullable
    private final ResponseFormat format;

    @Nonnull
    private final List<String> h;

    @Nullable
    private final Boolean help;

    @Nonnull
    private final List<String> s;

    @Nullable
    private final TieringTargetTierFilter target;

    @Nullable
    private final Boolean v;

    // ---------------------------------------------------------------------------------------------

    private ListTierStatusRequest(Builder builder) {
        super(builder);
        this.format = builder.format;
        this.h = ApiTypeHelper.unmodifiable(builder.h);
        this.help = builder.help;
        this.s = ApiTypeHelper.unmodifiable(builder.s);
        this.target = builder.target;
        this.v = builder.v;
    }

    public static ListTierStatusRequest of(Function<ListTierStatusRequest.Builder, ObjectBuilder<ListTierStatusRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * A short version of the <code>Accept</code> header, such as <code>json</code> or <code>yaml</code>.
     * <p>
     * API name: {@code format}
     * </p>
     */
    @Nullable
    public final ResponseFormat format() {
        return this.format;
    }

    /**
     * A comma-separated list of column names to display.
     * <p>
     * API name: {@code h}
     * </p>
     */
    @Nonnull
    public final List<String> h() {
        return this.h;
    }

    /**
     * Returns help information.
     * <p>
     * API name: {@code help}
     * </p>
     */
    @Nullable
    public final Boolean help() {
        return this.help;
    }

    /**
     * A comma-separated list of column names or column aliases to sort by.
     * <p>
     * API name: {@code s}
     * </p>
     */
    @Nonnull
    public final List<String> s() {
        return this.s;
    }

    /**
     * Lists only the tiering operations that move indexes to this tier. When omitted, lists tiering operations to all tiers.
     * <p>
     * API name: {@code target}
     * </p>
     */
    @Nullable
    public final TieringTargetTierFilter target() {
        return this.target;
    }

    /**
     * Enables verbose mode, which displays column headers.
     * <p>
     * API name: {@code v}
     * </p>
     */
    @Nullable
    public final Boolean v() {
        return this.v;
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
     * Builder for {@link ListTierStatusRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, ListTierStatusRequest> {
        @Nullable
        private ResponseFormat format;
        @Nullable
        private List<String> h;
        @Nullable
        private Boolean help;
        @Nullable
        private List<String> s;
        @Nullable
        private TieringTargetTierFilter target;
        @Nullable
        private Boolean v;

        public Builder() {}

        private Builder(ListTierStatusRequest o) {
            super(o);
            this.format = o.format;
            this.h = _listCopy(o.h);
            this.help = o.help;
            this.s = _listCopy(o.s);
            this.target = o.target;
            this.v = o.v;
        }

        private Builder(Builder o) {
            super(o);
            this.format = o.format;
            this.h = _listCopy(o.h);
            this.help = o.help;
            this.s = _listCopy(o.s);
            this.target = o.target;
            this.v = o.v;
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
         * A short version of the <code>Accept</code> header, such as <code>json</code> or <code>yaml</code>.
         * <p>
         * API name: {@code format}
         * </p>
         */
        @Nonnull
        public final Builder format(@Nullable ResponseFormat value) {
            this.format = value;
            return this;
        }

        /**
         * A comma-separated list of column names to display.
         * <p>
         * API name: {@code h}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>h</code>.
         * </p>
         */
        @Nonnull
        public final Builder h(List<String> list) {
            this.h = _listAddAll(this.h, list);
            return this;
        }

        /**
         * A comma-separated list of column names to display.
         * <p>
         * API name: {@code h}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>h</code>.
         * </p>
         */
        @Nonnull
        public final Builder h(String value, String... values) {
            this.h = _listAdd(this.h, value, values);
            return this;
        }

        /**
         * Returns help information.
         * <p>
         * API name: {@code help}
         * </p>
         */
        @Nonnull
        public final Builder help(@Nullable Boolean value) {
            this.help = value;
            return this;
        }

        /**
         * A comma-separated list of column names or column aliases to sort by.
         * <p>
         * API name: {@code s}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>s</code>.
         * </p>
         */
        @Nonnull
        public final Builder s(List<String> list) {
            this.s = _listAddAll(this.s, list);
            return this;
        }

        /**
         * A comma-separated list of column names or column aliases to sort by.
         * <p>
         * API name: {@code s}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>s</code>.
         * </p>
         */
        @Nonnull
        public final Builder s(String value, String... values) {
            this.s = _listAdd(this.s, value, values);
            return this;
        }

        /**
         * Lists only the tiering operations that move indexes to this tier. When omitted, lists tiering operations to all tiers.
         * <p>
         * API name: {@code target}
         * </p>
         */
        @Nonnull
        public final Builder target(@Nullable TieringTargetTierFilter value) {
            this.target = value;
            return this;
        }

        /**
         * Enables verbose mode, which displays column headers.
         * <p>
         * API name: {@code v}
         * </p>
         */
        @Nonnull
        public final Builder v(@Nullable Boolean value) {
            this.v = value;
            return this;
        }

        /**
         * Builds a {@link ListTierStatusRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ListTierStatusRequest build() {
            _checkSingleUse();

            return new ListTierStatusRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    @Override
    protected void applyQueryParameters(@Nonnull Map<String, String> params) {
        super.applyQueryParameters(params);
        if (this.format != null) {
            params.put("format", this.format.jsonValue());
        }
        if (ApiTypeHelper.isDefined(this.h)) {
            params.put("h", String.join(",", this.h));
        }
        if (this.help != null) {
            params.put("help", String.valueOf(this.help));
        }
        if (ApiTypeHelper.isDefined(this.s)) {
            params.put("s", String.join(",", this.s));
        }
        if (this.target != null) {
            params.put("target", this.target.jsonValue());
        }
        if (this.v != null) {
            params.put("v", String.valueOf(this.v));
        }
    }

    /**
     * Endpoint "{@code indices.list_tier_status}".
     */
    public static final Endpoint<ListTierStatusRequest, ListTierStatusResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "GET",
        // Request path
        request -> "/_tier/all",
        // Request parameters
        request -> {
            Map<String, String> params = new HashMap<>();
            request.applyQueryParameters(params);
            return params;
        },
        SimpleEndpoint.emptyMap(),
        false,
        ListTierStatusResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.format);
        result = 31 * result + Objects.hashCode(this.h);
        result = 31 * result + Objects.hashCode(this.help);
        result = 31 * result + Objects.hashCode(this.s);
        result = 31 * result + Objects.hashCode(this.target);
        result = 31 * result + Objects.hashCode(this.v);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ListTierStatusRequest other = (ListTierStatusRequest) o;
        return Objects.equals(this.format, other.format)
            && Objects.equals(this.h, other.h)
            && Objects.equals(this.help, other.help)
            && Objects.equals(this.s, other.s)
            && Objects.equals(this.target, other.target)
            && Objects.equals(this.v, other.v);
    }
}
