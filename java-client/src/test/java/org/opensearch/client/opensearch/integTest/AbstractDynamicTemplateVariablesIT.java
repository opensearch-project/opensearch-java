/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.opensearch.integTest;

import jakarta.json.stream.JsonParser;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.jackson.JacksonJsonpMapper;
import org.opensearch.client.opensearch._types.Refresh;
import org.opensearch.client.opensearch._types.mapping.DynamicTemplate;
import org.opensearch.client.opensearch._types.mapping.Property;
import org.opensearch.client.opensearch._types.mapping.TypeMapping;
import org.opensearch.client.opensearch.indices.GetMappingResponse;

/**
 * End-to-end tests for dynamic template variables, see
 * https://github.com/opensearch-project/opensearch-java/issues/585
 */
public abstract class AbstractDynamicTemplateVariablesIT extends OpenSearchJavaClientTestCase {

    private static TypeMapping parseMappingJson(final String json) {
        final JsonpMapper mapper = new JacksonJsonpMapper();
        try (final JsonParser parser = mapper.jsonProvider().createParser(new StringReader(json))) {
            return mapper.deserialize(parser, TypeMapping.class);
        }
    }

    private static DynamicTemplate template(final TypeMapping mapping, final String name) {
        return mapping.dynamicTemplates().stream().filter(t -> t.containsKey(name)).findFirst().map(t -> t.get(name)).orElse(null);
    }

    @Test
    public void dynamicTypeVariableIsAppliedByServerAndDeserializedByClient() throws IOException {
        final String index = "dynamic-template-variable-type";
        final String templateJson = """
            {
              "dynamic_templates": [
                {
                  "typed": {
                    "match": "*",
                    "mapping": {
                      "type": "{dynamic_type}",
                      "store": true
                    }
                  }
                }
              ]
            }
            """;

        // The mapping JSON from the issue is parsed by the client itself.
        final TypeMapping requestMapping = parseMappingJson(templateJson);
        assertEquals(Property.Kind.DynamicType, template(requestMapping, "typed").mapping()._kind());

        assertTrue(javaClient().indices().create(c -> c.index(index).mappings(requestMapping)).acknowledged());

        final Map<String, Object> document = new HashMap<>();
        document.put("title", "hello");
        document.put("count", 5);
        document.put("price", 1.5);
        document.put("flag", true);
        document.put("obj", Map.of("a", 1));
        assertEquals("Created", javaClient().index(i -> i.index(index).id("1").document(document).refresh(Refresh.True)).result().name());

        final GetMappingResponse response = javaClient().indices().getMapping(m -> m.index(index));
        final TypeMapping serverMapping = response.result().get(index).mappings();

        // The template itself is returned with the placeholder and parsed as the new variant.
        final DynamicTemplate returnedTemplate = template(serverMapping, "typed");
        assertNotNull(returnedTemplate);
        assertEquals(Property.Kind.DynamicType, returnedTemplate.mapping()._kind());
        assertEquals(Boolean.TRUE, returnedTemplate.mapping().dynamicType().store());

        // The server substituted {dynamic_type} with the detected type of each new field.
        final Map<String, Property> properties = serverMapping.properties();
        assertEquals(Property.Kind.Text, properties.get("title")._kind());
        assertEquals(Property.Kind.Long, properties.get("count")._kind());
        assertEquals(Property.Kind.Float, properties.get("price")._kind());
        assertEquals(Property.Kind.Boolean, properties.get("flag")._kind());
        // ...and applied the template's parameter to the fields that support it.
        assertEquals(Boolean.TRUE, properties.get("count").long_().store());
        assertEquals(Boolean.TRUE, properties.get("price").float_().store());
        assertEquals(Boolean.TRUE, properties.get("flag").boolean_().store());
        assertEquals(Property.Kind.Long, properties.get("obj").object().properties().get("a")._kind());
    }

    @Test
    public void dynamicTypeVariableWithBuilder() throws IOException {
        final String index = "dynamic-template-variable-type-builder";

        assertTrue(
            javaClient().indices()
                .create(
                    c -> c.index(index)
                        .mappings(
                            m -> m.dynamicTemplates(
                                List.of(
                                    Map.of("typed", DynamicTemplate.of(t -> t.match("*").mapping(p -> p.dynamicType(d -> d.store(true)))))
                                )
                            )
                        )
                )
                .acknowledged()
        );

        javaClient().index(i -> i.index(index).id("1").document(Map.of("count", 7, "name", "x")).refresh(Refresh.True));

        final TypeMapping serverMapping = javaClient().indices().getMapping(m -> m.index(index)).result().get(index).mappings();
        assertEquals(Property.Kind.DynamicType, template(serverMapping, "typed").mapping()._kind());
        assertEquals(Property.Kind.Long, serverMapping.properties().get("count")._kind());
        assertEquals(Property.Kind.Text, serverMapping.properties().get("name")._kind());
    }

    @Test
    public void nameVariableInAnalyzer() throws IOException {
        final String index = "dynamic-template-variable-name";
        final String templateJson = """
            {
              "dynamic_templates": [
                {
                  "named": {
                    "match": "*_text",
                    "match_mapping_type": "string",
                    "mapping": {
                      "type": "text",
                      "analyzer": "{name}"
                    }
                  }
                }
              ]
            }
            """;

        javaClient().indices()
            .create(
                c -> c.index(index)
                    .settings(
                        s -> s.analysis(
                            a -> a.analyzer("desc_text", an -> an.custom(cu -> cu.tokenizer("standard")))
                                .analyzer("title_text", an -> an.custom(cu -> cu.tokenizer("standard")))
                        )
                    )
                    .mappings(parseMappingJson(templateJson))
            );

        javaClient().index(
            i -> i.index(index).id("1").document(Map.of("desc_text", "hello world", "title_text", "abc")).refresh(Refresh.True)
        );

        final TypeMapping serverMapping = javaClient().indices().getMapping(m -> m.index(index)).result().get(index).mappings();

        // The template keeps the placeholder in the response.
        assertEquals("{name}", template(serverMapping, "named").mapping().text().analyzer());
        // Each field got the analyzer named after the field.
        assertEquals("desc_text", serverMapping.properties().get("desc_text").text().analyzer());
        assertEquals("title_text", serverMapping.properties().get("title_text").text().analyzer());
    }
}
