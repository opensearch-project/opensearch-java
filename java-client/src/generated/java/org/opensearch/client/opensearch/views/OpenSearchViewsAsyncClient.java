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

import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nullable;
import org.opensearch.client.ApiClient;
import org.opensearch.client.opensearch._types.ErrorResponse;
import org.opensearch.client.opensearch._types.OpenSearchException;
import org.opensearch.client.transport.JsonEndpoint;
import org.opensearch.client.transport.OpenSearchTransport;
import org.opensearch.client.transport.TransportOptions;
import org.opensearch.client.transport.endpoints.EndpointWithResponseMapperAttr;
import org.opensearch.client.util.ObjectBuilder;

/**
 * Client for the views namespace.
 */
@Generated("org.opensearch.client.codegen.CodeGenerator")
public class OpenSearchViewsAsyncClient extends ApiClient<OpenSearchTransport, OpenSearchViewsAsyncClient> {
    public OpenSearchViewsAsyncClient(OpenSearchTransport transport) {
        super(transport, null);
    }

    public OpenSearchViewsAsyncClient(OpenSearchTransport transport, @Nullable TransportOptions transportOptions) {
        super(transport, transportOptions);
    }

    @Override
    public OpenSearchViewsAsyncClient withTransportOptions(@Nullable TransportOptions transportOptions) {
        return new OpenSearchViewsAsyncClient(this.transport, transportOptions);
    }

    // ----- Endpoint: views.create

    /**
     * Creates a view.
     */
    public CompletableFuture<CreateViewsResponse> create(CreateViewsRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, CreateViewsRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Creates a view.
     *
     * @param fn a function that initializes a builder to create the {@link CreateViewsRequest}
     */
    public final CompletableFuture<CreateViewsResponse> create(Function<CreateViewsRequest.Builder, ObjectBuilder<CreateViewsRequest>> fn)
        throws IOException, OpenSearchException {
        return create(fn.apply(new CreateViewsRequest.Builder()).build());
    }

    // ----- Endpoint: views.delete

    /**
     * Deletes a view.
     */
    public CompletableFuture<DeleteViewsResponse> delete(DeleteViewsRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, DeleteViewsRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Deletes a view.
     *
     * @param fn a function that initializes a builder to create the {@link DeleteViewsRequest}
     */
    public final CompletableFuture<DeleteViewsResponse> delete(Function<DeleteViewsRequest.Builder, ObjectBuilder<DeleteViewsRequest>> fn)
        throws IOException, OpenSearchException {
        return delete(fn.apply(new DeleteViewsRequest.Builder()).build());
    }

    // ----- Endpoint: views.get

    /**
     * Returns a view by name.
     */
    public CompletableFuture<GetViewsResponse> get(GetViewsRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, GetViewsRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Returns a view by name.
     *
     * @param fn a function that initializes a builder to create the {@link GetViewsRequest}
     */
    public final CompletableFuture<GetViewsResponse> get(Function<GetViewsRequest.Builder, ObjectBuilder<GetViewsRequest>> fn)
        throws IOException, OpenSearchException {
        return get(fn.apply(new GetViewsRequest.Builder()).build());
    }

    // ----- Endpoint: views.list

    /**
     * Returns the names of all views.
     */
    public CompletableFuture<ListResponse> list(ListRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, ListRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Returns the names of all views.
     *
     * @param fn a function that initializes a builder to create the {@link ListRequest}
     */
    public final CompletableFuture<ListResponse> list(Function<ListRequest.Builder, ObjectBuilder<ListRequest>> fn) throws IOException,
        OpenSearchException {
        return list(fn.apply(new ListRequest.Builder()).build());
    }

    /**
     * Returns the names of all views.
     */
    public final CompletableFuture<ListResponse> list() throws IOException, OpenSearchException {
        return list(new ListRequest.Builder().build());
    }

    // ----- Endpoint: views.search

    /**
     * Searches the indexes targeted by a view.
     */
    public <TDocument> CompletableFuture<SearchResponse<TDocument>> search(SearchRequest request, Class<TDocument> tDocumentClass)
        throws IOException, OpenSearchException {
        @SuppressWarnings("unchecked")
        JsonEndpoint<SearchRequest, SearchResponse<TDocument>, ErrorResponse> endpoint = (JsonEndpoint<
            SearchRequest,
            SearchResponse<TDocument>,
            ErrorResponse>) SearchRequest._ENDPOINT;
        endpoint = new EndpointWithResponseMapperAttr<>(
            endpoint,
            "org.opensearch.client:Deserializer:views.search.TDocument",
            getDeserializer(tDocumentClass)
        );

        return this.transport.performRequestAsync(request, endpoint, this.transportOptions);
    }

    /**
     * Searches the indexes targeted by a view.
     *
     * @param fn a function that initializes a builder to create the {@link SearchRequest}
     */
    public final <TDocument> CompletableFuture<SearchResponse<TDocument>> search(
        Function<SearchRequest.Builder, ObjectBuilder<SearchRequest>> fn,
        Class<TDocument> tDocumentClass
    ) throws IOException, OpenSearchException {
        return search(fn.apply(new SearchRequest.Builder()).build(), tDocumentClass);
    }

    // ----- Endpoint: views.update

    /**
     * Updates a view.
     */
    public CompletableFuture<UpdateResponse> update(UpdateRequest request) throws IOException, OpenSearchException {
        return this.transport.performRequestAsync(request, UpdateRequest._ENDPOINT, this.transportOptions);
    }

    /**
     * Updates a view.
     *
     * @param fn a function that initializes a builder to create the {@link UpdateRequest}
     */
    public final CompletableFuture<UpdateResponse> update(Function<UpdateRequest.Builder, ObjectBuilder<UpdateRequest>> fn)
        throws IOException, OpenSearchException {
        return update(fn.apply(new UpdateRequest.Builder()).build());
    }
}
