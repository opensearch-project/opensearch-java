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

import jakarta.json.stream.JsonGenerator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.json.JsonData;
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

// typedef: _global.scripts_painless_context.Response

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class ScriptsPainlessContextResponse
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<ScriptsPainlessContextResponse.Builder, ScriptsPainlessContextResponse> {

    @Nonnull
    private final List<Map<String, JsonData>> classBindings;

    @Nonnull
    private final List<Map<String, JsonData>> classes;

    @Nonnull
    private final List<String> contexts;

    @Nonnull
    private final List<Map<String, JsonData>> importedMethods;

    @Nonnull
    private final List<Map<String, JsonData>> instanceBindings;

    @Nullable
    private final String name;

    // ---------------------------------------------------------------------------------------------

    private ScriptsPainlessContextResponse(Builder builder) {
        this.classBindings = ApiTypeHelper.unmodifiable(builder.classBindings);
        this.classes = ApiTypeHelper.unmodifiable(builder.classes);
        this.contexts = ApiTypeHelper.unmodifiable(builder.contexts);
        this.importedMethods = ApiTypeHelper.unmodifiable(builder.importedMethods);
        this.instanceBindings = ApiTypeHelper.unmodifiable(builder.instanceBindings);
        this.name = builder.name;
    }

    public static ScriptsPainlessContextResponse of(
        Function<ScriptsPainlessContextResponse.Builder, ObjectBuilder<ScriptsPainlessContextResponse>> fn
    ) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The class bindings available to the selected context.
     * <p>
     * API name: {@code class_bindings}
     * </p>
     */
    @Nonnull
    public final List<Map<String, JsonData>> classBindings() {
        return this.classBindings;
    }

    /**
     * The classes available to the selected context.
     * <p>
     * API name: {@code classes}
     * </p>
     */
    @Nonnull
    public final List<Map<String, JsonData>> classes() {
        return this.classes;
    }

    /**
     * The available Painless contexts.
     * <p>
     * API name: {@code contexts}
     * </p>
     */
    @Nonnull
    public final List<String> contexts() {
        return this.contexts;
    }

    /**
     * The methods imported into the selected context.
     * <p>
     * API name: {@code imported_methods}
     * </p>
     */
    @Nonnull
    public final List<Map<String, JsonData>> importedMethods() {
        return this.importedMethods;
    }

    /**
     * The instance bindings available to the selected context.
     * <p>
     * API name: {@code instance_bindings}
     * </p>
     */
    @Nonnull
    public final List<Map<String, JsonData>> instanceBindings() {
        return this.instanceBindings;
    }

    /**
     * The selected Painless context.
     * <p>
     * API name: {@code name}
     * </p>
     */
    @Nullable
    public final String name() {
        return this.name;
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
        if (ApiTypeHelper.isDefined(this.classBindings)) {
            generator.writeKey("class_bindings");
            generator.writeStartArray();
            for (Map<String, JsonData> item0 : this.classBindings) {
                generator.writeStartObject();
                if (item0 != null) {
                    for (Map.Entry<String, JsonData> item1 : item0.entrySet()) {
                        generator.writeKey(item1.getKey());
                        item1.getValue().serialize(generator, mapper);
                    }
                }
                generator.writeEnd();
            }
            generator.writeEnd();
        }

        if (ApiTypeHelper.isDefined(this.classes)) {
            generator.writeKey("classes");
            generator.writeStartArray();
            for (Map<String, JsonData> item0 : this.classes) {
                generator.writeStartObject();
                if (item0 != null) {
                    for (Map.Entry<String, JsonData> item1 : item0.entrySet()) {
                        generator.writeKey(item1.getKey());
                        item1.getValue().serialize(generator, mapper);
                    }
                }
                generator.writeEnd();
            }
            generator.writeEnd();
        }

        if (ApiTypeHelper.isDefined(this.contexts)) {
            generator.writeKey("contexts");
            generator.writeStartArray();
            for (String item0 : this.contexts) {
                generator.write(item0);
            }
            generator.writeEnd();
        }

        if (ApiTypeHelper.isDefined(this.importedMethods)) {
            generator.writeKey("imported_methods");
            generator.writeStartArray();
            for (Map<String, JsonData> item0 : this.importedMethods) {
                generator.writeStartObject();
                if (item0 != null) {
                    for (Map.Entry<String, JsonData> item1 : item0.entrySet()) {
                        generator.writeKey(item1.getKey());
                        item1.getValue().serialize(generator, mapper);
                    }
                }
                generator.writeEnd();
            }
            generator.writeEnd();
        }

        if (ApiTypeHelper.isDefined(this.instanceBindings)) {
            generator.writeKey("instance_bindings");
            generator.writeStartArray();
            for (Map<String, JsonData> item0 : this.instanceBindings) {
                generator.writeStartObject();
                if (item0 != null) {
                    for (Map.Entry<String, JsonData> item1 : item0.entrySet()) {
                        generator.writeKey(item1.getKey());
                        item1.getValue().serialize(generator, mapper);
                    }
                }
                generator.writeEnd();
            }
            generator.writeEnd();
        }

        if (this.name != null) {
            generator.writeKey("name");
            generator.write(this.name);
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
     * Builder for {@link ScriptsPainlessContextResponse}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, ScriptsPainlessContextResponse> {
        @Nullable
        private List<Map<String, JsonData>> classBindings;
        @Nullable
        private List<Map<String, JsonData>> classes;
        @Nullable
        private List<String> contexts;
        @Nullable
        private List<Map<String, JsonData>> importedMethods;
        @Nullable
        private List<Map<String, JsonData>> instanceBindings;
        @Nullable
        private String name;

        public Builder() {}

        private Builder(ScriptsPainlessContextResponse o) {
            this.classBindings = _listCopy(o.classBindings);
            this.classes = _listCopy(o.classes);
            this.contexts = _listCopy(o.contexts);
            this.importedMethods = _listCopy(o.importedMethods);
            this.instanceBindings = _listCopy(o.instanceBindings);
            this.name = o.name;
        }

        private Builder(Builder o) {
            this.classBindings = _listCopy(o.classBindings);
            this.classes = _listCopy(o.classes);
            this.contexts = _listCopy(o.contexts);
            this.importedMethods = _listCopy(o.importedMethods);
            this.instanceBindings = _listCopy(o.instanceBindings);
            this.name = o.name;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The class bindings available to the selected context.
         * <p>
         * API name: {@code class_bindings}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>classBindings</code>.
         * </p>
         */
        @Nonnull
        public final Builder classBindings(List<Map<String, JsonData>> list) {
            this.classBindings = _listAddAll(this.classBindings, list);
            return this;
        }

        /**
         * The class bindings available to the selected context.
         * <p>
         * API name: {@code class_bindings}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>classBindings</code>.
         * </p>
         */
        @Nonnull
        public final Builder classBindings(Map<String, JsonData> value, Map<String, JsonData>... values) {
            this.classBindings = _listAdd(this.classBindings, value, values);
            return this;
        }

        /**
         * The classes available to the selected context.
         * <p>
         * API name: {@code classes}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>classes</code>.
         * </p>
         */
        @Nonnull
        public final Builder classes(List<Map<String, JsonData>> list) {
            this.classes = _listAddAll(this.classes, list);
            return this;
        }

        /**
         * The classes available to the selected context.
         * <p>
         * API name: {@code classes}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>classes</code>.
         * </p>
         */
        @Nonnull
        public final Builder classes(Map<String, JsonData> value, Map<String, JsonData>... values) {
            this.classes = _listAdd(this.classes, value, values);
            return this;
        }

        /**
         * The available Painless contexts.
         * <p>
         * API name: {@code contexts}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>contexts</code>.
         * </p>
         */
        @Nonnull
        public final Builder contexts(List<String> list) {
            this.contexts = _listAddAll(this.contexts, list);
            return this;
        }

        /**
         * The available Painless contexts.
         * <p>
         * API name: {@code contexts}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>contexts</code>.
         * </p>
         */
        @Nonnull
        public final Builder contexts(String value, String... values) {
            this.contexts = _listAdd(this.contexts, value, values);
            return this;
        }

        /**
         * The methods imported into the selected context.
         * <p>
         * API name: {@code imported_methods}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>importedMethods</code>.
         * </p>
         */
        @Nonnull
        public final Builder importedMethods(List<Map<String, JsonData>> list) {
            this.importedMethods = _listAddAll(this.importedMethods, list);
            return this;
        }

        /**
         * The methods imported into the selected context.
         * <p>
         * API name: {@code imported_methods}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>importedMethods</code>.
         * </p>
         */
        @Nonnull
        public final Builder importedMethods(Map<String, JsonData> value, Map<String, JsonData>... values) {
            this.importedMethods = _listAdd(this.importedMethods, value, values);
            return this;
        }

        /**
         * The instance bindings available to the selected context.
         * <p>
         * API name: {@code instance_bindings}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>instanceBindings</code>.
         * </p>
         */
        @Nonnull
        public final Builder instanceBindings(List<Map<String, JsonData>> list) {
            this.instanceBindings = _listAddAll(this.instanceBindings, list);
            return this;
        }

        /**
         * The instance bindings available to the selected context.
         * <p>
         * API name: {@code instance_bindings}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>instanceBindings</code>.
         * </p>
         */
        @Nonnull
        public final Builder instanceBindings(Map<String, JsonData> value, Map<String, JsonData>... values) {
            this.instanceBindings = _listAdd(this.instanceBindings, value, values);
            return this;
        }

        /**
         * The selected Painless context.
         * <p>
         * API name: {@code name}
         * </p>
         */
        @Nonnull
        public final Builder name(@Nullable String value) {
            this.name = value;
            return this;
        }

        /**
         * Builds a {@link ScriptsPainlessContextResponse}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public ScriptsPainlessContextResponse build() {
            _checkSingleUse();

            return new ScriptsPainlessContextResponse(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link ScriptsPainlessContextResponse}
     */
    public static final JsonpDeserializer<ScriptsPainlessContextResponse> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        ScriptsPainlessContextResponse::setupScriptsPainlessContextResponseDeserializer
    );

    protected static void setupScriptsPainlessContextResponseDeserializer(ObjectDeserializer<ScriptsPainlessContextResponse.Builder> op) {
        op.add(
            Builder::classBindings,
            JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringMapDeserializer(JsonData._DESERIALIZER)),
            "class_bindings"
        );
        op.add(
            Builder::classes,
            JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringMapDeserializer(JsonData._DESERIALIZER)),
            "classes"
        );
        op.add(Builder::contexts, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "contexts");
        op.add(
            Builder::importedMethods,
            JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringMapDeserializer(JsonData._DESERIALIZER)),
            "imported_methods"
        );
        op.add(
            Builder::instanceBindings,
            JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringMapDeserializer(JsonData._DESERIALIZER)),
            "instance_bindings"
        );
        op.add(Builder::name, JsonpDeserializer.stringDeserializer(), "name");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.classBindings);
        result = 31 * result + Objects.hashCode(this.classes);
        result = 31 * result + Objects.hashCode(this.contexts);
        result = 31 * result + Objects.hashCode(this.importedMethods);
        result = 31 * result + Objects.hashCode(this.instanceBindings);
        result = 31 * result + Objects.hashCode(this.name);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        ScriptsPainlessContextResponse other = (ScriptsPainlessContextResponse) o;
        return Objects.equals(this.classBindings, other.classBindings)
            && Objects.equals(this.classes, other.classes)
            && Objects.equals(this.contexts, other.contexts)
            && Objects.equals(this.importedMethods, other.importedMethods)
            && Objects.equals(this.instanceBindings, other.instanceBindings)
            && Objects.equals(this.name, other.name);
    }
}
