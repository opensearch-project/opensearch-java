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

package org.opensearch.client.opensearch.indices.segments;

import jakarta.json.stream.JsonGenerator;
import java.util.List;
import java.util.Map;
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

// typedef: indices.segments.Segment

/**
 * The detailed information about a segment.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class Segment implements PlainJsonSerializable, ToCopyableBuilder<Segment.Builder, Segment> {

    @Nonnull
    private final Map<String, String> attributes;

    private final boolean committed;

    @Nullable
    private final Boolean compound;

    private final int deletedDocs;

    private final int generation;

    @Nullable
    private final String memory;

    @Nullable
    private final Long memoryInBytes;

    private final int numDocs;

    private final boolean search;

    @Nullable
    private final String size;

    private final long sizeInBytes;

    @Nonnull
    private final List<SegmentSortField> sort;

    @Nonnull
    private final String version;

    // ---------------------------------------------------------------------------------------------

    private Segment(Builder builder) {
        this.attributes = ApiTypeHelper.unmodifiable(builder.attributes);
        this.committed = ApiTypeHelper.requireNonNull(builder.committed, this, "committed");
        this.compound = builder.compound;
        this.deletedDocs = ApiTypeHelper.requireNonNull(builder.deletedDocs, this, "deletedDocs");
        this.generation = ApiTypeHelper.requireNonNull(builder.generation, this, "generation");
        this.memory = builder.memory;
        this.memoryInBytes = builder.memoryInBytes;
        this.numDocs = ApiTypeHelper.requireNonNull(builder.numDocs, this, "numDocs");
        this.search = ApiTypeHelper.requireNonNull(builder.search, this, "search");
        this.size = builder.size;
        this.sizeInBytes = ApiTypeHelper.requireNonNull(builder.sizeInBytes, this, "sizeInBytes");
        this.sort = ApiTypeHelper.unmodifiable(builder.sort);
        this.version = ApiTypeHelper.requireNonNull(builder.version, this, "version");
    }

    public static Segment of(Function<Segment.Builder, ObjectBuilder<Segment>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * The attributes of the segment.
     * <p>
     * API name: {@code attributes}
     * </p>
     */
    @Nonnull
    public final Map<String, String> attributes() {
        return this.attributes;
    }

    /**
     * Required - Whether the segment is committed.
     * <p>
     * API name: {@code committed}
     * </p>
     */
    public final boolean committed() {
        return this.committed;
    }

    /**
     * Whether the segment is compound.
     * <p>
     * API name: {@code compound}
     * </p>
     */
    @Nullable
    public final Boolean compound() {
        return this.compound;
    }

    /**
     * Required - The number of deleted documents in the segment.
     * <p>
     * API name: {@code deleted_docs}
     * </p>
     */
    public final int deletedDocs() {
        return this.deletedDocs;
    }

    /**
     * Required - The generation number of the segment.
     * <p>
     * API name: {@code generation}
     * </p>
     */
    public final int generation() {
        return this.generation;
    }

    /**
     * API name: {@code memory}
     */
    @Nullable
    public final String memory() {
        return this.memory;
    }

    /**
     * API name: {@code memory_in_bytes}
     */
    @Nullable
    public final Long memoryInBytes() {
        return this.memoryInBytes;
    }

    /**
     * Required - The number of documents in the segment.
     * <p>
     * API name: {@code num_docs}
     * </p>
     */
    public final int numDocs() {
        return this.numDocs;
    }

    /**
     * Required - Whether the segment is searchable.
     * <p>
     * API name: {@code search}
     * </p>
     */
    public final boolean search() {
        return this.search;
    }

    /**
     * API name: {@code size}
     */
    @Nullable
    public final String size() {
        return this.size;
    }

    /**
     * Required - API name: {@code size_in_bytes}
     */
    public final long sizeInBytes() {
        return this.sizeInBytes;
    }

    /**
     * The index sort fields for the segment, in sort priority order.
     * <p>
     * API name: {@code sort}
     * </p>
     */
    @Nonnull
    public final List<SegmentSortField> sort() {
        return this.sort;
    }

    /**
     * Required - API name: {@code version}
     */
    @Nonnull
    public final String version() {
        return this.version;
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
        if (ApiTypeHelper.isDefined(this.attributes)) {
            generator.writeKey("attributes");
            generator.writeStartObject();
            for (Map.Entry<String, String> item0 : this.attributes.entrySet()) {
                generator.writeKey(item0.getKey());
                generator.write(item0.getValue());
            }
            generator.writeEnd();
        }

        generator.writeKey("committed");
        generator.write(this.committed);

        if (this.compound != null) {
            generator.writeKey("compound");
            generator.write(this.compound);
        }

        generator.writeKey("deleted_docs");
        generator.write(this.deletedDocs);

        generator.writeKey("generation");
        generator.write(this.generation);

        if (this.memory != null) {
            generator.writeKey("memory");
            generator.write(this.memory);
        }

        if (this.memoryInBytes != null) {
            generator.writeKey("memory_in_bytes");
            generator.write(this.memoryInBytes);
        }

        generator.writeKey("num_docs");
        generator.write(this.numDocs);

        generator.writeKey("search");
        generator.write(this.search);

        if (this.size != null) {
            generator.writeKey("size");
            generator.write(this.size);
        }

        generator.writeKey("size_in_bytes");
        generator.write(this.sizeInBytes);

        if (ApiTypeHelper.isDefined(this.sort)) {
            generator.writeKey("sort");
            generator.writeStartArray();
            for (SegmentSortField item0 : this.sort) {
                item0.serialize(generator, mapper);
            }
            generator.writeEnd();
        }

        generator.writeKey("version");
        generator.write(this.version);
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
     * Builder for {@link Segment}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, Segment> {
        @Nullable
        private Map<String, String> attributes;
        private Boolean committed;
        @Nullable
        private Boolean compound;
        private Integer deletedDocs;
        private Integer generation;
        @Nullable
        private String memory;
        @Nullable
        private Long memoryInBytes;
        private Integer numDocs;
        private Boolean search;
        @Nullable
        private String size;
        private Long sizeInBytes;
        @Nullable
        private List<SegmentSortField> sort;
        private String version;

        public Builder() {}

        private Builder(Segment o) {
            this.attributes = _mapCopy(o.attributes);
            this.committed = o.committed;
            this.compound = o.compound;
            this.deletedDocs = o.deletedDocs;
            this.generation = o.generation;
            this.memory = o.memory;
            this.memoryInBytes = o.memoryInBytes;
            this.numDocs = o.numDocs;
            this.search = o.search;
            this.size = o.size;
            this.sizeInBytes = o.sizeInBytes;
            this.sort = _listCopy(o.sort);
            this.version = o.version;
        }

        private Builder(Builder o) {
            this.attributes = _mapCopy(o.attributes);
            this.committed = o.committed;
            this.compound = o.compound;
            this.deletedDocs = o.deletedDocs;
            this.generation = o.generation;
            this.memory = o.memory;
            this.memoryInBytes = o.memoryInBytes;
            this.numDocs = o.numDocs;
            this.search = o.search;
            this.size = o.size;
            this.sizeInBytes = o.sizeInBytes;
            this.sort = _listCopy(o.sort);
            this.version = o.version;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * The attributes of the segment.
         * <p>
         * API name: {@code attributes}
         * </p>
         *
         * <p>
         * Adds all elements of <code>map</code> to <code>attributes</code>.
         * </p>
         */
        @Nonnull
        public final Builder attributes(Map<String, String> map) {
            this.attributes = _mapPutAll(this.attributes, map);
            return this;
        }

        /**
         * The attributes of the segment.
         * <p>
         * API name: {@code attributes}
         * </p>
         *
         * <p>
         * Adds an entry to <code>attributes</code>.
         * </p>
         */
        @Nonnull
        public final Builder attributes(String key, String value) {
            this.attributes = _mapPut(this.attributes, key, value);
            return this;
        }

        /**
         * Required - Whether the segment is committed.
         * <p>
         * API name: {@code committed}
         * </p>
         */
        @Nonnull
        public final Builder committed(boolean value) {
            this.committed = value;
            return this;
        }

        /**
         * Whether the segment is compound.
         * <p>
         * API name: {@code compound}
         * </p>
         */
        @Nonnull
        public final Builder compound(@Nullable Boolean value) {
            this.compound = value;
            return this;
        }

        /**
         * Required - The number of deleted documents in the segment.
         * <p>
         * API name: {@code deleted_docs}
         * </p>
         */
        @Nonnull
        public final Builder deletedDocs(int value) {
            this.deletedDocs = value;
            return this;
        }

        /**
         * Required - The generation number of the segment.
         * <p>
         * API name: {@code generation}
         * </p>
         */
        @Nonnull
        public final Builder generation(int value) {
            this.generation = value;
            return this;
        }

        /**
         * API name: {@code memory}
         */
        @Nonnull
        public final Builder memory(@Nullable String value) {
            this.memory = value;
            return this;
        }

        /**
         * API name: {@code memory_in_bytes}
         */
        @Nonnull
        public final Builder memoryInBytes(@Nullable Long value) {
            this.memoryInBytes = value;
            return this;
        }

        /**
         * Required - The number of documents in the segment.
         * <p>
         * API name: {@code num_docs}
         * </p>
         */
        @Nonnull
        public final Builder numDocs(int value) {
            this.numDocs = value;
            return this;
        }

        /**
         * Required - Whether the segment is searchable.
         * <p>
         * API name: {@code search}
         * </p>
         */
        @Nonnull
        public final Builder search(boolean value) {
            this.search = value;
            return this;
        }

        /**
         * API name: {@code size}
         */
        @Nonnull
        public final Builder size(@Nullable String value) {
            this.size = value;
            return this;
        }

        /**
         * Required - API name: {@code size_in_bytes}
         */
        @Nonnull
        public final Builder sizeInBytes(long value) {
            this.sizeInBytes = value;
            return this;
        }

        /**
         * The index sort fields for the segment, in sort priority order.
         * <p>
         * API name: {@code sort}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>sort</code>.
         * </p>
         */
        @Nonnull
        public final Builder sort(List<SegmentSortField> list) {
            this.sort = _listAddAll(this.sort, list);
            return this;
        }

        /**
         * The index sort fields for the segment, in sort priority order.
         * <p>
         * API name: {@code sort}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>sort</code>.
         * </p>
         */
        @Nonnull
        public final Builder sort(SegmentSortField value, SegmentSortField... values) {
            this.sort = _listAdd(this.sort, value, values);
            return this;
        }

        /**
         * The index sort fields for the segment, in sort priority order.
         * <p>
         * API name: {@code sort}
         * </p>
         *
         * <p>
         * Adds a value to <code>sort</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder sort(Function<SegmentSortField.Builder, ObjectBuilder<SegmentSortField>> fn) {
            return sort(fn.apply(new SegmentSortField.Builder()).build());
        }

        /**
         * Required - API name: {@code version}
         */
        @Nonnull
        public final Builder version(String value) {
            this.version = value;
            return this;
        }

        /**
         * Builds a {@link Segment}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public Segment build() {
            _checkSingleUse();

            return new Segment(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link Segment}
     */
    public static final JsonpDeserializer<Segment> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        Segment::setupSegmentDeserializer
    );

    protected static void setupSegmentDeserializer(ObjectDeserializer<Segment.Builder> op) {
        op.add(Builder::attributes, JsonpDeserializer.stringMapDeserializer(JsonpDeserializer.stringDeserializer()), "attributes");
        op.add(Builder::committed, JsonpDeserializer.booleanDeserializer(), "committed");
        op.add(Builder::compound, JsonpDeserializer.booleanDeserializer(), "compound");
        op.add(Builder::deletedDocs, JsonpDeserializer.integerDeserializer(), "deleted_docs");
        op.add(Builder::generation, JsonpDeserializer.integerDeserializer(), "generation");
        op.add(Builder::memory, JsonpDeserializer.stringDeserializer(), "memory");
        op.add(Builder::memoryInBytes, JsonpDeserializer.longDeserializer(), "memory_in_bytes");
        op.add(Builder::numDocs, JsonpDeserializer.integerDeserializer(), "num_docs");
        op.add(Builder::search, JsonpDeserializer.booleanDeserializer(), "search");
        op.add(Builder::size, JsonpDeserializer.stringDeserializer(), "size");
        op.add(Builder::sizeInBytes, JsonpDeserializer.longDeserializer(), "size_in_bytes");
        op.add(Builder::sort, JsonpDeserializer.arrayDeserializer(SegmentSortField._DESERIALIZER), "sort");
        op.add(Builder::version, JsonpDeserializer.stringDeserializer(), "version");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.attributes);
        result = 31 * result + Boolean.hashCode(this.committed);
        result = 31 * result + Objects.hashCode(this.compound);
        result = 31 * result + Integer.hashCode(this.deletedDocs);
        result = 31 * result + Integer.hashCode(this.generation);
        result = 31 * result + Objects.hashCode(this.memory);
        result = 31 * result + Objects.hashCode(this.memoryInBytes);
        result = 31 * result + Integer.hashCode(this.numDocs);
        result = 31 * result + Boolean.hashCode(this.search);
        result = 31 * result + Objects.hashCode(this.size);
        result = 31 * result + Long.hashCode(this.sizeInBytes);
        result = 31 * result + Objects.hashCode(this.sort);
        result = 31 * result + this.version.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        Segment other = (Segment) o;
        return Objects.equals(this.attributes, other.attributes)
            && this.committed == other.committed
            && Objects.equals(this.compound, other.compound)
            && this.deletedDocs == other.deletedDocs
            && this.generation == other.generation
            && Objects.equals(this.memory, other.memory)
            && Objects.equals(this.memoryInBytes, other.memoryInBytes)
            && this.numDocs == other.numDocs
            && this.search == other.search
            && Objects.equals(this.size, other.size)
            && this.sizeInBytes == other.sizeInBytes
            && Objects.equals(this.sort, other.sort)
            && this.version.equals(other.version);
    }
}
