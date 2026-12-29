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

import javax.annotation.Generated;
import org.opensearch.client.json.JsonEnum;
import org.opensearch.client.json.JsonpDeserializable;

// typedef: knn.KnnWarmupSkipReason

/**
 * <p>
 * Why a shard's warmup was skipped.
 * </p>
 * <ul>
 * <li><code>warm_tier_index</code>: the shard belongs to a warm-tier index. Loading graphs into native memory is skipped because the data
 * is fetched on demand from remote storage.</li>
 * <li><code>no_off_heap_warmup</code>: no k-NN field uses an engine that creates custom segment files, so there is nothing to load
 * off-heap. Currently this means every field uses the Lucene engine.</li>
 * <li><code>unknown</code>: the reason was not recognized, for example a reason written by a newer node during a rolling upgrade.</li>
 * </ul>
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public enum KnnWarmupSkipReason implements JsonEnum {
    NoOffHeapWarmup("no_off_heap_warmup"),

    Unknown("unknown"),

    WarmTierIndex("warm_tier_index");

    private final String jsonValue;

    KnnWarmupSkipReason(String jsonValue) {
        this.jsonValue = jsonValue;
    }

    public String jsonValue() {
        return this.jsonValue;
    }

    public static final JsonEnum.Deserializer<KnnWarmupSkipReason> _DESERIALIZER = new JsonEnum.Deserializer<>(
        KnnWarmupSkipReason.values()
    );
}
