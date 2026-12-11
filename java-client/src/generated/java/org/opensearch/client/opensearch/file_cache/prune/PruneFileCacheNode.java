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

package org.opensearch.client.opensearch.file_cache.prune;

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
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ObjectBuilderBase;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: file_cache.prune.PruneFileCacheNode

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class PruneFileCacheNode implements PlainJsonSerializable, ToCopyableBuilder<PruneFileCacheNode.Builder, PruneFileCacheNode> {

    private final long cacheCapacity;

    @Nonnull
    private final String host;

    @Nonnull
    private final String ip;

    @Nonnull
    private final String name;

    private final long prunedBytes;

    @Nonnull
    private final String transportAddress;

    // ---------------------------------------------------------------------------------------------

    private PruneFileCacheNode(Builder builder) {
        this.cacheCapacity = ApiTypeHelper.requireNonNull(builder.cacheCapacity, this, "cacheCapacity");
        this.host = ApiTypeHelper.requireNonNull(builder.host, this, "host");
        this.ip = ApiTypeHelper.requireNonNull(builder.ip, this, "ip");
        this.name = ApiTypeHelper.requireNonNull(builder.name, this, "name");
        this.prunedBytes = ApiTypeHelper.requireNonNull(builder.prunedBytes, this, "prunedBytes");
        this.transportAddress = ApiTypeHelper.requireNonNull(builder.transportAddress, this, "transportAddress");
    }

    public static PruneFileCacheNode of(Function<PruneFileCacheNode.Builder, ObjectBuilder<PruneFileCacheNode>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - The file cache capacity of the node, in bytes.
     * <p>
     * API name: {@code cache_capacity}
     * </p>
     */
    public final long cacheCapacity() {
        return this.cacheCapacity;
    }

    /**
     * Required - The node host name.
     * <p>
     * API name: {@code host}
     * </p>
     */
    @Nonnull
    public final String host() {
        return this.host;
    }

    /**
     * Required - The node host address.
     * <p>
     * API name: {@code ip}
     * </p>
     */
    @Nonnull
    public final String ip() {
        return this.ip;
    }

    /**
     * Required - The node name.
     * <p>
     * API name: {@code name}
     * </p>
     */
    @Nonnull
    public final String name() {
        return this.name;
    }

    /**
     * Required - The number of bytes pruned on the node.
     * <p>
     * API name: {@code pruned_bytes}
     * </p>
     */
    public final long prunedBytes() {
        return this.prunedBytes;
    }

    /**
     * Required - The node transport address.
     * <p>
     * API name: {@code transport_address}
     * </p>
     */
    @Nonnull
    public final String transportAddress() {
        return this.transportAddress;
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
        generator.writeKey("cache_capacity");
        generator.write(this.cacheCapacity);

        generator.writeKey("host");
        generator.write(this.host);

        generator.writeKey("ip");
        generator.write(this.ip);

        generator.writeKey("name");
        generator.write(this.name);

        generator.writeKey("pruned_bytes");
        generator.write(this.prunedBytes);

        generator.writeKey("transport_address");
        generator.write(this.transportAddress);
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
     * Builder for {@link PruneFileCacheNode}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, PruneFileCacheNode> {
        private Long cacheCapacity;
        private String host;
        private String ip;
        private String name;
        private Long prunedBytes;
        private String transportAddress;

        public Builder() {}

        private Builder(PruneFileCacheNode o) {
            this.cacheCapacity = o.cacheCapacity;
            this.host = o.host;
            this.ip = o.ip;
            this.name = o.name;
            this.prunedBytes = o.prunedBytes;
            this.transportAddress = o.transportAddress;
        }

        private Builder(Builder o) {
            this.cacheCapacity = o.cacheCapacity;
            this.host = o.host;
            this.ip = o.ip;
            this.name = o.name;
            this.prunedBytes = o.prunedBytes;
            this.transportAddress = o.transportAddress;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - The file cache capacity of the node, in bytes.
         * <p>
         * API name: {@code cache_capacity}
         * </p>
         */
        @Nonnull
        public final Builder cacheCapacity(long value) {
            this.cacheCapacity = value;
            return this;
        }

        /**
         * Required - The node host name.
         * <p>
         * API name: {@code host}
         * </p>
         */
        @Nonnull
        public final Builder host(String value) {
            this.host = value;
            return this;
        }

        /**
         * Required - The node host address.
         * <p>
         * API name: {@code ip}
         * </p>
         */
        @Nonnull
        public final Builder ip(String value) {
            this.ip = value;
            return this;
        }

        /**
         * Required - The node name.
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
         * Required - The number of bytes pruned on the node.
         * <p>
         * API name: {@code pruned_bytes}
         * </p>
         */
        @Nonnull
        public final Builder prunedBytes(long value) {
            this.prunedBytes = value;
            return this;
        }

        /**
         * Required - The node transport address.
         * <p>
         * API name: {@code transport_address}
         * </p>
         */
        @Nonnull
        public final Builder transportAddress(String value) {
            this.transportAddress = value;
            return this;
        }

        /**
         * Builds a {@link PruneFileCacheNode}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public PruneFileCacheNode build() {
            _checkSingleUse();

            return new PruneFileCacheNode(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link PruneFileCacheNode}
     */
    public static final JsonpDeserializer<PruneFileCacheNode> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        PruneFileCacheNode::setupPruneFileCacheNodeDeserializer
    );

    protected static void setupPruneFileCacheNodeDeserializer(ObjectDeserializer<PruneFileCacheNode.Builder> op) {
        op.add(Builder::cacheCapacity, JsonpDeserializer.longDeserializer(), "cache_capacity");
        op.add(Builder::host, JsonpDeserializer.stringDeserializer(), "host");
        op.add(Builder::ip, JsonpDeserializer.stringDeserializer(), "ip");
        op.add(Builder::name, JsonpDeserializer.stringDeserializer(), "name");
        op.add(Builder::prunedBytes, JsonpDeserializer.longDeserializer(), "pruned_bytes");
        op.add(Builder::transportAddress, JsonpDeserializer.stringDeserializer(), "transport_address");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Long.hashCode(this.cacheCapacity);
        result = 31 * result + this.host.hashCode();
        result = 31 * result + this.ip.hashCode();
        result = 31 * result + this.name.hashCode();
        result = 31 * result + Long.hashCode(this.prunedBytes);
        result = 31 * result + this.transportAddress.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        PruneFileCacheNode other = (PruneFileCacheNode) o;
        return this.cacheCapacity == other.cacheCapacity
            && this.host.equals(other.host)
            && this.ip.equals(other.ip)
            && this.name.equals(other.name)
            && this.prunedBytes == other.prunedBytes
            && this.transportAddress.equals(other.transportAddress);
    }
}
