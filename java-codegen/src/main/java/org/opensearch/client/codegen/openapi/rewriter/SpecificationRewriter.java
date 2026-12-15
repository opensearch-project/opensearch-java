/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

package org.opensearch.client.codegen.openapi.rewriter;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.function.Function;
import javax.annotation.Nonnull;
import org.opensearch.client.codegen.openapi.OpenApiComponents;
import org.opensearch.client.codegen.openapi.OpenApiSchema;
import org.opensearch.client.codegen.openapi.OpenApiSchemaFormat;
import org.opensearch.client.codegen.openapi.OpenApiSchemaType;
import org.opensearch.client.codegen.openapi.OpenApiSpecification;
import org.opensearch.client.codegen.openapi.reference.RelativeRef;
import org.opensearch.client.codegen.openapi.walker.OpenApiVisitor;
import org.opensearch.client.codegen.openapi.walker.OpenApiWalker;
import org.opensearch.client.codegen.transformer.overrides.Overrides;
import org.opensearch.client.codegen.utils.Maps;

public final class SpecificationRewriter {
    @Nonnull
    public static OpenApiSpecification rewrite(@Nonnull OpenApiSpecification specification, @Nonnull Overrides overrides) {
        addDynamicTypeProperty(specification);

        var visitorChain = new ArrayList<Function<OpenApiWalker, OpenApiVisitor>>();

        visitorChain.add(w -> new ExtendsAllOfRewritingVisitor());
        visitorChain.add(w -> new OneOfAllExtendsInvertingVisitor());
        visitorChain.add(TypeDeterminingVisitor::new);
        visitorChain.add(w -> new ObjectFlatteningVisitor(overrides, w));
        visitorChain.add(w -> new ResponseSchemaVisitor());
        visitorChain.add(GenericLabelingVisitor::new);

        for (var visitorFactory : visitorChain) {
            var walker = new OpenApiWalker();
            var visitor = visitorFactory.apply(walker);
            specification = walker.walkSpecification(specification, visitor);
        }

        patchSpecification(specification);

        return specification;
    }

    private static final String PROPERTY_SCHEMA = "_common.mapping___Property";
    private static final String DYNAMIC_PROPERTY_SCHEMA = "_common.mapping___DynamicProperty";
    private static final Set<OpenApiSchemaType> STRING = Set.of(OpenApiSchemaType.String);
    private static final Set<OpenApiSchemaType> BOOLEAN = Set.of(OpenApiSchemaType.Boolean);

    /**
     * Adds the {@code {dynamic_type}} variant to the {@code Property} union.
     * <p>
     * In a dynamic template, {@code "type": "{dynamic_type}"} is a placeholder that OpenSearch replaces with the type detected for each new
     * field. The upstream OpenAPI specification has no schema for it, so {@code Property} cannot represent such a mapping. The variant
     * carries the mapping parameters that are common to the types a template can resolve to.
     * <p>
     * This runs before the specification is rewritten, so that the schema takes part in the usual {@code allOf}/{@code oneOf} processing,
     * and it is a no-op once the upstream specification defines the schema itself. That keeps the variant intact when the committed
     * specification is refreshed with {@code :java-codegen:downloadLatestSpec}.
     *
     * @see <a href="https://github.com/opensearch-project/opensearch-java/issues/585">opensearch-java#585</a>
     */
    private static void addDynamicTypeProperty(OpenApiSpecification specification) {
        specification.getComponents().ifPresent(components -> components.getSchemas().ifPresent(schemas -> {
            var property = schemas.get(PROPERTY_SCHEMA);
            if (property == null || schemas.containsKey(DYNAMIC_PROPERTY_SCHEMA) || property.getOneOf().isEmpty()) {
                return;
            }

            var dynamicProperty = OpenApiSchema.builder()
                .withAllOf(
                    a -> a.with(b -> b.with$ref(RelativeRef.parse("#/components/schemas/_common.mapping___DocValuesPropertyBase")))
                        .with(
                            b -> b.withTypes(t -> t.with(OpenApiSchemaType.Object))
                                .withProperties(
                                    p -> p.with("analyzer", x -> x.withTypes(STRING))
                                        .with(
                                            "boost",
                                            x -> x.withTypes(t -> t.with(OpenApiSchemaType.Number)).withFormat(OpenApiSchemaFormat.Double)
                                        )
                                        .with("coerce", x -> x.withTypes(BOOLEAN))
                                        .with("eager_global_ordinals", x -> x.withTypes(BOOLEAN))
                                        .with("fielddata", x -> x.withTypes(BOOLEAN))
                                        .with("format", x -> x.withTypes(STRING))
                                        .with("ignore_malformed", x -> x.withTypes(BOOLEAN))
                                        .with("index", x -> x.withTypes(BOOLEAN))
                                        .with("normalizer", x -> x.withTypes(STRING))
                                        .with("norms", x -> x.withTypes(BOOLEAN))
                                        .with("search_analyzer", x -> x.withTypes(STRING))
                                        .with("search_quote_analyzer", x -> x.withTypes(STRING))
                                        .with("type", x -> x.withTypes(STRING).withEnums(e -> e.with("{dynamic_type}")))
                                )
                                .withRequired(r -> r.with("type"))
                        )
                )
                .build();

            var oneOf = new ArrayList<>(property.getOneOf().orElseThrow());
            oneOf.add(OpenApiSchema.builder().with$ref(RelativeRef.parse("#/components/schemas/" + DYNAMIC_PROPERTY_SCHEMA)).build());
            property.setOneOf(oneOf);

            var patched = new LinkedHashMap<>(schemas);
            patched.put(DYNAMIC_PROPERTY_SCHEMA, dynamicProperty);
            components.setSchemas(patched);
        }));
    }

    private static void patchSpecification(OpenApiSpecification specification) {
        OpenApiSchema additionalProperties = OpenApiSchema.builder()
            .withDescription("Nested aggregations.")
            .withTitle("aggregations")
            .with$ref(RelativeRef.parse("#/components/schemas/_common.aggregations___Aggregate"))
            .build();

        // TODO: Workaround difficulty in representing the MultiBucketBase nested aggregations in the upstream OpenAPI specification
        specification.getComponents().flatMap(OpenApiComponents::getSchemas).ifPresent(schemas -> {
            Maps.tryGet(schemas, "_common.aggregations___MultiBucketBase").ifPresent(s -> s.setAdditionalProperties(additionalProperties));
            Maps.tryGet(schemas, "_common.aggregations___SingleBucketAggregateBase")
                .ifPresent(s -> s.setAdditionalProperties(additionalProperties));
        });
    }
}
