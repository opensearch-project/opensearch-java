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

package org.opensearch.client.opensearch.rules;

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

// typedef: rules.get.Response

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class GetRulesResponse implements PlainJsonSerializable, ToCopyableBuilder<GetRulesResponse.Builder, GetRulesResponse> {

    @Nonnull
    private final List<Rule> rules;

    @Nonnull
    private final List<String> searchAfter;

    // ---------------------------------------------------------------------------------------------

    private GetRulesResponse(Builder builder) {
        this.rules = ApiTypeHelper.unmodifiableRequired(builder.rules, this, "rules");
        this.searchAfter = ApiTypeHelper.unmodifiable(builder.searchAfter);
    }

    public static GetRulesResponse of(Function<GetRulesResponse.Builder, ObjectBuilder<GetRulesResponse>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The matching rules.
     * <p>
     * API name: {@code rules}
     * </p>
     */
    @Nonnull
    public final List<Rule> rules() {
        return this.rules;
    }

    /**
     * The sort value to pass to a subsequent request.
     * <p>
     * API name: {@code search_after}
     * </p>
     */
    @Nonnull
    public final List<String> searchAfter() {
        return this.searchAfter;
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
        generator.writeKey("rules");
        generator.writeStartArray();
        for (Rule item0 : this.rules) {
            item0.serialize(generator, mapper);
        }
        generator.writeEnd();

        if (ApiTypeHelper.isDefined(this.searchAfter)) {
            generator.writeKey("search_after");
            generator.writeStartArray();
            for (String item0 : this.searchAfter) {
                generator.write(item0);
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
     * Builder for {@link GetRulesResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, GetRulesResponse> {
        private List<Rule> rules;
        @Nullable
        private List<String> searchAfter;

        public Builder() {}

        private Builder(GetRulesResponse o) {
            this.rules = _listCopy(o.rules);
            this.searchAfter = _listCopy(o.searchAfter);
        }

        private Builder(Builder o) {
            this.rules = _listCopy(o.rules);
            this.searchAfter = _listCopy(o.searchAfter);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The matching rules.
         * <p>
         * API name: {@code rules}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>rules</code>.
         * </p>
         */
        @Nonnull
        public final Builder rules(List<Rule> list) {
            this.rules = _listAddAll(this.rules, list);
            return this;
        }

        /**
         * Required - The matching rules.
         * <p>
         * API name: {@code rules}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>rules</code>.
         * </p>
         */
        @Nonnull
        public final Builder rules(Rule value, Rule... values) {
            this.rules = _listAdd(this.rules, value, values);
            return this;
        }

        /**
         * Required - The matching rules.
         * <p>
         * API name: {@code rules}
         * </p>
         *
         * <p>
         * Adds a value to <code>rules</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder rules(Function<Rule.Builder, ObjectBuilder<Rule>> fn) {
            return rules(fn.apply(new Rule.Builder()).build());
        }

        /**
         * The sort value to pass to a subsequent request.
         * <p>
         * API name: {@code search_after}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>searchAfter</code>.
         * </p>
         */
        @Nonnull
        public final Builder searchAfter(List<String> list) {
            this.searchAfter = _listAddAll(this.searchAfter, list);
            return this;
        }

        /**
         * The sort value to pass to a subsequent request.
         * <p>
         * API name: {@code search_after}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>searchAfter</code>.
         * </p>
         */
        @Nonnull
        public final Builder searchAfter(String value, String... values) {
            this.searchAfter = _listAdd(this.searchAfter, value, values);
            return this;
        }

        /**
         * Builds a {@link GetRulesResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public GetRulesResponse build() {
            _checkSingleUse();

            return new GetRulesResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link GetRulesResponse}
     */
    public static final JsonpDeserializer<GetRulesResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        GetRulesResponse::setupGetRulesResponseDeserializer
    );

    protected static void setupGetRulesResponseDeserializer(ObjectDeserializer<GetRulesResponse.Builder> op) {
        op.add(Builder::rules, JsonpDeserializer.arrayDeserializer(Rule._DESERIALIZER), "rules");
        op.add(Builder::searchAfter, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "search_after");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.rules.hashCode();
        result = 31 * result + Objects.hashCode(this.searchAfter);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        GetRulesResponse other = (GetRulesResponse) o;
        return this.rules.equals(other.rules) && Objects.equals(this.searchAfter, other.searchAfter);
    }
}
