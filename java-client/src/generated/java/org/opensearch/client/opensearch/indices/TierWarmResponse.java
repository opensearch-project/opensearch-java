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
import org.opensearch.client.opensearch.indices.tier_warm.TieringFailedIndex;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: indices.tier_warm.Response

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class TierWarmResponse implements PlainJsonSerializable, ToCopyableBuilder<TierWarmResponse.Builder, TierWarmResponse> {

    private final boolean acknowledged;

    @Nonnull
    private final List<TieringFailedIndex> failedIndices;

    // ---------------------------------------------------------------------------------------------

    private TierWarmResponse(Builder builder) {
        this.acknowledged = ApiTypeHelper.requireNonNull(builder.acknowledged, this, "acknowledged");
        this.failedIndices = ApiTypeHelper.unmodifiable(builder.failedIndices);
    }

    public static TierWarmResponse of(Function<TierWarmResponse.Builder, ObjectBuilder<TierWarmResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - In versions 2.16 to 3.0, <code>true</code> if no index matched the request and <code>false</code> if every matching index
     * was rejected (a request that accepts an index doesn't respond). In version 3.7 and later, always <code>true</code>; a failure returns
     * an error instead.
     * <p>
     * API name: {@code acknowledged}
     * </p>
     */
    public final boolean acknowledged() {
        return this.acknowledged;
    }

    /**
     * The indexes that could not be tiered. Returned only in versions 2.16 to 3.0, where it is always present.
     * <p>
     * API name: {@code failed_indices}
     * </p>
     */
    @Nonnull
    public final List<TieringFailedIndex> failedIndices() {
        return this.failedIndices;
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
        generator.writeKey("acknowledged");
        generator.write(this.acknowledged);

        if (ApiTypeHelper.isDefined(this.failedIndices)) {
            generator.writeKey("failed_indices");
            generator.writeStartArray();
            for (TieringFailedIndex item0 : this.failedIndices) {
                item0.serialize(generator, mapper);
            }
            generator.writeEnd();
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
     * Builder for {@link TierWarmResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, TierWarmResponse> {
        private Boolean acknowledged;
        @Nullable
        private List<TieringFailedIndex> failedIndices;

        public Builder() {}

        private Builder(TierWarmResponse o) {
            this.acknowledged = o.acknowledged;
            this.failedIndices = _listCopy(o.failedIndices);
        }

        private Builder(Builder o) {
            this.acknowledged = o.acknowledged;
            this.failedIndices = _listCopy(o.failedIndices);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - In versions 2.16 to 3.0, <code>true</code> if no index matched the request and <code>false</code> if every matching
         * index was rejected (a request that accepts an index doesn't respond). In version 3.7 and later, always <code>true</code>; a
         * failure returns an error instead.
         * <p>
         * API name: {@code acknowledged}
         * </p>
         */
        @Nonnull
        public final Builder acknowledged(boolean value) {
            this.acknowledged = value;
            return this;
        }

        /**
         * The indexes that could not be tiered. Returned only in versions 2.16 to 3.0, where it is always present.
         * <p>
         * API name: {@code failed_indices}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>failedIndices</code>.
         * </p>
         */
        @Nonnull
        public final Builder failedIndices(List<TieringFailedIndex> list) {
            this.failedIndices = _listAddAll(this.failedIndices, list);
            return this;
        }

        /**
         * The indexes that could not be tiered. Returned only in versions 2.16 to 3.0, where it is always present.
         * <p>
         * API name: {@code failed_indices}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>failedIndices</code>.
         * </p>
         */
        @Nonnull
        public final Builder failedIndices(TieringFailedIndex value, TieringFailedIndex... values) {
            this.failedIndices = _listAdd(this.failedIndices, value, values);
            return this;
        }

        /**
         * The indexes that could not be tiered. Returned only in versions 2.16 to 3.0, where it is always present.
         * <p>
         * API name: {@code failed_indices}
         * </p>
         *
         * <p>
         * Adds a value to <code>failedIndices</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder failedIndices(Function<TieringFailedIndex.Builder, ObjectBuilder<TieringFailedIndex>> fn) {
            return failedIndices(fn.apply(new TieringFailedIndex.Builder()).build());
        }

        /**
         * Builds a {@link TierWarmResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public TierWarmResponse build() {
            _checkSingleUse();

            return new TierWarmResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link TierWarmResponse}
     */
    public static final JsonpDeserializer<TierWarmResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        TierWarmResponse::setupTierWarmResponseDeserializer
    );

    protected static void setupTierWarmResponseDeserializer(ObjectDeserializer<TierWarmResponse.Builder> op) {
        op.add(Builder::acknowledged, JsonpDeserializer.booleanDeserializer(), "acknowledged");
        op.add(Builder::failedIndices, JsonpDeserializer.arrayDeserializer(TieringFailedIndex._DESERIALIZER), "failed_indices");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Boolean.hashCode(this.acknowledged);
        result = 31 * result + Objects.hashCode(this.failedIndices);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        TierWarmResponse other = (TierWarmResponse) o;
        return this.acknowledged == other.acknowledged && Objects.equals(this.failedIndices, other.failedIndices);
    }
}
