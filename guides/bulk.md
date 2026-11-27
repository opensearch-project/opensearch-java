- [Bulk](#bulk)
  - [Bulk Indexing](#bulk-indexing)
  - [Bulk requests](#bulk-requests)

# Bulk

The [Bulk API](https://opensearch.org/docs/latest/api-reference/document-apis/bulk/) lets you add, update, or delete multiple documents in a single request.

## Bulk Indexing

The `BulkIngester` is a helper class that simplifies bulk indexing by automatically buffering operations and flushing them to OpenSearch based on configurable thresholds. It provides:

- Automatic flushing based on number of operations, total size in bytes, or time interval
- Backpressure control to prevent overwhelming the cluster
- Automatic retries with configurable backoff policies for failed operations
- Thread-safe concurrent operation

```java
String indexName = "sample-index";

// Create a BulkIngester with custom settings
BulkIngester<Void> ingester = BulkIngester.of(b -> b
    .client(client)
    .maxOperations(1000)           // Flush every 1000 operations
    .flushInterval(5, TimeUnit.SECONDS)  // Or every 5 seconds
    .maxConcurrentRequests(2)       // Allow 2 concurrent bulk requests
);

// Add operations - they are automatically buffered and flushed
IndexData doc1 = new IndexData("Document 1", "The text of document 1");
ingester.add(op -> op.index(i -> i.index(indexName).id("id1").document(doc1)));

IndexData doc2 = new IndexData("Document 2", "The text of document 2");
ingester.add(op -> op.index(i -> i.index(indexName).id("id2").document(doc2)));

IndexData doc3 = new IndexData("Document 3", "The text of document 3");
ingester.add(op -> op.index(i -> i.index(indexName).id("id3").document(doc3)));

// Close the ingester - this flushes any remaining buffered operations
ingester.close();
```

[IndexData](../samples/samples-java/src/main/java/org/opensearch/client/samples/util/IndexData.java) refers to sample data class.

You can find a working sample of the above code in [BulkIngesterBasics.java](../samples/samples-java/src/main/java/org/opensearch/client/samples/BulkIngesterBasics.java).

### Adaptive sizing

Instead of a fixed value, `maxOperations` or `maxSize` can be tuned at runtime. Pass an initial value and an upper bound:

```java
BulkIngester<Void> ingester = BulkIngester.of(b -> b
    .client(client)
    .maxOperations(1000, 100_000)   // start at 1000 operations, adapt up to 100_000
);
```

After every bulk response, the ingester computes the throughput of the request from `took` and grows the limit while throughput keeps improving (by more than 0.5% per step). When OpenSearch rejects operations with HTTP 429 or a request fails, the limit is reduced by 25% and the search restarts from the lower value. `maxSize(initial, max)` works the same way, measured in bytes.

Only one of `maxOperations` and `maxSize` can be adaptive; building an ingester with both throws `IllegalArgumentException`. When one is adaptive and the other is not set, the other one's default (5 MB for `maxSize`, 1000 for `maxOperations`) is disabled, so every request is sized by the adaptive threshold. If you set the other one explicitly, it still applies: whichever threshold is reached first flushes the request.

The two-argument form uses `AdaptiveSizing` with default tuning. Use `AdaptiveSizing.builder(initial, max)` to change the tuning, or implement `SizingPolicy` to provide your own algorithm:

```java
AdaptiveSizing policy = AdaptiveSizing.builder(1000, 100_000)
    .decreaseFactor(0.5)
    .build();

BulkIngester<Void> ingester = BulkIngester.of(b -> b
    .client(client)
    .maxOperations(policy)
);
```

You can find a working sample in [AdaptiveBulkIngesterSample.java](../samples/samples-java/src/main/java/org/opensearch/client/samples/AdaptiveBulkIngesterSample.java).


## Bulk requests

```java
String indexName = "sample-index";
CreateIndexRequest createIndexRequest = new CreateIndexRequest.Builder().index(index).build();
client.indices().create(createIndexRequest);

ArrayList<BulkOperation> ops = new ArrayList<>();
IndexData doc1 = new IndexData("Document 1", "The text of document 1");
ops.add(new BulkOperation.Builder().index(
        IndexOperation.of(io -> io.index(indexName).id("id1").document(doc1))
).build());
IndexData doc2 = new IndexData("Document 2", "The text of document 2");
ops.add(new BulkOperation.Builder().index(
        IndexOperation.of(io -> io.index(indexName).id("id2").document(doc2))
).build());
IndexData doc3 = new IndexData("Document 3", "The text of document 3");
ops.add(new BulkOperation.Builder().index(
        IndexOperation.of(io -> io.index(indexName).id("id3").document(doc3))
).build());

BulkRequest.Builder bulkReq = new BulkRequest.Builder()
        .index(indexName)
        .operations(ops)
        .refresh(Refresh.WaitFor);
BulkResponse bulkResponse = client.bulk(bulkReq.build());
```

[IndexData](../samples/samples-java/src/main/java/org/opensearch/client/samples/util/IndexData.java) refers to sample data class.

You can find a working sample of the above code in [Bulk.java](../samples/samples-java/src/main/java/org/opensearch/client/samples/Bulk.java).