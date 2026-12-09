/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.opensearch.tasks;

import java.util.List;
import org.junit.Test;
import org.opensearch.client.opensearch._types.BulkByScrollTaskStatusOrException;
import org.opensearch.client.opensearch.model.ModelTestCase;

public class GetTasksResponseTest extends ModelTestCase {

    /**
     * {@code GET _tasks/<task_id>} of an update-by-query running with {@code slices=2}: the leader task only
     * knows the status of the slices that have finished and reports the others as {@code null}.
     */
    private static final String RUNNING_SLICED_TASK = "{\"completed\":false,"
        + "\"task\":{\"action\":\"indices:data/write/update/byquery\",\"cancellable\":true,\"headers\":{},"
        + "\"id\":1234,\"node\":\"node-1\",\"running_time_in_nanos\":1000,"
        + "\"start_time_in_millis\":1700000000000,"
        + "\"status\":{\"batches\":1,\"created\":0,\"deleted\":0,\"noops\":0,\"requests_per_second\":-1.0,"
        + "\"retries\":{\"bulk\":0,\"search\":0},"
        + "\"slices\":[null,{\"batches\":1,\"created\":0,\"deleted\":0,\"noops\":0,\"requests_per_second\":-1.0,"
        + "\"retries\":{\"bulk\":0,\"search\":0},\"slice_id\":1,\"throttled_millis\":0,"
        + "\"throttled_until_millis\":0,\"total\":100,\"updated\":100,\"version_conflicts\":0}],"
        + "\"throttled_millis\":0,\"throttled_until_millis\":0,\"total\":200,\"updated\":100,"
        + "\"version_conflicts\":0},\"type\":\"transport\"}}";

    @Test
    public void writesANullSliceBackAsNull() {
        final GetTasksResponse response = fromJson(RUNNING_SLICED_TASK, GetTasksResponse._DESERIALIZER);

        final List<BulkByScrollTaskStatusOrException> slices = response.task().status().slices();
        assertEquals(2, slices.size());
        assertNull(slices.get(0));
        assertTrue(slices.get(1).isStatus());
        assertEquals(1, (int) slices.get(1).status().sliceId());

        assertEquals(RUNNING_SLICED_TASK, toJson(response));
        assertEquals(response, fromJson(toJson(response), GetTasksResponse._DESERIALIZER));
    }
}
