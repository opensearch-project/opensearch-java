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

import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nullable;
import org.opensearch.client.ApiClient;
import org.opensearch.client.opensearch._types.OpenSearchException;
import org.opensearch.client.transport.OpenSearchTransport;
import org.opensearch.client.transport.TransportOptions;
import org.opensearch.client.util.ObjectBuilder;

/**
 * Client for the rules namespace.
 */
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class OpenSearchRulesAsyncClient extends ApiClient<OpenSearchTransport, OpenSearchRulesAsyncClient> {
    public OpenSearchRulesAsyncClient(OpenSearchTransport transport) {
        super(transport, null);
    }

    public OpenSearchRulesAsyncClient(OpenSearchTransport transport, @Nullable TransportOptions transportOptions) {
        super(transport, transportOptions);
    }

    @Override
    public OpenSearchRulesAsyncClient withTransportOptions(@Nullable TransportOptions transportOptions) {
        return new OpenSearchRulesAsyncClient(this.transport, transportOptions);
    }

    // ----- Endpoint: rules.create

    /**
     * Creates an automatic tagging rule for a feature type.
     */
    public CompletableFuture<CreateRulesResponse> create(CreateRulesRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, CreateRulesRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Creates an automatic tagging rule for a feature type.
     *
     * @param fn a function that initializes a builder to create the {@link CreateRulesRequest}
     */
    public final CompletableFuture<CreateRulesResponse> create(Function<CreateRulesRequest.Builder, ObjectBuilder<CreateRulesRequest>> fn)
        throws IOException, OpenSearchException {
        return create(fn.apply(new CreateRulesRequest.Builder()).build());
    }

    // ----- Endpoint: rules.delete

    /**
     * Deletes an automatic tagging rule.
     */
    public CompletableFuture<DeleteRulesResponse> delete(DeleteRulesRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, DeleteRulesRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Deletes an automatic tagging rule.
     *
     * @param fn a function that initializes a builder to create the {@link DeleteRulesRequest}
     */
    public final CompletableFuture<DeleteRulesResponse> delete(Function<DeleteRulesRequest.Builder, ObjectBuilder<DeleteRulesRequest>> fn)
        throws IOException, OpenSearchException {
        return delete(fn.apply(new DeleteRulesRequest.Builder()).build());
    }

    // ----- Endpoint: rules.get

    /**
     * Returns a rule by ID.
     */
    public CompletableFuture<GetRulesResponse> get(GetRulesRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, GetRulesRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Returns a rule by ID.
     *
     * @param fn a function that initializes a builder to create the {@link GetRulesRequest}
     */
    public final CompletableFuture<GetRulesResponse> get(Function<GetRulesRequest.Builder, ObjectBuilder<GetRulesRequest>> fn)
        throws IOException, OpenSearchException {
        return get(fn.apply(new GetRulesRequest.Builder()).build());
    }

    // ----- Endpoint: rules.list

    /**
     * Returns rules for a feature type, optionally filtered by registered rule attributes.
     */
    public CompletableFuture<ListResponse> list(ListRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, ListRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Returns rules for a feature type, optionally filtered by registered rule attributes.
     *
     * @param fn a function that initializes a builder to create the {@link ListRequest}
     */
    public final CompletableFuture<ListResponse> list(Function<ListRequest.Builder, ObjectBuilder<ListRequest>> fn) throws IOException,
        OpenSearchException {
        return list(fn.apply(new ListRequest.Builder()).build());
    }

    // ----- Endpoint: rules.update

    /**
     * Updates an automatic tagging rule.
     */
    public CompletableFuture<UpdateResponse> update(UpdateRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, UpdateRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Updates an automatic tagging rule.
     *
     * @param fn a function that initializes a builder to create the {@link UpdateRequest}
     */
    public final CompletableFuture<UpdateResponse> update(Function<UpdateRequest.Builder, ObjectBuilder<UpdateRequest>> fn)
        throws IOException, OpenSearchException {
        return update(fn.apply(new UpdateRequest.Builder()).build());
    }
}
