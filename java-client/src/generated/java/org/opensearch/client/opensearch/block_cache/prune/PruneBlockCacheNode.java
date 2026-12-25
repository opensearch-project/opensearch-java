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

package org.opensearch.client.opensearch.block_cache.prune;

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

// typedef: block_cache.prune.PruneBlockCacheNode

@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class PruneBlockCacheNode implements PlainJsonSerializable, ToCopyableBuilder<PruneBlockCacheNode.Builder, PruneBlockCacheNode> {

    private final boolean cleared;

    @Nonnull
    private final String host;

    @Nonnull
    private final String ip;

    @Nonnull
    private final String name;

    @Nonnull
    private final String transportAddress;

    // ---------------------------------------------------------------------------------------------

    private PruneBlockCacheNode(Builder builder) {
        this.cleared = ApiTypeHelper.requireNonNull(builder.cleared, this, "cleared");
        this.host = ApiTypeHelper.requireNonNull(builder.host, this, "host");
        this.ip = ApiTypeHelper.requireNonNull(builder.ip, this, "ip");
        this.name = ApiTypeHelper.requireNonNull(builder.name, this, "name");
        this.transportAddress = ApiTypeHelper.requireNonNull(builder.transportAddress, this, "transportAddress");
    }

    public static PruneBlockCacheNode of(Function<PruneBlockCacheNode.Builder, ObjectBuilder<PruneBlockCacheNode>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - Whether registered block caches were cleared on the node.
     * <p>
     * API name: {@code cleared}
     * </p>
     */
    public final boolean cleared() {
        return this.cleared;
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
        generator.writeKey("cleared");
        generator.write(this.cleared);

        generator.writeKey("host");
        generator.write(this.host);

        generator.writeKey("ip");
        generator.write(this.ip);

        generator.writeKey("name");
        generator.write(this.name);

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
     * Builder for {@link PruneBlockCacheNode}.
     */
    public static class Builder extends ObjectBuilderBase implements CopyableBuilder<Builder, PruneBlockCacheNode> {
        private Boolean cleared;
        private String host;
        private String ip;
        private String name;
        private String transportAddress;

        public Builder() {}

        private Builder(PruneBlockCacheNode o) {
            this.cleared = o.cleared;
            this.host = o.host;
            this.ip = o.ip;
            this.name = o.name;
            this.transportAddress = o.transportAddress;
        }

        private Builder(Builder o) {
            this.cleared = o.cleared;
            this.host = o.host;
            this.ip = o.ip;
            this.name = o.name;
            this.transportAddress = o.transportAddress;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        /**
         * Required - Whether registered block caches were cleared on the node.
         * <p>
         * API name: {@code cleared}
         * </p>
         */
        @Nonnull
        public final Builder cleared(boolean value) {
            this.cleared = value;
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
         * Builds a {@link PruneBlockCacheNode}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public PruneBlockCacheNode build() {
            _checkSingleUse();

            return new PruneBlockCacheNode(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link PruneBlockCacheNode}
     */
    public static final JsonpDeserializer<PruneBlockCacheNode> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        PruneBlockCacheNode::setupPruneBlockCacheNodeDeserializer
    );

    protected static void setupPruneBlockCacheNodeDeserializer(ObjectDeserializer<PruneBlockCacheNode.Builder> op) {
        op.add(Builder::cleared, JsonpDeserializer.booleanDeserializer(), "cleared");
        op.add(Builder::host, JsonpDeserializer.stringDeserializer(), "host");
        op.add(Builder::ip, JsonpDeserializer.stringDeserializer(), "ip");
        op.add(Builder::name, JsonpDeserializer.stringDeserializer(), "name");
        op.add(Builder::transportAddress, JsonpDeserializer.stringDeserializer(), "transport_address");
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + Boolean.hashCode(this.cleared);
        result = 31 * result + this.host.hashCode();
        result = 31 * result + this.ip.hashCode();
        result = 31 * result + this.name.hashCode();
        result = 31 * result + this.transportAddress.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        PruneBlockCacheNode other = (PruneBlockCacheNode) o;
        return this.cleared == other.cleared
            && this.host.equals(other.host)
            && this.ip.equals(other.ip)
            && this.name.equals(other.name)
            && this.transportAddress.equals(other.transportAddress);
    }
}
