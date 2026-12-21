/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.opensearch._types.mapping;

import static org.junit.Assert.assertEquals;

import org.junit.Ignore;
import org.junit.Test;
import org.opensearch.client.opensearch.model.ModelTestCase;

public class DynamicTemplateTest extends ModelTestCase {

    @Test
    @Ignore
    public void test() {
        DynamicTemplate dynamicTemplate = new DynamicTemplate.Builder().matchMappingType("long")
            .mapping(t -> t.integer(i -> i.docValues(false)))
            .build();
        assertEquals("{}", dynamicTemplate.toJsonString());
    }

    // https://github.com/opensearch-project/opensearch-java/issues/585
    @Test
    public void dynamicTypeVariableRoundTrip() {
        String json = "{\"mapping\":{\"type\":\"{dynamic_type}\",\"dynamic\":\"strict\"},\"match\":\"*\"}";

        DynamicTemplate template = fromJson(json, DynamicTemplate.class);

        assertEquals(Property.Kind.DynamicType, template.mapping()._kind());
        assertEquals(DynamicMapping.Strict, template.mapping().dynamicType().dynamic());
        assertEquals("*", template.match());
        assertEquals(json, toJson(template));
    }

    @Test
    public void dynamicTypeVariableBuilder() {
        DynamicTemplate template = DynamicTemplate.of(
            t -> t.match("*")
                .matchMappingType("string")
                .mapping(m -> m.dynamicType(d -> d.index(false).docValues(false).dynamic(DynamicMapping.Strict)))
        );

        checkJsonRoundtrip(
            template,
            "{\"mapping\":{\"type\":\"{dynamic_type}\",\"dynamic\":\"strict\",\"doc_values\":false,\"index\":false},"
                + "\"match\":\"*\",\"match_mapping_type\":\"string\"}"
        );
    }

    @Test
    public void nameVariableInStringParameters() {
        String json = "{\"mapping\":{\"type\":\"text\",\"analyzer\":\"{name}\"},\"match\":\"*_text\"}";

        DynamicTemplate template = fromJson(json, DynamicTemplate.class);

        assertEquals("{name}", template.mapping().text().analyzer());
        assertEquals(json, toJson(template));
    }

    @Test
    public void dynamicTypeVariableInTypeMapping() {
        String json = "{\"dynamic_templates\":[{\"strict_mappings\":{\"mapping\":{\"type\":\"{dynamic_type}\",\"dynamic\":\"strict\"},"
            + "\"match\":\"*\"}}]}";

        TypeMapping mapping = fromJson(json, TypeMapping.class);

        assertEquals(Property.Kind.DynamicType, mapping.dynamicTemplates().get(0).get("strict_mappings").mapping()._kind());
        assertEquals(json, toJson(mapping));
    }
}
