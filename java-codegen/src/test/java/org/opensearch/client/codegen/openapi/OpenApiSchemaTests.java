/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.codegen.openapi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.swagger.v3.parser.OpenAPIV3Parser;
import io.swagger.v3.parser.core.models.ParseOptions;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;
import org.junit.jupiter.api.Test;

public class OpenApiSchemaTests {
    @Test
    public void allowsNull_withPlainArrayType_shouldReturnFalse() {
        var schema = OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Array)).build();
        assertFalse(schema.allowsNull());
    }

    @Test
    public void allowsNull_withTypeIncludingNull_shouldReturnTrue() {
        // e.g. `type: [array, 'null']` -- peer_certificates_list's own shape.
        var schema = OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Array, OpenApiSchemaType.Null)).build();
        assertTrue(schema.allowsNull());
    }

    @Test
    public void allowsNull_withOneOfContainingNullVariant_shouldReturnTrue() {
        // e.g. ism_template's shape: oneOf: [single object, 'null', array of objects].
        var nullVariant = OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Null)).build();
        var arrayVariant = OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Array)).build();
        var schema = OpenApiSchema.builder().withOneOf(List.of(arrayVariant, nullVariant)).build();
        assertTrue(schema.allowsNull());
    }

    @Test
    public void allowsNull_withOneOfNotContainingNullVariant_shouldReturnFalse() {
        var stringVariant = OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.String)).build();
        var arrayVariant = OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Array)).build();
        var schema = OpenApiSchema.builder().withOneOf(List.of(arrayVariant, stringVariant)).build();
        assertFalse(schema.allowsNull());
    }

    @Test
    public void allowsNull_withAnyOfContainingNullVariant_shouldReturnTrue() {
        var nullVariant = OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Null)).build();
        var stringVariant = OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.String)).build();
        var schema = OpenApiSchema.builder().withAnyOf(List.of(stringVariant, nullVariant)).build();
        assertTrue(schema.allowsNull());
    }

    private static OpenApiSchema object(Map<String, OpenApiSchema> properties, Set<String> required, @Nullable String title) {
        return OpenApiSchema.builder()
            .withTypes(Set.of(OpenApiSchemaType.Object))
            .withProperties(properties)
            .withRequired(required)
            .withTitle(title)
            .build();
    }

    private static OpenApiSchema singleRequiredProperty(String name) {
        return object(Map.of(name, OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.String)).build()), Set.of(name), null);
    }

    // TermsLookup as normalized by opensearch-api-specification#1291: the object's fields in one `allOf` member and
    // "exactly one of id/query" as a `oneOf` in the other.
    private static OpenApiSchema termsLookupShape(@Nullable String unionKind) {
        var fields = object(
            Map.of(
                "index",
                OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.String)).build(),
                "id",
                OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.String)).build(),
                "path",
                OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.String)).build(),
                "query",
                OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Object)).build()
            ),
            Set.of("index", "path"),
            null
        );
        var exactlyOneOf = OpenApiSchema.builder()
            .withOneOf(List.of(singleRequiredProperty("id"), singleRequiredProperty("query")))
            .withUnionKind(unionKind)
            .build();
        return OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Object)).withAllOf(List.of(fields, exactlyOneOf)).build();
    }

    @Test
    public void isTaggedUnion_withPresenceUnionMember_shouldReturnFalse() {
        var schema = termsLookupShape("presence");
        assertFalse(schema.isTaggedUnion());
        assertFalse(schema.getAllOf().orElseThrow().get(1).isTaggedUnion());
    }

    @Test
    public void isTaggedUnion_withUnlabeledSingleKeyOneOfMember_shouldReturnTrue() {
        // Without the label the single-required-key branches look like wrapper keys, as before.
        assertTrue(termsLookupShape(null).isTaggedUnion());
    }

    @Test
    public void isTaggedUnion_withPresenceAnyOf_shouldReturnFalse() {
        var schema = OpenApiSchema.builder()
            .withAnyOf(List.of(object(Map.of(), Set.of("memory"), "memory"), object(Map.of(), Set.of("cpu"), "cpu")))
            .withUnionKind("presence")
            .build();
        assertFalse(schema.isTaggedUnion());
    }

    @Test
    public void isTaggedUnion_withTaggedUnionMember_shouldReturnTrue() {
        var fields = object(Map.of("boost", OpenApiSchema.builder().withTypes(Set.of(OpenApiSchemaType.Number)).build()), Set.of(), null);
        var variants = OpenApiSchema.builder()
            .withOneOf(List.of(object(Map.of(), Set.of(), "first"), object(Map.of(), Set.of(), "second")))
            .withUnionKind("tagged")
            .build();
        var schema = OpenApiSchema.builder().withAllOf(List.of(fields, variants)).build();
        assertTrue(schema.isTaggedUnion());
    }

    @Test
    public void isTaggedUnion_withContainerUnion_shouldReturnTrue() {
        var schema = OpenApiSchema.builder()
            .withOneOf(List.of(singleRequiredProperty("match"), singleRequiredProperty("term")))
            .withUnionKind("container")
            .build();
        assertTrue(schema.isTaggedUnion());
        assertTrue(schema.isExternallyTaggedUnion());
    }

    @Test
    public void unionKind_shouldBeReadFromSpecExtensionAndSurviveCloning() {
        var yaml = String.join(
            "\n",
            "openapi: 3.1.0",
            "info: {title: test, version: '1'}",
            "paths: {}",
            "components:",
            "  schemas:",
            "    TermsLookup:",
            "      type: object",
            "      allOf:",
            "        - type: object",
            "          properties:",
            "            id: {type: string}",
            "            query: {type: object}",
            "        - oneOf:",
            "            - {type: object, properties: {id: {type: string}}, required: [id]}",
            "            - {type: object, properties: {query: {type: object}}, required: [query]}",
            "          x-union-kind: presence",
            ""
        );
        var openApi = new OpenAPIV3Parser().readContents(yaml, null, new ParseOptions()).getOpenAPI();
        var schema = new OpenApiSchema(openApi.getComponents().getSchemas().get("TermsLookup"));

        var member = schema.getAllOf().orElseThrow().get(1);
        assertEquals(Optional.of("presence"), member.getUnionKind());
        assertTrue(member.isPresenceUnion());
        assertEquals(Optional.of("presence"), member.clone().getUnionKind());
        assertFalse(schema.isTaggedUnion());
        assertFalse(schema.clone().isTaggedUnion());
    }
}
