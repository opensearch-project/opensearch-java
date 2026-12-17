/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.transport.httpclient5;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.hc.client5.http.impl.async.CloseableHttpAsyncClient;
import org.apache.hc.core5.concurrent.FutureCallback;
import org.apache.hc.core5.function.Supplier;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.HttpHost;
import org.apache.hc.core5.http.nio.AsyncPushConsumer;
import org.apache.hc.core5.http.nio.AsyncRequestProducer;
import org.apache.hc.core5.http.nio.AsyncResponseConsumer;
import org.apache.hc.core5.http.nio.HandlerFactory;
import org.apache.hc.core5.http.protocol.HttpContext;
import org.apache.hc.core5.io.CloseMode;
import org.apache.hc.core5.reactor.IOReactorStatus;
import org.apache.hc.core5.util.TimeValue;
import org.junit.Test;
import org.opensearch.client.json.jackson.JacksonJsonpMapper;
import org.opensearch.client.transport.endpoints.SimpleEndpoint;
import org.opensearch.client.transport.httpclient5.internal.Node;
import org.opensearch.client.transport.httpclient5.internal.NodeSelector;

public class ApacheHttpClient5TransportCancellationTest {

    private static final List<Node> NODES = Arrays.asList(
        new Node(new HttpHost("node-1.example.com", 9200)),
        new Node(new HttpHost("node-2.example.com", 9200)),
        new Node(new HttpHost("node-3.example.com", 9200))
    );

    private static final SimpleEndpoint<Object, Void> TEST_ENDPOINT = new SimpleEndpoint<>(
        req -> "GET",
        req -> "/_search",
        req -> Collections.emptyMap(),
        req -> Collections.emptyMap(),
        false,
        null
    );

    /** Never answers: every attempt stays in flight until it is cancelled or its callback is driven by the test. */
    private static class HangingHttpAsyncClient extends CloseableHttpAsyncClient {
        final AtomicInteger attempts = new AtomicInteger();
        final CountDownLatch firstAttempt = new CountDownLatch(1);
        volatile boolean failFirstAttemptInline;
        volatile CompletableFuture<ClassicHttpResponse> inFlight;
        volatile FutureCallback<ClassicHttpResponse> callback;

        @Override
        @SuppressWarnings("unchecked")
        protected <T> Future<T> doExecute(
            HttpHost target,
            AsyncRequestProducer requestProducer,
            AsyncResponseConsumer<T> responseConsumer,
            HandlerFactory<AsyncPushConsumer> pushHandlerFactory,
            HttpContext context,
            FutureCallback<T> callback
        ) {
            if (attempts.incrementAndGet() == 1 && failFirstAttemptInline) {
                // like HC5's doExecute: a setup failure runs the callback (and so the retry) before execute() returns
                ConnectException failure = new ConnectException("Connection refused");
                CompletableFuture<T> failed = new CompletableFuture<>();
                failed.completeExceptionally(failure);
                callback.failed(failure);
                return failed;
            }
            this.callback = (FutureCallback<ClassicHttpResponse>) callback;
            this.inFlight = new CompletableFuture<>();
            firstAttempt.countDown();
            return (Future<T>) inFlight;
        }

        @Override
        public void start() {}

        @Override
        public IOReactorStatus getStatus() {
            return IOReactorStatus.ACTIVE;
        }

        @Override
        public void awaitShutdown(TimeValue waitTime) {}

        @Override
        public void initiateShutdown() {}

        @Override
        public void close(CloseMode closeMode) {}

        @Override
        public void close() {}

        @Override
        public void register(String hostname, String uriPattern, Supplier<AsyncPushConsumer> supplier) {}
    }

    private static ApacheHttpClient5Transport newTransport(CloseableHttpAsyncClient httpClient) {
        return new ApacheHttpClient5Transport(
            httpClient,
            new Header[0],
            NODES,
            new JacksonJsonpMapper(),
            null,
            null,
            null,
            NodeSelector.ANY,
            false,
            false,
            false
        );
    }

    /** The in-flight request was aborted, and a late timeout from it must not start an attempt on another node. */
    private static void assertCancelledWithoutHopping(HangingHttpAsyncClient client) {
        assertTrue("in-flight request should be cancelled", client.inFlight.isCancelled());
        client.callback.failed(new SocketTimeoutException("Timeout due to inactivity"));
        assertEquals(1, client.attempts.get());
    }

    @Test
    public void testAsyncCancelAbortsInFlightAndStopsRetries() throws IOException {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);

            assertTrue(result.cancel(true));

            assertCancelledWithoutHopping(client);
        }
    }

    @Test
    public void testCallerTimeoutOnReturnedFutureAbortsInFlightAndStopsRetries() throws IOException {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);

            // what result.orTimeout(...) does when the time is up: it fails the future, it does not cancel it
            assertTrue(result.completeExceptionally(new TimeoutException("caller timeout")));

            assertCancelledWithoutHopping(client);
        }
    }

    @Test
    public void testSyncRequestSetupFailureIsStillWrapped() throws IOException {
        SimpleEndpoint<Object, Void> failingEndpoint = new SimpleEndpoint<>(
            req -> {
                throw new IllegalStateException("boom");
            },
            req -> "/_search",
            req -> Collections.emptyMap(),
            req -> Collections.emptyMap(),
            false,
            null
        );
        try (ApacheHttpClient5Transport transport = newTransport(new HangingHttpAsyncClient())) {
            RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> transport.performRequest(new Object(), failingEndpoint, null)
            );

            // same contract as before the fix: failures go through extractAndWrapCause
            assertTrue(thrown.getCause() instanceof IllegalStateException);
        }
    }

    @Test
    public void testCancelReachesRetryStartedByInlineFailure() throws IOException {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        client.failFirstAttemptInline = true;
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);
            assertEquals(2, client.attempts.get());

            assertTrue(result.cancel(true));

            assertTrue("the retry started inside execute() must be the attempt that gets cancelled", client.inFlight.isCancelled());
        }
    }

    @Test
    public void testSyncInterruptCancelsInFlightStopsRetriesAndPreservesInterruptFlag() throws Exception {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        AtomicReference<Throwable> thrown = new AtomicReference<>();
        AtomicBoolean interruptFlagPreserved = new AtomicBoolean();

        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            Thread caller = new Thread(() -> {
                try {
                    transport.performRequest(new Object(), TEST_ENDPOINT, null);
                } catch (Throwable t) {
                    thrown.set(t);
                    interruptFlagPreserved.set(Thread.currentThread().isInterrupted());
                }
            });
            caller.start();
            assertTrue(client.firstAttempt.await(5, TimeUnit.SECONDS));

            caller.interrupt();
            caller.join(5000);

            assertTrue(thrown.get() instanceof RuntimeException);
            assertTrue("interrupt flag must be preserved", interruptFlagPreserved.get());
            assertCancelledWithoutHopping(client);
        }
    }
}
