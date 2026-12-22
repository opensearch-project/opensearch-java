/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.opensearch.model;

import jakarta.json.stream.JsonParser;
import java.io.StringReader;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.junit.Test;
import org.opensearch.client.json.JsonData;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.opensearch._types.aggregations.Aggregate;
import org.opensearch.client.opensearch._types.analysis.Analyzer;
import org.opensearch.client.opensearch._types.analysis.CharFilterDefinition;
import org.opensearch.client.opensearch._types.analysis.TokenFilterDefinition;
import org.opensearch.client.opensearch._types.analysis.TokenizerDefinition;
import org.opensearch.client.opensearch._types.mapping.Property;
import org.opensearch.client.opensearch._types.mapping.TypeMapping;
import org.opensearch.client.opensearch._types.query_dsl.Query;
import org.opensearch.client.opensearch.core.SearchResponse;
import org.opensearch.client.opensearch.indices.IndexSettingsAnalysis;
import org.opensearch.client.util.TaggedUnion;

/**
 * Tests that unknown/plugin-provided aggregation types deserialize into the {@code _Custom} variant
 * instead of throwing or silently dropping data.
 */
public class CustomVariantTest extends ModelTestCase {

    @Test
    public void testUnknownAggregationTypeDeserializesToCustomVariant() {
        // A response containing a fictional "my_plugin_agg" typed-key aggregation
        String json = "{\"took\":1,\"timed_out\":false,"
            + "\"_shards\":{\"total\":1,\"successful\":1,\"skipped\":0,\"failed\":0},"
            + "\"hits\":{\"total\":{\"value\":0,\"relation\":\"eq\"},\"hits\":[]},"
            + "\"aggregations\":{\"my_plugin_agg#foo\":{\"custom_field\":42,\"label\":\"hello\"}}}";

        JsonParser parser = mapper.jsonProvider().createParser(new StringReader(json));
        SearchResponse<Object> response = SearchResponse._DESERIALIZER.deserialize(parser, mapper);

        Map<String, Aggregate> aggs = response.aggregations();
        assertTrue("aggregation 'foo' should be present", aggs.containsKey("foo"));

        Aggregate agg = aggs.get("foo");
        assertEquals(Aggregate.Kind._Custom, agg._kind());
        assertTrue(agg._isCustom());
        assertEquals("my_plugin_agg", agg._customKind());

        // The raw data is accessible and contains the original payload
        JsonData data = agg._custom();
        assertNotNull(data);
        assertEquals(42, data.toJson().asJsonObject().getInt("custom_field"));
        assertEquals("hello", data.toJson().asJsonObject().getString("label"));
    }

    @Test
    public void testCustomVariantSerializesRoundTrip() {
        // Build a custom variant programmatically
        Aggregate agg = new Aggregate.Builder()._custom("my_plugin_agg", JsonData.of(Map.of("x", 1))).build();

        assertTrue(agg._isCustom());
        assertEquals("my_plugin_agg", agg._customKind());

        // Serialize and verify it produces JSON
        String json = toJson(agg);
        assertNotNull(json);
        assertTrue("serialized JSON should contain the payload", json.contains("\"x\""));
    }

    @Test
    public void testKnownAggregationTypeStillWorks() {
        // Sanity: a known type (avg) still deserializes normally
        String json = "{\"took\":1,\"timed_out\":false,"
            + "\"_shards\":{\"total\":1,\"successful\":1,\"skipped\":0,\"failed\":0},"
            + "\"hits\":{\"total\":{\"value\":0,\"relation\":\"eq\"},\"hits\":[]},"
            + "\"aggregations\":{\"avg#bar\":{\"value\":3.14}}}";

        SearchResponse<Object> response = fromJson(
            json,
            SearchResponse.createSearchResponseDeserializer(JsonpDeserializer.of(Object.class))
        );

        Aggregate agg = response.aggregations().get("bar");
        assertEquals(Aggregate.Kind.Avg, agg._kind());
        assertFalse(agg._isCustom());
        assertNull(agg._customKind());
        assertEquals(3.14, agg.avg().value(), 0.001);
    }

    @Test
    public void testCustomAggregateTypedKeysRoundTrip() {
        // Simulates a typed-keys response with a custom aggregation, then re-serializes
        String json = "{\"took\":1,\"timed_out\":false,"
            + "\"_shards\":{\"total\":1,\"successful\":1,\"skipped\":0,\"failed\":0},"
            + "\"hits\":{\"total\":{\"value\":0,\"relation\":\"eq\"},\"hits\":[]},"
            + "\"aggregations\":{\"my_plugin_agg#metric\":{\"score\":99}}}";

        SearchResponse<Object> response = fromJson(
            json,
            SearchResponse.createSearchResponseDeserializer(JsonpDeserializer.of(Object.class))
        );

        // Round-trip: serialize the response back to JSON
        String reserialized = toJson(response);
        // The typed-key format must use the custom type name, not "null"
        assertTrue("typed-key must contain custom type name", reserialized.contains("my_plugin_agg#metric"));
        assertTrue("payload must survive round-trip", reserialized.contains("\"score\""));
    }

    @Test
    public void testCustomQueryVariantRoundTrip() {
        // An internally-tagged query with a plugin-provided type
        String json = "{\"my_plugin_query\":{\"param\":\"value\"}}";

        Query query = fromJson(json, Query._DESERIALIZER);

        assertTrue(query._isCustom());
        assertEquals("my_plugin_query", query._customKind());
        assertNotNull(query._custom());

        // Round-trip serialization
        String reserialized = toJson(query);
        assertTrue("must contain custom type key", reserialized.contains("\"my_plugin_query\""));
        assertTrue("must contain payload", reserialized.contains("\"param\""));
    }

    @Test
    public void testCustomVariantEquality() {
        Aggregate a = new Aggregate.Builder()._custom("type_a", JsonData.of(Map.of("x", 1))).build();
        Aggregate b = new Aggregate.Builder()._custom("type_a", JsonData.of(Map.of("x", 1))).build();
        Aggregate c = new Aggregate.Builder()._custom("type_b", JsonData.of(Map.of("x", 1))).build();

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertNotEquals(a, c); // different _customKind
    }

    // Unions whose variant name is in a "type" field of the object, rather than being the key that holds it
    private static final List<JsonpDeserializer<? extends TaggedUnion<?, ?>>> TYPE_FIELD_UNIONS = List.of(
        Property._DESERIALIZER,
        Analyzer._DESERIALIZER,
        CharFilterDefinition._DESERIALIZER,
        TokenFilterDefinition._DESERIALIZER,
        TokenizerDefinition._DESERIALIZER
    );

    @Test
    public void testCustomTypeFieldVariantRoundTrip() {
        for (String json : List.of("{\"type\":\"my_type\",\"dims\":3}", "{\"nested\":{\"type\":\"other\"},\"type\":\"my_type\"}")) {
            for (JsonpDeserializer<? extends TaggedUnion<?, ?>> deserializer : TYPE_FIELD_UNIONS) {
                TaggedUnion<?, ?> union = fromJson(json, deserializer);

                assertEquals("_Custom", union._kind().name());
                assertEquals("my_type", union._customKind());
                assertEquals(json, toJson(union));
            }
        }
    }

    @Test
    public void testCustomTypeFieldVariantWithLenientJackson3Mapper() {
        // Jackson 3 has its own look-ahead code, and this mapper ignores unknown fields
        JsonpMapper jackson3 = new org.opensearch.client.json.jackson3.JacksonJsonpMapper();
        assertTrue(jackson3.ignoreUnknownFields());
        String json = "{\"type\":\"my_type\",\"dims\":3}";

        Property property = fromJson(json, Property.class, jackson3);

        assertEquals("my_type", property._customKind());
        assertEquals(json, toJson(property, jackson3));
        assertEquals(json, toJson(Property.of(b -> b._custom("my_type", JsonData.of(Map.of("dims", 3)))), jackson3));
    }

    @Test
    public void testCustomTypeFieldVariantsBesideBuiltInOnes() {
        // Reading must resume at the right place after a custom variant
        String mapping = "{\"properties\":{\"a\":{\"type\":\"my_type\",\"dims\":3},\"b\":{\"type\":\"keyword\"}}}";
        TypeMapping typeMapping = fromJson(mapping, TypeMapping._DESERIALIZER);
        assertTrue(typeMapping.properties().get("a")._isCustom());
        assertTrue(typeMapping.properties().get("b").isKeyword());
        assertSameJson(mapping, toJson(typeMapping));

        String analysis = "{\"analyzer\":{\"a\":{\"type\":\"my_type\",\"x\":1},\"b\":{\"type\":\"keyword\"}},"
            + "\"char_filter\":{\"a\":{\"type\":\"my_type\",\"x\":1},\"b\":{\"type\":\"html_strip\"}},"
            + "\"filter\":{\"a\":{\"type\":\"my_type\",\"x\":1},\"b\":{\"type\":\"lowercase\"}},"
            + "\"tokenizer\":{\"a\":{\"type\":\"my_type\",\"x\":1},\"b\":{\"type\":\"whitespace\"}}}";
        assertSameJson(analysis, toJson(fromJson(analysis, IndexSettingsAnalysis._DESERIALIZER)));
    }

    @Test
    public void testPropertyWithoutTypeIsStillAnObject() {
        Property property = fromJson("{\"properties\":{\"a\":{\"type\":\"my_type\"}}}", Property._DESERIALIZER);

        assertTrue(property.isObject());
        assertTrue(property.object().properties().get("a")._isCustom());
    }

    @Test
    public void testCustomTypeFieldVariantIsWrittenWithItsType() {
        List<Function<JsonData, TaggedUnion<?, ?>>> builders = List.of(
            data -> Property.of(b -> b._custom("my_type", data)),
            data -> Analyzer.of(b -> b._custom("my_type", data)),
            data -> CharFilterDefinition.of(b -> b._custom("my_type", data)),
            data -> TokenFilterDefinition.of(b -> b._custom("my_type", data)),
            data -> TokenizerDefinition.of(b -> b._custom("my_type", data))
        );
        for (Function<JsonData, TaggedUnion<?, ?>> builder : builders) {
            assertEquals("{\"type\":\"my_type\",\"dims\":3}", toJson(builder.apply(JsonData.of(Map.of("dims", 3)))));
            // A type already in the data is kept, so that data read from the server is written back unchanged
            assertEquals("{\"type\":\"in_data\"}", toJson(builder.apply(JsonData.of(Map.of("type", "in_data")))));
        }
    }

    private void assertSameJson(String expected, String actual) {
        assertEquals(fromJson(expected, JsonData._DESERIALIZER).toJson(), fromJson(actual, JsonData._DESERIALIZER).toJson());
    }
}
