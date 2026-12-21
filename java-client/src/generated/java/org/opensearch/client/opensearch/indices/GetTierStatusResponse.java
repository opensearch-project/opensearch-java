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
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.opensearch.indices.get_tier_status.TieringStatus;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: indices.get_tier_status.Response

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class GetTierStatusResponse
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<GetTierStatusResponse.Builder, GetTierStatusResponse> {

    @Nonnull
    private final TieringStatus tieringStatus;

    // ---------------------------------------------------------------------------------------------

    private GetTierStatusResponse(Builder builder) {
        this.tieringStatus = ApiTypeHelper.requireNonNull(builder.tieringStatus, this, "tieringStatus");
    }

    public static GetTierStatusResponse of(Function<GetTierStatusResponse.Builder, ObjectBuilder<GetTierStatusResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - API name: {@code tiering_status}
     */
    @Nonnull
    public final TieringStatus tieringStatus() {
        return this.tieringStatus;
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
        generator.writeKey("tiering_status");
        this.tieringStatus.serialize(generator, mapper);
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
     * Builder for {@link GetTierStatusResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, GetTierStatusResponse> {
        private TieringStatus tieringStatus;

        public Builder() {}

        private Builder(GetTierStatusResponse o) {
            this.tieringStatus = o.tieringStatus;
        }

        private Builder(Builder o) {
            this.tieringStatus = o.tieringStatus;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - API name: {@code tiering_status}
         */
        @Nonnull
        public final Builder tieringStatus(TieringStatus value) {
            this.tieringStatus = value;
            return this;
        }

        /**
         * Required - API name: {@code tiering_status}
         */
        @Nonnull
        public final Builder tieringStatus(Function<TieringStatus.Builder, ObjectBuilder<TieringStatus>> fn) {
            return tieringStatus(fn.apply(new TieringStatus.Builder()).build());
        }

        /**
         * Builds a {@link GetTierStatusResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public GetTierStatusResponse build() {
            _checkSingleUse();

            return new GetTierStatusResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link GetTierStatusResponse}
     */
    public static final JsonpDeserializer<GetTierStatusResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        GetTierStatusResponse::setupGetTierStatusResponseDeserializer
    );

    protected static void setupGetTierStatusResponseDeserializer(ObjectDeserializer<GetTierStatusResponse.Builder> op) {
        op.add(Builder::tieringStatus, TieringStatus._DESERIALIZER, "tiering_status");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.tieringStatus.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        GetTierStatusResponse other = (GetTierStatusResponse) o;
        return this.tieringStatus.equals(other.tieringStatus);
    }
}
