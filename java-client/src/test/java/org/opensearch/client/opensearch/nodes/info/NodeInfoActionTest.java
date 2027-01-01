/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.opensearch.nodes.info;

import jakarta.json.stream.JsonGenerator;
import jakarta.json.stream.JsonParser;
import java.io.StringReader;
import java.io.StringWriter;
import org.junit.Assert;
import org.junit.Test;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.jackson.JacksonJsonpMapper;

public class NodeInfoActionTest extends Assert {

    private static final JsonpMapper MAPPER = new JacksonJsonpMapper();

    private static NodeInfoAction fromJson(final String json) {
        final JsonParser parser = MAPPER.jsonProvider().createParser(new StringReader(json));
        return NodeInfoAction._DESERIALIZER.deserialize(parser, MAPPER);
    }

    private static String toJson(final NodeInfoAction value) {
        final StringWriter writer = new StringWriter();
        final JsonGenerator generator = MAPPER.jsonProvider().createGenerator(writer);
        MAPPER.serialize(value, generator);
        generator.close();
        return writer.toString();
    }

    @Test
    public void testDeserializeActionWithoutDestructiveRequiresName() {
        final NodeInfoAction action = fromJson("{\"auto_create_index\":\"true\"}");
        assertNull(action.destructiveRequiresName());
    }

    @Test
    public void testDeserializeActionWithDestructiveRequiresName() {
        final NodeInfoAction action = fromJson("{\"destructive_requires_name\":\"true\"}");
        assertEquals("true", action.destructiveRequiresName());
    }

    @Test
    public void testBuildWithoutDestructiveRequiresName() {
        final NodeInfoAction action = NodeInfoAction.builder().build();
        assertNull(action.destructiveRequiresName());
        assertEquals("{}", toJson(action));
    }

    @Test
    public void testBuildWithDestructiveRequiresName() {
        final NodeInfoAction action = NodeInfoAction.builder().destructiveRequiresName("true").build();
        assertEquals("true", action.destructiveRequiresName());
        assertEquals("{\"destructive_requires_name\":\"true\"}", toJson(action));
    }
}
