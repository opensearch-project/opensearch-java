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
import java.util.List;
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

// typedef: views.View

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class View implements PlainJsonSerializable, ToCopyableBuilder<View.Builder, View> {

    private final long createdAt;

    @Nonnull
    private final String description;

    private final long modifiedAt;

    @Nonnull
    private final String name;

    @Nonnull
    private final List<ViewTarget> targets;

    // ---------------------------------------------------------------------------------------------

    private View(Builder builder) {
        this.createdAt = ApiTypeHelper.requireNonNull(builder.createdAt, this, "createdAt");
        this.description = ApiTypeHelper.requireNonNull(builder.description, this, "description");
        this.modifiedAt = ApiTypeHelper.requireNonNull(builder.modifiedAt, this, "modifiedAt");
        this.name = ApiTypeHelper.requireNonNull(builder.name, this, "name");
        this.targets = ApiTypeHelper.unmodifiableRequired(builder.targets, this, "targets");
    }

    public static View of(Function<View.Builder, ObjectBuilder<View>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The view creation time in milliseconds since the Unix epoch.
     * <p>
     * API name: {@code createdAt}
     * </p>
     */
    public final long createdAt() {
        return this.createdAt;
    }

    /**
     * Required - A description of the view.
     * <p>
     * API name: {@code description}
     * </p>
     */
    @Nonnull
    public final String description() {
        return this.description;
    }

    /**
     * Required - The last modification time in milliseconds since the Unix epoch.
     * <p>
     * API name: {@code modifiedAt}
     * </p>
     */
    public final long modifiedAt() {
        return this.modifiedAt;
    }

    /**
     * Required - The view name.
     * <p>
     * API name: {@code name}
     * </p>
     */
    @Nonnull
    public final String name() {
        return this.name;
    }

    /**
     * Required - API name: {@code targets}
     */
    @Nonnull
    public final List<ViewTarget> targets() {
        return this.targets;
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
        generator.writeKey("createdAt");
        generator.write(this.createdAt);

        generator.writeKey("description");
        generator.write(this.description);

        generator.writeKey("modifiedAt");
        generator.write(this.modifiedAt);

        generator.writeKey("name");
        generator.write(this.name);

        generator.writeKey("targets");
        generator.writeStartArray();
        for (ViewTarget item0 : this.targets) {
            item0.serialize(generator, mapper);
        }
        generator.writeEnd();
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
     * Builder for {@link View}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, View> {
        private Long createdAt;
        private String description;
        private Long modifiedAt;
        private String name;
        private List<ViewTarget> targets;

        public Builder() {}

        private Builder(View o) {
            this.createdAt = o.createdAt;
            this.description = o.description;
            this.modifiedAt = o.modifiedAt;
            this.name = o.name;
            this.targets = _listCopy(o.targets);
        }

        private Builder(Builder o) {
            this.createdAt = o.createdAt;
            this.description = o.description;
            this.modifiedAt = o.modifiedAt;
            this.name = o.name;
            this.targets = _listCopy(o.targets);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The view creation time in milliseconds since the Unix epoch.
         * <p>
         * API name: {@code createdAt}
         * </p>
         */
        @Nonnull
        public final Builder createdAt(long value) {
            this.createdAt = value;
            return this;
        }

        /**
         * Required - A description of the view.
         * <p>
         * API name: {@code description}
         * </p>
         */
        @Nonnull
        public final Builder description(String value) {
            this.description = value;
            return this;
        }

        /**
         * Required - The last modification time in milliseconds since the Unix epoch.
         * <p>
         * API name: {@code modifiedAt}
         * </p>
         */
        @Nonnull
        public final Builder modifiedAt(long value) {
            this.modifiedAt = value;
            return this;
        }

        /**
         * Required - The view name.
         * <p>
         * API name: {@code name}
         * </p>
         */
        @Nonnull
        public final Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required - API name: {@code targets}
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>targets</code>.
         * </p>
         */
        @Nonnull
        public final Builder targets(List<ViewTarget> list) {
            this.targets = _listAddAll(this.targets, list);
            return this;
        }

        /**
         * Required - API name: {@code targets}
         *
         * <p>
         * Adds one or more values to <code>targets</code>.
         * </p>
         */
        @Nonnull
        public final Builder targets(ViewTarget value, ViewTarget... values) {
            this.targets = _listAdd(this.targets, value, values);
            return this;
        }

        /**
         * Required - API name: {@code targets}
         *
         * <p>
         * Adds a value to <code>targets</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder targets(Function<ViewTarget.Builder, ObjectBuilder<ViewTarget>> fn) {
            return targets(fn.apply(new ViewTarget.Builder()).build());
        }

        /**
         * Builds a {@link View}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public View build() {
            _checkSingleUse();

            return new View(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link View}
     */
    public static final JsonpDeserializer<View> _DESERIALIZER = ObjectBuilderDeserializer.lazy(Builder::new, View::setupViewDeserializer);

    protected static void setupViewDeserializer(ObjectDeserializer<View.Builder> op) {
        op.add(Builder::createdAt, JsonpDeserializer.longDeserializer(), "createdAt");
        op.add(Builder::description, JsonpDeserializer.stringDeserializer(), "description");
        op.add(Builder::modifiedAt, JsonpDeserializer.longDeserializer(), "modifiedAt");
        op.add(Builder::name, JsonpDeserializer.stringDeserializer(), "name");
        op.add(Builder::targets, JsonpDeserializer.arrayDeserializer(ViewTarget._DESERIALIZER), "targets");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Long.hashCode(this.createdAt);
        result = 31 * result + this.description.hashCode();
        result = 31 * result + Long.hashCode(this.modifiedAt);
        result = 31 * result + this.name.hashCode();
        result = 31 * result + this.targets.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        View other = (View) o;
        return this.createdAt == other.createdAt
            && this.description.equals(other.description)
            && this.modifiedAt == other.modifiedAt
            && this.name.equals(other.name)
            && this.targets.equals(other.targets);
    }
}
