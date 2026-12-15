/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.transport.httpclient5;

import jakarta.json.JsonException;
import jakarta.json.stream.JsonGenerator;
import jakarta.json.stream.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.lang.reflect.UndeclaredThrowableException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.zip.GZIPOutputStream;
import javax.annotation.Nullable;
import javax.net.ssl.SSLHandshakeException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.hc.client5.http.ConnectTimeoutException;
import org.apache.hc.client5.http.auth.AuthCache;
import org.apache.hc.client5.http.auth.AuthScheme;
import org.apache.hc.client5.http.auth.AuthScope;
import org.apache.hc.client5.http.auth.Credentials;
import org.apache.hc.client5.http.auth.CredentialsProvider;
import org.apache.hc.client5.http.classic.methods.HttpHead;
import org.apache.hc.client5.http.classic.methods.HttpUriRequestBase;
import org.apache.hc.client5.http.impl.async.CloseableHttpAsyncClient;
import org.apache.hc.client5.http.impl.auth.BasicAuthCache;
import org.apache.hc.client5.http.impl.auth.BasicScheme;
import org.apache.hc.client5.http.protocol.HttpClientContext;
import org.apache.hc.core5.concurrent.FutureCallback;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ConnectionClosedException;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.HttpHost;
import org.apache.hc.core5.http.HttpRequest;
import org.apache.hc.core5.http.HttpResponse;
import org.apache.hc.core5.http.HttpStatus;
import org.apache.hc.core5.http.Message;
import org.apache.hc.core5.http.io.entity.BufferedHttpEntity;
import org.apache.hc.core5.http.io.entity.ByteArrayEntity;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.HttpEntityWrapper;
import org.apache.hc.core5.http.message.BasicClassicHttpResponse;
import org.apache.hc.core5.http.message.BasicHeader;
import org.apache.hc.core5.http.message.RequestLine;
import org.apache.hc.core5.http.message.StatusLine;
import org.apache.hc.core5.http.nio.AsyncRequestProducer;
import org.apache.hc.core5.http.nio.AsyncResponseConsumer;
import org.apache.hc.core5.net.URIBuilder;
import org.apache.hc.core5.reactive.ReactiveResponseConsumer;
import org.apache.hc.core5.util.Args;
import org.opensearch.client.http.ReactiveHttpUriRequestProducer;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.NdJsonpSerializable;
import org.opensearch.client.opensearch._types.ErrorCause;
import org.opensearch.client.opensearch._types.ErrorResponse;
import org.opensearch.client.opensearch._types.OpenSearchException;
import org.opensearch.client.opensearch.generic.OpenSearchClientException;
import org.opensearch.client.transport.Endpoint;
import org.opensearch.client.transport.GenericEndpoint;
import org.opensearch.client.transport.GenericSerializable;
import org.opensearch.client.transport.JsonEndpoint;
import org.opensearch.client.transport.OpenSearchStreamingTransport;
import org.opensearch.client.transport.StreamingEndpoint;
import org.opensearch.client.transport.TransportException;
import org.opensearch.client.transport.TransportOptions;
import org.opensearch.client.transport.endpoints.BooleanEndpoint;
import org.opensearch.client.transport.endpoints.BooleanResponse;
import org.opensearch.client.transport.httpclient5.internal.HttpUriRequestProducer;
import org.opensearch.client.transport.httpclient5.internal.Node;
import org.opensearch.client.transport.httpclient5.internal.NodeSelector;
import org.opensearch.client.transport.httpclient5.internal.NodeState;
import org.opensearch.client.transport.internal.ByteBufferInputStream;
import org.opensearch.client.util.MissingRequiredPropertyException;
import org.opensearch.client.util.NoCopyByteArrayOutputStream;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.MonoSink;

/**
 * Apache HttpClient 5 based client transport.
 */
public class ApacheHttpClient5Transport implements OpenSearchStreamingTransport {
    private static final Log logger = LogFactory.getLog(ApacheHttpClient5Transport.class);
    static final ContentType JsonContentType = ContentType.APPLICATION_JSON;

    private final JsonpMapper mapper;
    private final CloseableHttpAsyncClient client;
    private final ApacheHttpClient5Options transportOptions;
    private final ConcurrentMap<HttpHost, DeadHostState> denylist = new ConcurrentHashMap<>();
    private final AtomicInteger lastNodeIndex = new AtomicInteger(0);
    private volatile NodeTuple<List<Node>> nodeTuple;
    private final NodeSelector nodeSelector;
    private final WarningsHandler warningsHandler;
    private final FailureListener failureListener;
    private final boolean compressionEnabled;
    private final boolean chunkedEnabled;
    private final String pathPrefix;
    private final List<Header> defaultHeaders;

    public ApacheHttpClient5Transport(
        final CloseableHttpAsyncClient client,
        final Header[] defaultHeaders,
        final List<Node> nodes,
        final JsonpMapper mapper,
        @Nullable TransportOptions options,
        final String pathPrefix,
        final FailureListener failureListener,
        final NodeSelector nodeSelector,
        final boolean strictDeprecationMode,
        final boolean compressionEnabled,
        final boolean chunkedEnabled
    ) {
        this.mapper = mapper;
        this.client = client;
        this.defaultHeaders = Collections.unmodifiableList(Arrays.asList(defaultHeaders));
        this.pathPrefix = pathPrefix;
        this.transportOptions = (options == null) ? ApacheHttpClient5Options.initialOptions() : ApacheHttpClient5Options.of(options);
        this.warningsHandler = strictDeprecationMode ? WarningsHandler.STRICT : WarningsHandler.PERMISSIVE;
        this.nodeSelector = (nodeSelector == null) ? NodeSelector.ANY : nodeSelector;
        this.failureListener = (failureListener == null) ? new FailureListener() : failureListener;
        this.chunkedEnabled = chunkedEnabled;
        this.compressionEnabled = compressionEnabled;
        setNodes(nodes);
    }

    @Override
    public <RequestT, ResponseT, ErrorT> ResponseT performRequest(
        RequestT request,
        Endpoint<RequestT, ResponseT, ErrorT> endpoint,
        @Nullable TransportOptions options
    ) throws IOException {
        // keep a reference so the request can be cancelled if this thread is interrupted
        final CompletableFuture<ResponseT> future = performRequestAsync(request, endpoint, options);
        try {
            return future.get();
        } catch (final InterruptedException ex) {
            // the caller gave up (e.g. app timeout): stop the request instead of letting it run and retry in the background
            future.cancel(true);
            // throwing InterruptedException clears the flag, so restore it for code further up the stack
            Thread.currentThread().interrupt();
            throw new RuntimeException("thread waiting for the response was interrupted", ex);
        } catch (final Exception ex) {
            Exception cause = extractAndWrapCause(ex);
            if (cause instanceof IOException) {
                throw (IOException) cause;
            }
            if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            }
            throw new IllegalStateException("unexpected exception type: must be either RuntimeException or IOException", cause);
        }
    }

    @Override
    public <RequestT, ResponseT, ErrorT> CompletableFuture<ResponseT> performRequestAsync(
        RequestT request,
        Endpoint<RequestT, ResponseT, ErrorT> endpoint,
        @Nullable TransportOptions options
    ) {

        final ApacheHttpClient5Options requestOptions = (options == null) ? transportOptions : ApacheHttpClient5Options.of(options);
        final RequestFuture<Response> future = new RequestFuture<>();
        final HttpUriRequestBase clientReq = prepareLowLevelRequest(request, endpoint, requestOptions);
        final WarningsHandler warningsHandler = (requestOptions.getWarningsHandler() == null)
            ? this.warningsHandler
            : requestOptions.getWarningsHandler();

        try {
            performRequestAsync(nextNodes(), requestOptions, clientReq, warningsHandler, future);
        } catch (final IOException ex) {
            future.completeExceptionally(ex);
        }

        // result is what the caller gets. it's derived from future, so cancelling it does NOT reach future on its own
        final CompletableFuture<ResponseT> result = future.thenApply(r -> {
            try {
                return (ResponseT) prepareResponse(r, endpoint);
            } catch (final IOException ex) {
                throw new CompletionException(ex);
            }
        });
        // cancelling the returned future must cancel the request itself, otherwise it keeps retrying in the background
        result.whenComplete((response, throwable) -> {
            // only a caller cancel needs forwarding; on normal success/failure future is already done
            if (result.isCancelled()) {
                // RequestFuture.cancel also aborts the in-flight HC5 attempt
                future.cancel(true);
            }
        });
        return result;
    }

    @Override
    public <RequestT extends Publisher<?>, ResponseT extends Publisher<?>, ErrorT> ResponseT stream(
        RequestT request,
        StreamingEndpoint<RequestT, ResponseT, ErrorT> endpoint,
        @Nullable TransportOptions options
    ) throws IOException {
        final ApacheHttpClient5Options requestOptions = getRequestOptions(request, endpoint, options);

        final WarningsHandler warningsHandler = (requestOptions.getWarningsHandler() == null)
            ? this.warningsHandler
            : requestOptions.getWarningsHandler();

        StreamingRequest<ByteBuffer> clientReq = prepareLowLevelStreamingRequest(request, endpoint, requestOptions);
        final StreamingResponse<ByteBuffer> response = streamRequest(clientReq, requestOptions, warningsHandler);
        return getHighLevelStreamingResponse(response, endpoint);
    }

    @Override
    public JsonpMapper jsonpMapper() {
        return mapper;
    }

    @Override
    public TransportOptions options() {
        return transportOptions;
    }

    @Override
    public void close() throws IOException {
        client.close();
    }

    private <RequestT> ApacheHttpClient5Options getRequestOptions(
        RequestT request,
        Endpoint<RequestT, ?, ?> endpoint,
        TransportOptions options
    ) {
        ApacheHttpClient5Options requestOptions = (options == null) ? transportOptions : ApacheHttpClient5Options.of(options);

        final Map<String, String> endpointHeaders = endpoint.headers(request);
        if (endpointHeaders.isEmpty() == true) {
            return requestOptions;
        } else if (requestOptions == null) {
            requestOptions = ApacheHttpClient5Options.DEFAULT;
        }

        // Headers of the options take precedence over the headers of the endpoint
        final ApacheHttpClient5Options.Builder restOptionsBuilder = requestOptions.toBuilder();
        final Collection<Map.Entry<String, String>> headers = requestOptions.headers();
        endpointHeaders.forEach((name, value) -> {
            if (headers.stream().noneMatch(h -> h.getKey().equalsIgnoreCase(name))) {
                restOptionsBuilder.addHeader(name, value);
            }
        });

        return restOptionsBuilder.build();
    }

    /**
     * Sends a streaming request to the OpenSearch cluster that the client points to and returns streaming response. <strong>This is an experimental API</strong>.
     * @param request streaming request
     * @return streaming response
     * @throws IOException IOException
     */
    private StreamingResponse<ByteBuffer> streamRequest(
        StreamingRequest<ByteBuffer> request,
        final ApacheHttpClient5Options options,
        final WarningsHandler warningsHandler
    ) throws IOException {
        final URI uri = buildUri(pathPrefix, request.getEndpoint(), request.getParameters());
        final HttpUriRequestBase clientReq = new HttpUriRequestBase(request.getMethod(), uri);
        setHeaders(clientReq, options.headers());
        if (options.getRequestConfig() != null) {
            clientReq.setConfig(options.getRequestConfig());
        }

        final StreamingResponse<ByteBuffer> response = new StreamingResponse<>(
            new RequestLine(clientReq),
            streamRequest(nextNodes(), options, clientReq, request.getBody(), warningsHandler)
        );

        return response;
    }

    private Publisher<Message<HttpResponse, Publisher<ByteBuffer>>> streamRequest(
        final NodeTuple<Iterator<Node>> nodeTuple,
        final ApacheHttpClient5Options options,
        final HttpUriRequestBase request,
        final Publisher<ByteBuffer> requestBodyPublisher,
        final WarningsHandler warningsHandler
    ) throws IOException {
        final Node node = nodeTuple.nodes.next();

        final Mono<Message<HttpResponse, Publisher<ByteBuffer>>> publisher = Mono.create(emitter -> {
            final RequestContext<Void> context = createContextForNextAttempt(
                options,
                request,
                node,
                nodeTuple.authCache,
                requestBodyPublisher,
                emitter
            );
            final Future<Void> future = client.execute(context.requestProducer(), context.asyncResponseConsumer(), context.context(), null);

            if (future instanceof org.apache.hc.core5.concurrent.Cancellable) {
                request.setDependency((org.apache.hc.core5.concurrent.Cancellable) future);
            }
        });

        return publisher.flatMap(message -> {
            try {
                final ResponseOrResponseException responseOrResponseException = convertResponse(request, node, message, warningsHandler);
                if (responseOrResponseException.responseException == null) {
                    return Mono.just(
                        new Message<>(message.getHead(), Flux.from(message.getBody()).flatMapSequential(b -> Flux.fromIterable(frame(b))))
                    );
                } else {
                    if (nodeTuple.nodes.hasNext()) {
                        return Mono.from(streamRequest(nodeTuple, options, request, requestBodyPublisher, warningsHandler));
                    } else {
                        return Mono.error(responseOrResponseException.responseException);
                    }
                }
            } catch (final Exception ex) {
                return Mono.error(ex);
            }
        });
    }

    /**
     * Frame the {@link ByteBuffer} into individual chunks that are separated by '\r\n' sequence.
     * @param b {@link ByteBuffer} to split
     * @return individual chunks
     */
    private static Collection<ByteBuffer> frame(ByteBuffer b) {
        final Collection<ByteBuffer> buffers = new ArrayList<>();

        int position = b.position();
        while (b.hasRemaining()) {
            // Skip the chunk separator when it comes right at the beginning
            if (b.get() == '\r' && b.hasRemaining() && b.position() > 1) {
                if (b.get() == '\n') {
                    final byte[] chunk = new byte[b.position() - position];

                    b.position(position);
                    b.get(chunk);

                    // Do not copy the '\r\n' sequence
                    buffers.add(ByteBuffer.wrap(chunk, 0, chunk.length - 2));
                    position = b.position();
                }
            }
        }

        if (buffers.isEmpty()) {
            return Collections.singleton(b);
        }

        // Copy last chunk
        if (position != b.position()) {
            final byte[] chunk = new byte[b.position() - position];

            b.position(position);
            b.get(chunk);

            buffers.add(ByteBuffer.wrap(chunk, 0, chunk.length));
        }

        return buffers;
    }

    private void performRequestAsync(
        final NodeTuple<Iterator<Node>> nodeTuple,
        final ApacheHttpClient5Options options,
        final HttpUriRequestBase request,
        final WarningsHandler warningsHandler,
        final RequestFuture<Response> listener
    ) {
        // every attempt comes through here. once the request is done (or cancelled), don't try another node
        if (listener.isDone()) {
            return;
        }
        final RequestContext<ClassicHttpResponse> context = createContextForNextAttempt(
            options,
            request,
            nodeTuple.nodes.next(),
            nodeTuple.authCache
        );
        Future<ClassicHttpResponse> future = client.execute(
            context.requestProducer(),
            context.asyncResponseConsumer(),
            context.context(),
            new FutureCallback<ClassicHttpResponse>() {
                @Override
                public void completed(ClassicHttpResponse httpResponse) {
                    try {
                        ResponseOrResponseException responseOrResponseException = convertResponse(
                            request,
                            context.node(),
                            httpResponse,
                            warningsHandler
                        );
                        if (responseOrResponseException.responseException == null) {
                            listener.complete(responseOrResponseException.response);
                        } else {
                            if (nodeTuple.nodes.hasNext()) {
                                performRequestAsync(nodeTuple, options, request, warningsHandler, listener);
                            } else {
                                listener.completeExceptionally(responseOrResponseException.responseException);
                            }
                        }
                    } catch (Exception e) {
                        listener.completeExceptionally(e);
                    }
                }

                @Override
                public void failed(Exception failure) {
                    try {
                        onFailure(context.node());
                        if (nodeTuple.nodes.hasNext()) {
                            performRequestAsync(nodeTuple, options, request, warningsHandler, listener);
                        } else {
                            listener.completeExceptionally(failure);
                        }
                    } catch (Exception e) {
                        listener.completeExceptionally(e);
                    }
                }

                @Override
                public void cancelled() {
                    listener.completeExceptionally(new CancellationException("request was cancelled"));
                }
            }
        );

        // register this attempt so a cancel can abort it; done after execute() because the future only exists now
        listener.setCurrentAttempt(future);
        if (future instanceof org.apache.hc.core5.concurrent.Cancellable) {
            request.setDependency((org.apache.hc.core5.concurrent.Cancellable) future);
        }
    }

    /**
     * Replaces the nodes with which the client communicates, without rebuilding the transport.
     *
     * @param nodes the new nodes to communicate with
     * @throws IllegalArgumentException if {@code nodes} is {@code null} or empty
     * @throws NullPointerException if {@code nodes} contains a {@code null} element
     */
    public void setNodes(Collection<Node> nodes) {
        if (nodes == null || nodes.isEmpty()) {
            throw new IllegalArgumentException("nodes must not be null or empty");
        }
        AuthCache authCache = new BasicAuthCache();

        Map<HttpHost, Node> nodesByHost = new LinkedHashMap<>();
        for (Node node : nodes) {
            Objects.requireNonNull(node, "node cannot be null");
            // TODO should we throw an IAE if we have two nodes with the same host?
            nodesByHost.put(node.getHost(), node);
            authCache.put(node.getHost(), new BasicScheme());
        }
        this.nodeTuple = new NodeTuple<>(Collections.unmodifiableList(new ArrayList<>(nodesByHost.values())), authCache);
        this.denylist.clear();
    }

    private ResponseOrResponseException convertResponse(
        final HttpUriRequestBase request,
        final Node node,
        final ClassicHttpResponse httpResponse,
        final WarningsHandler warningsHandler
    ) throws IOException {
        int statusCode = httpResponse.getCode();

        Response response = new Response(new RequestLine(request), node.getHost(), httpResponse);
        Set<Integer> ignoreErrorCodes = getIgnoreErrorCodes("400,401,403,404,405", request.getMethod());
        if (isSuccessfulResponse(statusCode) || ignoreErrorCodes.contains(response.getStatusLine().getStatusCode())) {
            onResponse(node);
            if (warningsHandler.warningsShouldFailRequest(response.getWarnings())) {
                throw new WarningFailureException(response);
            }
            return new ResponseOrResponseException(response);
        }
        ResponseException responseException = new ResponseException(response);
        if (isRetryStatus(statusCode)) {
            // mark host dead and retry against next one
            onFailure(node);
            return new ResponseOrResponseException(responseException);
        }
        // mark host alive and don't retry, as the error should be a request problem
        onResponse(node);
        throw responseException;
    }

    private ResponseOrResponseException convertResponse(
        HttpUriRequestBase request,
        Node node,
        Message<HttpResponse, Publisher<ByteBuffer>> message,
        final WarningsHandler warningsHandler
    ) throws IOException {

        // Streaming Response could accumulate a lot of data so we may not be able to fully consume it.
        final ClassicHttpResponse httpResponse = new BasicClassicHttpResponse(
            message.getHead().getCode(),
            message.getHead().getReasonPhrase()
        );
        final Response response = new Response(new RequestLine(request), node.getHost(), httpResponse);
        int statusCode = httpResponse.getCode();

        Set<Integer> ignoreErrorCodes = getIgnoreErrorCodes("400,401,403,404,405", request.getMethod());
        if (isSuccessfulResponse(statusCode) || ignoreErrorCodes.contains(response.getStatusLine().getStatusCode())) {
            onResponse(node);
            if (warningsHandler.warningsShouldFailRequest(response.getWarnings())) {
                throw new WarningFailureException(response);
            }
            return new ResponseOrResponseException(response);
        }
        ResponseException responseException = new ResponseException(response);
        if (isRetryStatus(statusCode)) {
            // mark host dead and retry against next one
            onFailure(node);
            return new ResponseOrResponseException(responseException);
        }
        // mark host alive and don't retry, as the error should be a request problem
        onResponse(node);
        throw responseException;
    }

    private static Set<Integer> getIgnoreErrorCodes(String ignoreString, String requestMethod) {
        Set<Integer> ignoreErrorCodes;
        if (ignoreString == null) {
            if (HttpHead.METHOD_NAME.equals(requestMethod)) {
                // 404 never causes error if returned for a HEAD request
                ignoreErrorCodes = Collections.singleton(404);
            } else {
                ignoreErrorCodes = Collections.emptySet();
            }
        } else {
            String[] ignoresArray = ignoreString.split(",");
            ignoreErrorCodes = new HashSet<>();
            if (HttpHead.METHOD_NAME.equals(requestMethod)) {
                // 404 never causes error if returned for a HEAD request
                ignoreErrorCodes.add(404);
            }
            for (String ignoreCode : ignoresArray) {
                try {
                    ignoreErrorCodes.add(Integer.valueOf(ignoreCode));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("ignore value should be a number, found [" + ignoreString + "] instead", e);
                }
            }
        }
        return ignoreErrorCodes;
    }

    private static boolean isSuccessfulResponse(int statusCode) {
        return statusCode < 300;
    }

    private static boolean isRetryStatus(int statusCode) {
        switch (statusCode) {
            case 502:
            case 503:
            case 504:
                return true;
        }
        return false;
    }

    /**
     * Returns a non-empty {@link Iterator} of nodes to be used for a request
     * that match the {@link NodeSelector}.
     * <p>
     * If there are no living nodes that match the {@link NodeSelector}
     * this will return the dead node that matches the {@link NodeSelector}
     * that is closest to being revived.
     * @throws IOException if no nodes are available
     */
    private NodeTuple<Iterator<Node>> nextNodes() throws IOException {
        NodeTuple<List<Node>> nodeTuple = this.nodeTuple;
        Iterable<Node> hosts = selectNodes(nodeTuple, denylist, lastNodeIndex, nodeSelector);
        return new NodeTuple<>(hosts.iterator(), nodeTuple.authCache);
    }

    /**
     * Select nodes to try and sorts them so that the first one will be tried initially, then the following ones
     * if the previous attempt failed and so on. Package private for testing.
     */
    static Iterable<Node> selectNodes(
        NodeTuple<List<Node>> nodeTuple,
        Map<HttpHost, DeadHostState> denylist,
        AtomicInteger lastNodeIndex,
        NodeSelector nodeSelector
    ) throws IOException {
        /*
         * Sort the nodes into living and dead lists.
         */
        List<Node> livingNodes = new ArrayList<>(Math.max(0, nodeTuple.nodes.size() - denylist.size()));
        List<DeadNode> deadNodes = new ArrayList<>(denylist.size());
        for (Node node : nodeTuple.nodes) {
            DeadHostState deadness = denylist.get(node.getHost());
            if (deadness == null || deadness.shallBeRetried()) {
                livingNodes.add(node);
            } else {
                deadNodes.add(new DeadNode(node, deadness));
            }
        }

        if (false == livingNodes.isEmpty()) {
            /*
             * Normal state: there is at least one living node. If the
             * selector is ok with any over the living nodes then use them
             * for the request.
             */
            List<Node> selectedLivingNodes = new ArrayList<>(livingNodes);
            nodeSelector.select(selectedLivingNodes);
            if (false == selectedLivingNodes.isEmpty()) {
                /*
                 * Rotate the list using a global counter as the distance so subsequent
                 * requests will try the nodes in a different order.
                 */
                Collections.rotate(selectedLivingNodes, lastNodeIndex.getAndIncrement());
                return selectedLivingNodes;
            }
        }

        /*
         * Last resort: there are no good nodes to use, either because
         * the selector rejected all the living nodes or because there aren't
         * any living ones. Either way, we want to revive a single dead node
         * that the NodeSelectors are OK with. We do this by passing the dead
         * nodes through the NodeSelector so it can have its say in which nodes
         * are ok. If the selector is ok with any of the nodes then we will take
         * the one in the list that has the lowest revival time and try it.
         */
        if (false == deadNodes.isEmpty()) {
            final List<DeadNode> selectedDeadNodes = new ArrayList<>(deadNodes);
            /*
             * We'd like NodeSelectors to remove items directly from deadNodes
             * so we can find the minimum after it is filtered without having
             * to compare many things. This saves us a sort on the unfiltered
             * list.
             */
            nodeSelector.select(() -> new DeadNodeIteratorAdapter(selectedDeadNodes.iterator()));
            if (false == selectedDeadNodes.isEmpty()) {
                return Collections.singletonList(Collections.min(selectedDeadNodes).node);
            }
        }
        throw new IOException(
            "NodeSelector [" + nodeSelector + "] rejected all nodes, " + "living " + livingNodes + " and dead " + deadNodes
        );
    }

    /**
     * Called after each failed attempt.
     * Receives as an argument the host that was used for the failed attempt.
     */
    private void onFailure(Node node) {
        while (true) {
            DeadHostState previousDeadHostState = denylist.putIfAbsent(
                node.getHost(),
                new DeadHostState(DeadHostState.DEFAULT_TIME_SUPPLIER)
            );
            if (previousDeadHostState == null) {
                if (logger.isDebugEnabled()) {
                    logger.debug("added [" + node + "] to denylist");
                }
                break;
            }
            if (denylist.replace(node.getHost(), previousDeadHostState, new DeadHostState(previousDeadHostState))) {
                if (logger.isDebugEnabled()) {
                    logger.debug("updated [" + node + "] already in denylist");
                }
                break;
            }
        }
        failureListener.onFailure(node);
    }

    private RequestContext<ClassicHttpResponse> createContextForNextAttempt(
        final ApacheHttpClient5Options options,
        final HttpUriRequestBase request,
        final Node node,
        final AuthCache authCache
    ) {
        request.reset();
        return new AsyncRequestContext(options, request, node, authCache);
    }

    private RequestContext<Void> createContextForNextAttempt(
        final ApacheHttpClient5Options options,
        final HttpUriRequestBase request,
        final Node node,
        final AuthCache authCache,
        final Publisher<ByteBuffer> requestBodyPublisher,
        final MonoSink<Message<HttpResponse, Publisher<ByteBuffer>>> emitter
    ) {
        request.reset();
        return new ReactiveRequestContext(options, request, node, authCache, requestBodyPublisher, emitter);
    }

    private <ResponseT, ErrorT> ResponseT prepareResponse(Response clientResp, Endpoint<?, ResponseT, ErrorT> endpoint) throws IOException {

        try {
            int statusCode = clientResp.getStatusLine().getStatusCode();
            if (statusCode == HttpStatus.SC_FORBIDDEN) {
                throw new TransportException("Forbidden access", new ResponseException(clientResp));
            } else if (statusCode == HttpStatus.SC_UNAUTHORIZED) {
                throw new TransportException("Unauthorized access", new ResponseException(clientResp));
            } else if (endpoint.isError(statusCode)) {
                HttpEntity entity = clientResp.getEntity();
                if (entity == null) {
                    throw new TransportException("Expecting a response body, but none was sent", new ResponseException(clientResp));
                }

                if (endpoint instanceof GenericEndpoint) {
                    @SuppressWarnings("unchecked")
                    final GenericEndpoint<?, ResponseT> rawEndpoint = (GenericEndpoint<?, ResponseT>) endpoint;

                    final RequestLine requestLine = clientResp.getRequestLine();
                    final StatusLine statusLine = clientResp.getStatusLine();

                    // We may have to replay it.
                    entity = new BufferedHttpEntity(entity);

                    try (InputStream content = entity.getContent()) {
                        final ResponseT error = rawEndpoint.responseDeserializer(
                            requestLine.getUri(),
                            requestLine.getMethod(),
                            requestLine.getProtocolVersion().format(),
                            statusLine.getStatusCode(),
                            statusLine.getReasonPhrase(),
                            Arrays.stream(clientResp.getHeaders())
                                .map(h -> new AbstractMap.SimpleEntry<String, String>(h.getName(), h.getValue()))
                                .collect(Collectors.toList()),
                            entity.getContentType(),
                            content
                        );
                        throw rawEndpoint.exceptionConverter(statusCode, error);
                    }
                } else {
                    JsonpDeserializer<ErrorT> errorDeserializer = endpoint.errorDeserializer(statusCode);
                    if (errorDeserializer == null) {
                        throw new TransportException(
                            "Request failed with status code '" + statusCode + "'",
                            new ResponseException(clientResp)
                        );
                    }

                    // We may have to replay it.
                    entity = new BufferedHttpEntity(entity);

                    try {
                        InputStream content = entity.getContent();
                        try (JsonParser parser = mapper.jsonProvider().createParser(content)) {
                            ErrorT error = errorDeserializer.deserialize(parser, mapper);
                            throw endpoint.exceptionConverter(statusCode, error);
                        }
                    } catch (MissingRequiredPropertyException errorEx) {
                        // Could not decode exception, try the response type
                        try {
                            ResponseT response = decodeResponse(statusCode, entity, clientResp, endpoint);
                            return response;
                        } catch (Exception respEx) {
                            // No better luck: throw the original error decoding exception
                            throw new TransportException("Failed to decode error response", new ResponseException(clientResp));
                        }
                    }
                }
            } else {
                return decodeResponse(statusCode, clientResp.getEntity(), clientResp, endpoint);
            }
        } finally {
            EntityUtils.consume(clientResp.getEntity());
        }
    }

    private <RequestT> HttpUriRequestBase prepareLowLevelRequest(
        RequestT request,
        Endpoint<RequestT, ?, ?> endpoint,
        @Nullable ApacheHttpClient5Options options
    ) {
        final String method = endpoint.method(request);
        final String path = endpoint.requestUrl(request);
        final Map<String, String> params = endpoint.queryParameters(request);
        if (options != null && options.queryParameters().isEmpty() == false) {
            params.putAll(options.queryParameters());
        }

        final URI uri = buildUri(pathPrefix, path, params);
        final HttpUriRequestBase clientReq = new HttpUriRequestBase(method, uri);
        if (endpoint.hasRequestBody()) {
            // Request has a body and must implement JsonpSerializable or NdJsonpSerializable
            NoCopyByteArrayOutputStream baos = new NoCopyByteArrayOutputStream();

            ContentType contentType = JsonContentType;
            if (request instanceof NdJsonpSerializable) {
                writeNdJson((NdJsonpSerializable) request, baos);
            } else if (request instanceof GenericSerializable) {
                contentType = ContentType.parse(((GenericSerializable) request).serialize(baos));
            } else {
                JsonGenerator generator = mapper.jsonProvider().createGenerator(baos);
                mapper.serialize(request, generator);
                generator.close();
            }

            addRequestBody(clientReq, new ByteArrayEntity(baos.array(), 0, baos.size(), contentType));
        }

        final ApacheHttpClient5Options requestOptions = getRequestOptions(request, endpoint, options);
        setHeaders(clientReq, requestOptions.headers());
        if (options != null) {
            if (options.getRequestConfig() != null) {
                clientReq.setConfig(options.getRequestConfig());
            }
        }

        return clientReq;
    }

    private <RequestT extends Publisher<?>> StreamingRequest<ByteBuffer> prepareLowLevelStreamingRequest(
        RequestT request,
        Endpoint<RequestT, ?, ?> endpoint,
        @Nullable ApacheHttpClient5Options options
    ) {
        String method = endpoint.method(request);
        String path = endpoint.requestUrl(request);
        Map<String, String> params = endpoint.queryParameters(request);

        Publisher<ByteBuffer> body = null;
        if (endpoint.hasRequestBody()) {
            body = Flux.from(request).map(t -> {
                final NoCopyByteArrayOutputStream baos = new NoCopyByteArrayOutputStream();
                if (t instanceof NdJsonpSerializable) {
                    writeNdJson((NdJsonpSerializable) t, baos);
                } else if (t instanceof GenericSerializable) {
                    ((GenericSerializable) t).serialize(baos);
                } else {
                    // Always assume the content is a JSON serializable
                    try (JsonGenerator generator = mapper.jsonProvider().createGenerator(baos)) {
                        mapper.serialize(t, generator);
                    }
                }
                return baos.asByteBuffer();
            });
        }

        StreamingRequest<ByteBuffer> clientReq = new StreamingRequest<>(method, path, body);
        if (options != null) {
            clientReq.setOptions(options);
        }

        clientReq.addParameters(params);
        return clientReq;
    }

    private <ResponseT extends Publisher<?>, ErrorT> ResponseT getHighLevelStreamingResponse(
        StreamingResponse<ByteBuffer> clientResp,
        StreamingEndpoint<?, ResponseT, ErrorT> endpoint
    ) throws IOException {
        final int statusCode = clientResp.getStatusLine().getStatusCode();
        if (endpoint.isError(statusCode)) {
            final Publisher<ByteBuffer> entity = clientResp.getBody();
            try (final InputStream content = new ByteBufferInputStream(Flux.from(entity).toIterable())) {
                JsonpDeserializer<ErrorT> errorDeserializer = endpoint.errorDeserializer(statusCode);
                if (errorDeserializer == null) {
                    throw new TransportException("Request failed with status code '" + statusCode + "'");
                }

                try {
                    try (JsonParser parser = mapper.jsonProvider().createParser(content)) {
                        ErrorT error = errorDeserializer.deserialize(parser, mapper);
                        throw endpoint.exceptionConverter(statusCode, error);
                    }
                } catch (MissingRequiredPropertyException errorEx) {
                    // Could not decode exception, try the response type
                    try {
                        ResponseT response = decodeStreamingResponse(statusCode, clientResp, endpoint);
                        return response;
                    } catch (Exception respEx) {
                        // No better luck: throw the original error decoding exception
                        throw new TransportException("Failed to decode error response", respEx);
                    }
                }
            }
        } else {
            return decodeStreamingResponse(statusCode, clientResp, endpoint);
        }
    }

    private <ResponseT extends Publisher<?>, ErrorT> ResponseT decodeStreamingResponse(
        int statusCode,
        StreamingResponse<ByteBuffer> clientResp,
        StreamingEndpoint<?, ResponseT, ErrorT> endpoint
    ) throws IOException {
        // Successful response
        ResponseT response = null;
        JsonpDeserializer<?> elementParser = endpoint.elementDeserializer();
        if (elementParser != null) {
            return endpoint.responseDeserializer(clientResp.getBody(), (bb) -> {
                try (ByteBufferInputStream in = new ByteBufferInputStream(bb)) {
                    try (JsonParser parser = mapper.jsonProvider().createParser(in)) {
                        return elementParser.deserialize(parser, mapper);
                    }
                } catch (JsonException ex) {
                    throw new OpenSearchException(ErrorResponse.of(b -> b.error(ErrorCause.of(c -> c.type("illegal_argument_exception")))));
                } catch (IOException ex) {
                    throw new UncheckedIOException(ex);
                }
            });
        }
        return response;
    }

    private HttpUriRequestBase addRequestBody(HttpUriRequestBase httpRequest, HttpEntity entity) {
        if (entity != null) {
            if (compressionEnabled) {
                if (chunkedEnabled) {
                    entity = new ContentCompressingEntity(entity, chunkedEnabled);
                } else {
                    entity = new ContentCompressingEntity(entity);
                }
            } else if (chunkedEnabled) {
                entity = new ContentHttpEntity(entity, chunkedEnabled);
            }
            httpRequest.setEntity(entity);
        }
        return httpRequest;
    }

    private void setHeaders(HttpRequest httpRequest, Collection<Entry<String, String>> requestHeaders) {
        // request headers override default headers, so we don't add default headers if they exist as request headers
        final Set<String> requestNames = new HashSet<>(requestHeaders.size());
        for (Map.Entry<String, String> requestHeader : requestHeaders) {
            httpRequest.addHeader(new BasicHeader(requestHeader.getKey(), requestHeader.getValue()));
            requestNames.add(requestHeader.getKey());
        }
        for (Header defaultHeader : defaultHeaders) {
            if (requestNames.contains(defaultHeader.getName()) == false) {
                httpRequest.addHeader(defaultHeader);
            }
        }
        if (compressionEnabled) {
            httpRequest.addHeader("Accept-Encoding", "gzip");
        }
    }

    /**
     * Called after each successful request call.
     * Receives as an argument the host that was used for the successful request.
     */
    private void onResponse(Node node) {
        DeadHostState removedHost = this.denylist.remove(node.getHost());
        if (logger.isDebugEnabled() && removedHost != null) {
            logger.debug("removed [" + node + "] from denylist");
        }
    }

    private <ResponseT> ResponseT decodeResponse(
        int statusCode,
        @Nullable HttpEntity entity,
        Response clientResp,
        Endpoint<?, ResponseT, ?> endpoint
    ) throws IOException {

        if (endpoint instanceof BooleanEndpoint) {
            BooleanEndpoint<?> bep = (BooleanEndpoint<?>) endpoint;

            @SuppressWarnings("unchecked")
            ResponseT response = (ResponseT) new BooleanResponse(bep.getResult(statusCode));
            return response;

        } else if (endpoint instanceof JsonEndpoint) {
            JsonEndpoint<?, ResponseT, ?> jsonEndpoint = (JsonEndpoint<?, ResponseT, ?>) endpoint;
            // Successful response
            ResponseT response = null;
            JsonpDeserializer<ResponseT> responseParser = jsonEndpoint.responseDeserializer();
            if (responseParser != null) {
                // Expecting a body
                if (entity == null) {
                    throw new TransportException("Expecting a response body, but none was sent", new ResponseException(clientResp));
                }
                InputStream content = entity.getContent();
                try (JsonParser parser = mapper.jsonProvider().createParser(content)) {
                    response = responseParser.deserialize(parser, mapper);
                }
                ;
            }
            return response;
        } else if (endpoint instanceof GenericEndpoint) {
            @SuppressWarnings("unchecked")
            final GenericEndpoint<?, ResponseT> rawEndpoint = (GenericEndpoint<?, ResponseT>) endpoint;

            String contentType = null;
            InputStream content = null;
            if (entity != null) {
                contentType = entity.getContentType();
                content = entity.getContent();
            }

            final RequestLine requestLine = clientResp.getRequestLine();
            final StatusLine statusLine = clientResp.getStatusLine();
            return rawEndpoint.responseDeserializer(
                requestLine.getUri(),
                requestLine.getMethod(),
                statusLine.getProtocolVersion().format(),
                statusLine.getStatusCode(),
                statusLine.getReasonPhrase(),
                Arrays.stream(clientResp.getHeaders())
                    .map(h -> new AbstractMap.SimpleEntry<String, String>(h.getName(), h.getValue()))
                    .collect(Collectors.toList()),
                contentType,
                content
            );
        } else {
            throw new TransportException("Unhandled endpoint type: '" + endpoint.getClass().getName() + "'");
        }
    }

    /**
     * {@link NodeTuple} enables the {@linkplain Node}s and {@linkplain AuthCache}
     * to be set together in a thread safe, volatile way.
     */
    static class NodeTuple<T> {
        final T nodes;
        final AuthCache authCache;

        NodeTuple(final T nodes, final AuthCache authCache) {
            this.nodes = nodes;
            this.authCache = authCache;
        }
    }

    /**
     * Contains a reference to a denylisted node and the time until it is
     * revived. We use this so we can do a single pass over the denylist.
     */
    private static class DeadNode implements Comparable<DeadNode> {
        final Node node;
        final DeadHostState deadness;

        DeadNode(Node node, DeadHostState deadness) {
            this.node = node;
            this.deadness = deadness;
        }

        @Override
        public String toString() {
            return node.toString();
        }

        @Override
        public int compareTo(DeadNode rhs) {
            return deadness.compareTo(rhs.deadness);
        }
    }

    /**
     * Adapts an <code>Iterator&lt;DeadNodeAndRevival&gt;</code> into an
     * <code>Iterator&lt;Node&gt;</code>.
     */
    private static class DeadNodeIteratorAdapter implements Iterator<Node> {
        private final Iterator<DeadNode> itr;

        private DeadNodeIteratorAdapter(Iterator<DeadNode> itr) {
            this.itr = itr;
        }

        @Override
        public boolean hasNext() {
            return itr.hasNext();
        }

        @Override
        public Node next() {
            return itr.next().node;
        }

        @Override
        public void remove() {
            itr.remove();
        }
    }

    /**
     * Write an nd-json value by serializing each of its items on a separate line, recursing if its items themselves implement
     * {@link NdJsonpSerializable} to flattening nested structures.
     */
    private void writeNdJson(NdJsonpSerializable value, ByteArrayOutputStream baos) {
        Iterator<?> values = value._serializables();
        while (values.hasNext()) {
            Object item = values.next();
            if (item instanceof NdJsonpSerializable && item != value) { // do not recurse on the item itself
                writeNdJson((NdJsonpSerializable) item, baos);
            } else {
                JsonGenerator generator = mapper.jsonProvider().createGenerator(baos);
                mapper.serialize(item, generator);
                generator.close();
                baos.write('\n');
            }
        }
    }

    private static URI buildUri(String pathPrefix, String path, Map<String, String> params) {
        Objects.requireNonNull(path, "path must not be null");
        try {
            String fullPath;
            if (pathPrefix != null && pathPrefix.isEmpty() == false) {
                if (pathPrefix.endsWith("/") && path.startsWith("/")) {
                    fullPath = pathPrefix.substring(0, pathPrefix.length() - 1) + path;
                } else if (pathPrefix.endsWith("/") || path.startsWith("/")) {
                    fullPath = pathPrefix + path;
                } else {
                    fullPath = pathPrefix + "/" + path;
                }
            } else {
                fullPath = path;
            }

            URIBuilder uriBuilder = new URIBuilder(fullPath);
            for (Map.Entry<String, String> param : params.entrySet()) {
                uriBuilder.addParameter(param.getKey(), param.getValue());
            }

            // The Apache HttpClient 5.x **does not** encode URIs but Apache HttpClient 4.x does. It leads
            // to the issues with Unicode characters (f.e. document IDs could contain Unicode characters) and
            // weird characters are being passed instead. By using `toASCIIString()`, the URI is already created
            // with proper encoding.
            return new URI(uriBuilder.build().toASCIIString());
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }

    private interface RequestContext<T> {
        Node node();

        AsyncRequestProducer requestProducer();

        AsyncResponseConsumer<T> asyncResponseConsumer();

        HttpClientContext context();
    }

    private static class AsyncRequestContext implements RequestContext<ClassicHttpResponse> {
        private final Node node;
        private final AsyncRequestProducer requestProducer;
        private final AsyncResponseConsumer<ClassicHttpResponse> asyncResponseConsumer;
        private final HttpClientContext context;

        AsyncRequestContext(
            final ApacheHttpClient5Options options,
            final HttpUriRequestBase request,
            final Node node,
            final AuthCache authCache
        ) {
            this.node = node;
            this.requestProducer = HttpUriRequestProducer.create(request, node.getHost());
            this.asyncResponseConsumer = options.getHttpAsyncResponseConsumerFactory().createHttpAsyncResponseConsumer();
            this.context = HttpClientContext.create();
            context.setAuthCache(new WrappingAuthCache(context, authCache));
        }

        @Override
        public AsyncResponseConsumer<ClassicHttpResponse> asyncResponseConsumer() {
            return asyncResponseConsumer;
        }

        @Override
        public HttpClientContext context() {
            return context;
        }

        @Override
        public AsyncRequestProducer requestProducer() {
            return requestProducer;
        }

        @Override
        public Node node() {
            return node;
        }
    }

    private static class ReactiveRequestContext implements RequestContext<Void> {
        private final Node node;
        private final AsyncRequestProducer requestProducer;
        private final AsyncResponseConsumer<Void> asyncResponseConsumer;
        private final HttpClientContext context;

        ReactiveRequestContext(
            final ApacheHttpClient5Options options,
            final HttpUriRequestBase request,
            final Node node,
            final AuthCache authCache,
            final Publisher<ByteBuffer> requestBodyPublisher,
            final MonoSink<Message<HttpResponse, Publisher<ByteBuffer>>> emitter
        ) {
            this.node = node;
            // we stream the request body if the entity allows for it
            this.requestProducer = ReactiveHttpUriRequestProducer.create(request, node.getHost(), requestBodyPublisher);
            this.asyncResponseConsumer = new ReactiveResponseConsumer(new FutureCallback<Message<HttpResponse, Publisher<ByteBuffer>>>() {
                @Override
                public void failed(Exception ex) {
                    emitter.error(ex);
                }

                @Override
                public void completed(Message<HttpResponse, Publisher<ByteBuffer>> result) {
                    if (result == null) {
                        emitter.success();
                    } else {
                        emitter.success(result);
                    }
                }

                @Override
                public void cancelled() {
                    failed(new CancellationException("Future cancelled"));
                }
            });
            this.context = HttpClientContext.create();
            context.setAuthCache(new WrappingAuthCache(context, authCache));
        }

        @Override
        public AsyncResponseConsumer<Void> asyncResponseConsumer() {
            return asyncResponseConsumer;
        }

        @Override
        public HttpClientContext context() {
            return context;
        }

        @Override
        public Node node() {
            return node;
        }

        @Override
        public AsyncRequestProducer requestProducer() {
            return requestProducer;
        }
    }

    /**
     * The Apache HttpClient 5 adds "Authorization" header even if the credentials for basic authentication are not provided
     * (effectively, username and password are 'null'). To workaround that, wrapping the AuthCache around current HttpClientContext
     * and ensuring that the credentials are indeed provided for particular HttpHost, otherwise returning no authentication scheme
     * even if it is present in the cache.
     */
    private static class WrappingAuthCache implements AuthCache {
        private final HttpClientContext context;
        private final AuthCache delegate;
        private final boolean usePersistentCredentials = true;

        WrappingAuthCache(HttpClientContext context, AuthCache delegate) {
            this.context = context;
            this.delegate = delegate;
        }

        @Override
        public void put(HttpHost host, AuthScheme authScheme) {
            delegate.put(host, authScheme);
        }

        @Override
        public AuthScheme get(HttpHost host) {
            AuthScheme authScheme = delegate.get(host);

            if (authScheme != null) {
                final CredentialsProvider credsProvider = context.getCredentialsProvider();
                if (credsProvider != null) {
                    final String schemeName = authScheme.getName();
                    final AuthScope authScope = new AuthScope(host, null, schemeName);
                    final Credentials creds = credsProvider.getCredentials(authScope, context);

                    // See please https://issues.apache.org/jira/browse/HTTPCLIENT-2203
                    if (authScheme instanceof BasicScheme) {
                        ((BasicScheme) authScheme).initPreemptive(creds);
                    }

                    if (creds == null) {
                        return null;
                    }
                }
            }

            return authScheme;
        }

        @Override
        public void remove(HttpHost host) {
            if (!usePersistentCredentials) {
                delegate.remove(host);
            }
        }

        @Override
        public void clear() {
            delegate.clear();
        }
    }

    private static class ResponseOrResponseException {
        private final Response response;
        private final ResponseException responseException;

        ResponseOrResponseException(Response response) {
            this.response = Objects.requireNonNull(response);
            this.responseException = null;
        }

        ResponseOrResponseException(ResponseException responseException) {
            this.responseException = Objects.requireNonNull(responseException);
            this.response = null;
        }
    }

    /**
     * The future of one request. Remembers the HC5 attempt in flight, so cancelling the request also aborts that attempt.
     */
    private static final class RequestFuture<T> extends CompletableFuture<T> {
        // the live HC5 attempt; written by I/O threads, read by whoever cancels, hence atomic
        private final AtomicReference<Future<?>> currentAttempt = new AtomicReference<>();

        // called by the transport after each attempt starts, so cancel() can reach the attempt that is live now
        void setCurrentAttempt(Future<?> attempt) {
            if (attempt.isDone()) {
                // it failed inside execute(), and the retry it started has already registered the attempt that is live now
                return;
            }
            currentAttempt.set(attempt);
            // a cancel may have slipped in while this attempt was starting; cancel() sets done first, then reads
            if (isDone()) {
                attempt.cancel(true);
            }
        }

        // overridden so cancelling the request also aborts the HC5 attempt in flight, instead of only marking this future cancelled
        @Override
        public boolean cancel(boolean mayInterruptIfRunning) {
            // mark the request as cancelled first, so the isDone() check blocks any further retry
            boolean cancelled = super.cancel(mayInterruptIfRunning);
            Future<?> attempt = currentAttempt.get();
            if (attempt != null) {
                // HC5 aborts the exchange; cancelling twice (here and in setCurrentAttempt) is harmless
                attempt.cancel(mayInterruptIfRunning);
            }
            return cancelled;
        }
    }

    /**
     * Listener that allows to be notified whenever a failure happens. Useful when sniffing is enabled, so that we can sniff on failure.
     * The default implementation is a no-op.
     */
    public static class FailureListener {
        /**
         * Create a {@link FailureListener} instance.
         */
        public FailureListener() {}

        /**
         * Notifies that the node provided as argument has just failed.
         *
         * @param node The node which has failed.
         */
        public void onFailure(Node node) {}
    }

    /**
     * A gzip compressing entity that also implements {@code getContent()}.
     */
    public static class ContentCompressingEntity extends HttpEntityWrapper {
        private static final String GZIP_CODEC = "gzip";

        private Optional<Boolean> chunkedEnabled;

        /**
         * Creates a {@link ContentCompressingEntity} instance with the provided HTTP entity.
         *
         * @param entity the HTTP entity.
         */
        public ContentCompressingEntity(HttpEntity entity) {
            super(entity);
            this.chunkedEnabled = Optional.empty();
        }

        /**
         * Returns content encoding of the entity, if known.
         */
        @Override
        public String getContentEncoding() {
            return GZIP_CODEC;
        }

        /**
         * Creates a {@link ContentCompressingEntity} instance with the provided HTTP entity.
         *
         * @param entity the HTTP entity.
         * @param chunkedEnabled force enable/disable chunked transfer-encoding.
         */
        public ContentCompressingEntity(HttpEntity entity, boolean chunkedEnabled) {
            super(entity);
            this.chunkedEnabled = Optional.of(chunkedEnabled);
        }

        /**
         * Returns a content stream of the entity.
         */
        @Override
        public InputStream getContent() throws IOException {
            ByteArrayInputOutputStream out = new ByteArrayInputOutputStream(1024);
            try (GZIPOutputStream gzipOut = new GZIPOutputStream(out)) {
                super.writeTo(gzipOut);
            }
            return out.asInput();
        }

        /**
         * A gzip compressing entity doesn't work with chunked encoding with sigv4
         *
         * @return false
         */
        @Override
        public boolean isChunked() {
            return chunkedEnabled.orElseGet(super::isChunked);
        }

        /**
         * A gzip entity requires content length in http headers.
         *
         * @return content length of gzip entity
         */
        @Override
        public long getContentLength() {
            if (chunkedEnabled.isPresent()) {
                if (chunkedEnabled.get()) {
                    return -1L;
                } else {
                    long size = 0;
                    final byte[] buf = new byte[8192];
                    int nread = 0;

                    try (InputStream is = getContent()) {
                        // read to EOF which may read more or less than buffer size
                        while ((nread = is.read(buf)) > 0) {
                            size += nread;
                        }
                    } catch (IOException ex) {
                        size = -1L;
                    }

                    return size;
                }
            } else {
                return -1;
            }
        }

        /**
         * Writes the entity content out to the output stream.
         * @param outStream the output stream to write entity content to
         * @throws IOException if an I/O error occurs
         */
        @Override
        public void writeTo(final OutputStream outStream) throws IOException {
            Args.notNull(outStream, "Output stream");
            final GZIPOutputStream gzip = new GZIPOutputStream(outStream);
            super.writeTo(gzip);
            // Only close output stream if the wrapped entity has been
            // successfully written out
            gzip.close();
        }
    }

    /**
     * An entity that lets the caller specify the return value of {@code isChunked()}.
     */
    public static class ContentHttpEntity extends HttpEntityWrapper {
        private Optional<Boolean> chunkedEnabled;

        /**
         * Creates a {@link ContentHttpEntity} instance with the provided HTTP entity.
         *
         * @param entity the HTTP entity.
         */
        public ContentHttpEntity(HttpEntity entity) {
            super(entity);
            this.chunkedEnabled = Optional.empty();
        }

        /**
         * Creates a {@link ContentHttpEntity} instance with the provided HTTP entity.
         *
         * @param entity the HTTP entity.
         * @param chunkedEnabled force enable/disable chunked transfer-encoding.
         */
        public ContentHttpEntity(HttpEntity entity, boolean chunkedEnabled) {
            super(entity);
            this.chunkedEnabled = Optional.of(chunkedEnabled);
        }

        /**
         * A chunked entity requires transfer-encoding:chunked in http headers
         * which requires isChunked to be true
         *
         * @return true
         */
        @Override
        public boolean isChunked() {
            return chunkedEnabled.orElseGet(super::isChunked);
        }
    }

    /**
     * A ByteArrayOutputStream that can be turned into an input stream without copying the underlying buffer.
     */
    private static class ByteArrayInputOutputStream extends ByteArrayOutputStream {
        ByteArrayInputOutputStream(int size) {
            super(size);
        }

        public InputStream asInput() {
            return new ByteArrayInputStream(this.buf, 0, this.count);
        }
    }

    /**
     * Wrap the exception so the caller's signature shows up in the stack trace, taking care to copy the original type and message
     * where possible so async and sync code don't have to check different exceptions.
     */
    private static Exception extractAndWrapCause(Exception exception) {
        if (exception instanceof ExecutionException) {
            ExecutionException executionException = (ExecutionException) exception;
            Throwable t = executionException.getCause() == null ? executionException : executionException.getCause();
            if (t instanceof Error) {
                throw (Error) t;
            }
            if (t instanceof Exception) {
                exception = (Exception) t;
            } else {
                exception = new UndeclaredThrowableException(t);
            }
        }
        if (exception instanceof ConnectTimeoutException) {
            ConnectTimeoutException e = new ConnectTimeoutException(exception.getMessage());
            e.initCause(exception);
            return e;
        }
        if (exception instanceof SocketTimeoutException) {
            SocketTimeoutException e = new SocketTimeoutException(exception.getMessage());
            e.initCause(exception);
            return e;
        }
        if (exception instanceof ConnectionClosedException) {
            ConnectionClosedException e = new ConnectionClosedException(exception.getMessage());
            e.initCause(exception);
            return e;
        }
        if (exception instanceof SSLHandshakeException) {
            SSLHandshakeException e = new SSLHandshakeException(
                exception.getMessage() + "\nSee https://opensearch.org/docs/latest/clients/java/ for troubleshooting."
            );
            e.initCause(exception);
            return e;
        }
        if (exception instanceof ConnectException) {
            ConnectException e = new ConnectException(exception.getMessage());
            e.initCause(exception);
            return e;
        }
        if (exception instanceof ResponseException) {
            try {
                ResponseException e = new ResponseException(((ResponseException) exception).getResponse());
                e.initCause(exception);
                return e;
            } catch (final IOException ex) {
                // We are not able to reconstruct the response, throw IOException instead
                return new IOException(exception.getMessage(), exception);
            }
        }
        if (exception instanceof IOException) {
            return new IOException(exception.getMessage(), exception);
        }
        if (exception instanceof OpenSearchException) {
            final OpenSearchException e = new OpenSearchException(((OpenSearchException) exception).response());
            e.initCause(exception);
            return e;
        }
        if (exception instanceof OpenSearchClientException) {
            final OpenSearchClientException e = new OpenSearchClientException(((OpenSearchClientException) exception).response());
            e.initCause(exception);
            return e;
        }
        if (exception instanceof RuntimeException) {
            return new RuntimeException(exception.getMessage(), exception);
        }
        return new RuntimeException("error while performing request", exception);
    }

    /**
     * Returns a map of all nodes managed by this transport and their current state.
     * <p>
     * Each node is mapped to either {@link NodeState#Active} if it is available for requests,
     * or {@link NodeState#Unavailable} if it is currently denylisted due to previous failures.
     * Nodes that are eligible for retry are considered active.
     *
     * @return an unmodifiable map of nodes to their current state
     */
    public Map<Node, NodeState> getNodes() {
        Map<Node, NodeState> nodes = new LinkedHashMap<>();
        for (Node node : nodeTuple.nodes) {
            DeadHostState deadHostState = denylist.get(node.getHost());
            if (deadHostState == null || deadHostState.shallBeRetried()) {
                nodes.put(node, NodeState.Active);
            } else {
                nodes.put(node, NodeState.Unavailable);
            }
        }
        return Collections.unmodifiableMap(nodes);
    }

}
