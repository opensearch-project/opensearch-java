/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.transport.httpclient5;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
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
import org.apache.hc.core5.http.message.BasicClassicHttpResponse;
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
import org.opensearch.client.transport.TransportException;
import org.opensearch.client.transport.endpoints.BooleanEndpoint;
import org.opensearch.client.transport.endpoints.BooleanResponse;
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
        final AtomicInteger cancelCalls = new AtomicInteger();
        volatile boolean failFirstAttemptInline;
        volatile Runnable onSecondAttempt;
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
            int attempt = attempts.incrementAndGet();
            if (attempt == 1 && failFirstAttemptInline) {
                // like HC5's doExecute: a setup failure runs the callback (and so the retry) before execute() returns
                ConnectException failure = new ConnectException("Connection refused");
                CompletableFuture<T> failed = new CompletableFuture<>();
                failed.completeExceptionally(failure);
                callback.failed(failure);
                return failed;
            }
            FutureCallback<ClassicHttpResponse> attemptCallback = (FutureCallback<ClassicHttpResponse>) callback;
            CompletableFuture<ClassicHttpResponse> attemptFuture = new CompletableFuture<ClassicHttpResponse>() {
                @Override
                public boolean cancel(boolean mayInterruptIfRunning) {
                    cancelCalls.incrementAndGet();
                    boolean cancelled = super.cancel(mayInterruptIfRunning);
                    if (cancelled) {
                        attemptCallback.cancelled();
                    }
                    return cancelled;
                }
            };
            this.callback = attemptCallback;
            this.inFlight = attemptFuture;
            firstAttempt.countDown();
            if (attempt == 2 && onSecondAttempt != null) {
                onSecondAttempt.run();
            }
            return (Future<T>) attemptFuture;
        }

        void respond(ClassicHttpResponse response) {
            CompletableFuture<ClassicHttpResponse> attemptFuture = inFlight;
            FutureCallback<ClassicHttpResponse> attemptCallback = callback;
            attemptFuture.complete(response);
            attemptCallback.completed(response);
        }

        void fail(Exception failure) {
            CompletableFuture<ClassicHttpResponse> attemptFuture = inFlight;
            FutureCallback<ClassicHttpResponse> attemptCallback = callback;
            attemptFuture.completeExceptionally(failure);
            attemptCallback.failed(failure);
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
        return newTransport(httpClient, NodeSelector.ANY);
    }

    private static ApacheHttpClient5Transport newTransport(CloseableHttpAsyncClient httpClient, NodeSelector nodeSelector) {
        return new ApacheHttpClient5Transport(
            httpClient,
            new Header[0],
            NODES,
            new JacksonJsonpMapper(),
            null,
            null,
            null,
            nodeSelector,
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
            req -> { throw new IllegalStateException("boom"); },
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

    @Test
    public void testSuccessAndCancelAfterCompletion() throws Exception {
        BooleanEndpoint<Object> headEndpoint = new BooleanEndpoint<>(
            req -> "HEAD",
            req -> "/",
            req -> Collections.emptyMap(),
            req -> Collections.emptyMap()
        );
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<BooleanResponse> result = transport.performRequestAsync(new Object(), headEndpoint, null);

            client.respond(new BasicClassicHttpResponse(200));

            assertTrue(result.get(5, TimeUnit.SECONDS).value());
            assertEquals(1, client.attempts.get());
            assertFalse(result.cancel(true));
            assertTrue(result.get(5, TimeUnit.SECONDS).value());
            assertFalse(result.isCancelled());
            assertEquals(0, client.cancelCalls.get());
        }
    }

    @Test
    public void testResponseConversionFailureFailsWithoutRetry() throws Exception {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);

            client.respond(new BasicClassicHttpResponse(403));

            ExecutionException thrown = assertThrows(ExecutionException.class, () -> result.get(5, TimeUnit.SECONDS));
            assertTrue(thrown.getCause() instanceof TransportException);
            Throwable seen = result.handle((response, failure) -> failure).join();
            assertTrue(seen instanceof CompletionException);
            assertTrue(seen.getCause() instanceof TransportException);
            assertEquals(1, client.attempts.get());
            assertEquals(0, client.cancelCalls.get());
        }
    }

    @Test
    public void testAllNodesFailingMakesExactlyOneAttemptPerNode() throws Exception {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);

            client.fail(new ConnectException("Connection refused"));
            client.fail(new ConnectException("Connection refused"));
            client.fail(new ConnectException("Connection refused"));

            assertEquals(3, client.attempts.get());
            assertEquals(0, client.cancelCalls.get());
            ExecutionException thrown = assertThrows(ExecutionException.class, () -> result.get(5, TimeUnit.SECONDS));
            assertTrue(thrown.getCause() instanceof ConnectException);
            Throwable seen = result.handle((response, failure) -> failure).join();
            assertTrue(seen instanceof CompletionException);
            assertTrue(seen.getCause() instanceof ConnectException);
        }
    }

    @Test
    public void testCancelDuringRetryCancelsTheNewAttempt() throws IOException {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);
            client.onSecondAttempt = () -> result.cancel(true);

            client.fail(new ConnectException("Connection refused"));

            assertEquals(2, client.attempts.get());
            assertTrue("the retry that raced the cancel must be aborted", client.inFlight.isCancelled());
            assertTrue(result.isCancelled());
            client.callback.failed(new SocketTimeoutException("Timeout due to inactivity"));
            assertEquals(2, client.attempts.get());
        }
    }

    @Test
    public void testOrTimeoutOnReturnedFutureAbortsInFlight() throws Exception {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);

            final ScheduledFuture<?> timer = scheduler.schedule(
                () -> result.completeExceptionally(new TimeoutException()),
                10,
                TimeUnit.MILLISECONDS
            );

            ExecutionException thrown = assertThrows(ExecutionException.class, () -> result.get(5, TimeUnit.SECONDS));
            assertTrue(thrown.getCause() instanceof TimeoutException);
            assertThrows(CancellationException.class, () -> client.inFlight.get(5, TimeUnit.SECONDS));
            assertCancelledWithoutHopping(client);
        } finally {
            scheduler.shutdown();
            if (scheduler.awaitTermination(5, TimeUnit.SECONDS) == false) {
                scheduler.shutdownNow();
            }
        }
    }

    @Test
    public void testCallerCompleteAbortsInFlight() throws IOException {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);

            assertTrue(result.complete(null));

            assertCancelledWithoutHopping(client);
        }
    }

    @Test
    public void testErrorWhileDecodingCompletesReturnedFuture() throws Exception {
        SimpleEndpoint<Object, Void> brokenEndpoint = new SimpleEndpoint<Object, Void>(
            req -> "GET",
            req -> "/_search",
            req -> Collections.emptyMap(),
            req -> Collections.emptyMap(),
            false,
            null
        ) {
            @Override
            public boolean isError(int statusCode) {
                throw new NoSuchMethodError("isError");
            }
        };
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        try (ApacheHttpClient5Transport transport = newTransport(client)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), brokenEndpoint, null);

            client.respond(new BasicClassicHttpResponse(200));

            ExecutionException thrown = assertThrows(ExecutionException.class, () -> result.get(5, TimeUnit.SECONDS));
            assertTrue(thrown.getCause() instanceof NoSuchMethodError);
            assertEquals(1, client.attempts.get());
        }
    }

    @Test
    public void testNodeSelectorRejectingAllNodesFailsReturnedFuture() throws Exception {
        HangingHttpAsyncClient client = new HangingHttpAsyncClient();
        NodeSelector rejectAll = nodes -> {
            for (Iterator<Node> it = nodes.iterator(); it.hasNext();) {
                it.next();
                it.remove();
            }
        };
        try (ApacheHttpClient5Transport transport = newTransport(client, rejectAll)) {
            CompletableFuture<Void> result = transport.performRequestAsync(new Object(), TEST_ENDPOINT, null);

            ExecutionException thrown = assertThrows(ExecutionException.class, () -> result.get(5, TimeUnit.SECONDS));
            assertTrue(thrown.getCause() instanceof IOException);
            assertThrows(IOException.class, () -> transport.performRequest(new Object(), TEST_ENDPOINT, null));
            assertEquals(0, client.attempts.get());
        }
    }
}
