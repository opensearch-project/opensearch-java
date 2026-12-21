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

package org.opensearch.client.opensearch.knn;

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

// typedef: knn.KnnWarmupIndexStats

/**
 * Warmup result for one index. <code>skip_reasons</code> is returned only when at least one of the index's shards was skipped.
 * <code>skipped_fields</code> lists the k-NN fields that were not loaded, including on a mixed-engine index whose warmup itself ran.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class KnnWarmupIndexStats implements PlainJsonSerializable, ToCopyableBuilder<KnnWarmupIndexStats.Builder, KnnWarmupIndexStats> {

    @Nullable
    private final KnnWarmupShardCounts shards;

    @Nonnull
    private final List<KnnWarmupSkipReason> skipReasons;

    @Nonnull
    private final List<String> skippedFields;

    // ---------------------------------------------------------------------------------------------

    private KnnWarmupIndexStats(Builder builder) {
        this.shards = builder.shards;
        this.skipReasons = ApiTypeHelper.unmodifiable(builder.skipReasons);
        this.skippedFields = ApiTypeHelper.unmodifiable(builder.skippedFields);
    }

    public static KnnWarmupIndexStats of(Function<KnnWarmupIndexStats.Builder, ObjectBuilder<KnnWarmupIndexStats>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Shard counts for this index. <code>skipped</code> is a subset of <code>successful</code>.
     * <p>
     * API name: {@code _shards}
     * </p>
     */
    @Nullable
    public final KnnWarmupShardCounts shards() {
        return this.shards;
    }

    /**
     * Distinct reasons this index's shards were skipped.
     * <p>
     * API name: {@code skip_reasons}
     * </p>
     */
    @Nonnull
    public final List<KnnWarmupSkipReason> skipReasons() {
        return this.skipReasons;
    }

    /**
     * Names of the k-NN fields that were not loaded. An engine that does not create custom segment files, currently Lucene, has nothing to
     * load off-heap.
     * <p>
     * API name: {@code skipped_fields}
     * </p>
     */
    @Nonnull
    public final List<String> skippedFields() {
        return this.skippedFields;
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
        if (this.shards != null) {
            generator.writeKey("_shards");
            this.shards.serialize(generator, mapper);
        }

        if (ApiTypeHelper.isDefined(this.skipReasons)) {
            generator.writeKey("skip_reasons");
            generator.writeStartArray();
            for (KnnWarmupSkipReason item0 : this.skipReasons) {
                item0.serialize(generator, mapper);
            }
            generator.writeEnd();
        }

        if (ApiTypeHelper.isDefined(this.skippedFields)) {
            generator.writeKey("skipped_fields");
            generator.writeStartArray();
            for (String item0 : this.skippedFields) {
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
     * Builder for {@link KnnWarmupIndexStats}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, KnnWarmupIndexStats> {
        @Nullable
        private KnnWarmupShardCounts shards;
        @Nullable
        private List<KnnWarmupSkipReason> skipReasons;
        @Nullable
        private List<String> skippedFields;

        public Builder() {}

        private Builder(KnnWarmupIndexStats o) {
            this.shards = o.shards;
            this.skipReasons = _listCopy(o.skipReasons);
            this.skippedFields = _listCopy(o.skippedFields);
        }

        private Builder(Builder o) {
            this.shards = o.shards;
            this.skipReasons = _listCopy(o.skipReasons);
            this.skippedFields = _listCopy(o.skippedFields);
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Shard counts for this index. <code>skipped</code> is a subset of <code>successful</code>.
         * <p>
         * API name: {@code _shards}
         * </p>
         */
        @Nonnull
        public final Builder shards(@Nullable KnnWarmupShardCounts value) {
            this.shards = value;
            return this;
        }

        /**
         * Shard counts for this index. <code>skipped</code> is a subset of <code>successful</code>.
         * <p>
         * API name: {@code _shards}
         * </p>
         */
        @Nonnull
        public final Builder shards(Function<KnnWarmupShardCounts.Builder, ObjectBuilder<KnnWarmupShardCounts>> fn) {
            return shards(fn.apply(new KnnWarmupShardCounts.Builder()).build());
        }

        /**
         * Distinct reasons this index's shards were skipped.
         * <p>
         * API name: {@code skip_reasons}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>skipReasons</code>.
         * </p>
         */
        @Nonnull
        public final Builder skipReasons(List<KnnWarmupSkipReason> list) {
            this.skipReasons = _listAddAll(this.skipReasons, list);
            return this;
        }

        /**
         * Distinct reasons this index's shards were skipped.
         * <p>
         * API name: {@code skip_reasons}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>skipReasons</code>.
         * </p>
         */
        @Nonnull
        public final Builder skipReasons(KnnWarmupSkipReason value, KnnWarmupSkipReason... values) {
            this.skipReasons = _listAdd(this.skipReasons, value, values);
            return this;
        }

        /**
         * Names of the k-NN fields that were not loaded. An engine that does not create custom segment files, currently Lucene, has nothing
         * to load off-heap.
         * <p>
         * API name: {@code skipped_fields}
         * </p>
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>skippedFields</code>.
         * </p>
         */
        @Nonnull
        public final Builder skippedFields(List<String> list) {
            this.skippedFields = _listAddAll(this.skippedFields, list);
            return this;
        }

        /**
         * Names of the k-NN fields that were not loaded. An engine that does not create custom segment files, currently Lucene, has nothing
         * to load off-heap.
         * <p>
         * API name: {@code skipped_fields}
         * </p>
         *
         * <p>
         * Adds one or more values to <code>skippedFields</code>.
         * </p>
         */
        @Nonnull
        public final Builder skippedFields(String value, String... values) {
            this.skippedFields = _listAdd(this.skippedFields, value, values);
            return this;
        }

        /**
         * Builds a {@link KnnWarmupIndexStats}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public KnnWarmupIndexStats build() {
            _checkSingleUse();

            return new KnnWarmupIndexStats(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link KnnWarmupIndexStats}
     */
    public static final JsonpDeserializer<KnnWarmupIndexStats> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        KnnWarmupIndexStats::setupKnnWarmupIndexStatsDeserializer
    );

    protected static void setupKnnWarmupIndexStatsDeserializer(ObjectDeserializer<KnnWarmupIndexStats.Builder> op) {
        op.add(Builder::shards, KnnWarmupShardCounts._DESERIALIZER, "_shards");
        op.add(Builder::skipReasons, JsonpDeserializer.arrayDeserializer(KnnWarmupSkipReason._DESERIALIZER), "skip_reasons");
        op.add(Builder::skippedFields, JsonpDeserializer.arrayDeserializer(JsonpDeserializer.stringDeserializer()), "skipped_fields");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Objects.hashCode(this.shards);
        result = 31 * result + Objects.hashCode(this.skipReasons);
        result = 31 * result + Objects.hashCode(this.skippedFields);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        KnnWarmupIndexStats other = (KnnWarmupIndexStats) o;
        return Objects.equals(this.shards, other.shards)
            && Objects.equals(this.skipReasons, other.skipReasons)
            && Objects.equals(this.skippedFields, other.skippedFields);
    }
}
