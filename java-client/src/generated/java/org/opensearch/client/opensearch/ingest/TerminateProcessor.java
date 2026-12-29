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

package org.opensearch.client.opensearch.ingest;

import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: ingest.TerminateProcessor

/**
 * Ends the pipeline that it runs in: the processors that follow it in that pipeline are skipped, and the document is indexed as if the
 * pipeline had finished. Unlike <code>drop</code>, the document is not discarded, and unlike <code>fail</code>, this is not an error. A
 * pipeline that called this one with the <code>pipeline</code> processor carries on, and the <code>final_pipeline</code> of the index still
 * runs. Inside a <code>foreach</code> processor, the loop still finishes all its iterations before the pipeline ends.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class TerminateProcessor extends ProcessorBase
    implements
        ProcessorVariant,
        ToCopyableBuilder<TerminateProcessor.Builder, TerminateProcessor> {

    // ---------------------------------------------------------------------------------------------

    private TerminateProcessor(Builder builder) {
        super(builder);
    }

    public static TerminateProcessor of(Function<TerminateProcessor.Builder, ObjectBuilder<TerminateProcessor>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * {@link Processor} variant kind.
     */
    @Override
    public Processor.Kind _processorKind() {
        return Processor.Kind.Terminate;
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
     * Builder for {@link TerminateProcessor}.
     */
    public static class Builder extends ProcessorBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, TerminateProcessor> {

        public Builder() {}

        private Builder(TerminateProcessor o) {
            super(o);
        }

        private Builder(Builder o) {
            super(o);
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
         * Builds a {@link TerminateProcessor}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public TerminateProcessor build() {
            _checkSingleUse();

            return new TerminateProcessor(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link TerminateProcessor}
     */
    public static final JsonpDeserializer<TerminateProcessor> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        TerminateProcessor::setupTerminateProcessorDeserializer
    );

    protected static void setupTerminateProcessorDeserializer(ObjectDeserializer<TerminateProcessor.Builder> op) {
        setupProcessorBaseDeserializer(op);
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        return true;
    }
}
