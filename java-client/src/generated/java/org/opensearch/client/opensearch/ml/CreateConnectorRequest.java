/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * The OpenSearch Contributors require contributions made to
 * this file be licensed under the Apache-2.0 license or a
 * compatible open source license.
 */

//----------------------------------------------------
// THIS CODE IS GENERATED. MANUAL EDITS WILL BE LOST.
//----------------------------------------------------

package org.opensearch.client.opensearch.ml;

import jakarta.json.stream.JsonGenerator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.Generated;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.opensearch.client.json.JsonpDeserializable;
import org.opensearch.client.json.JsonpDeserializer;
import org.opensearch.client.json.JsonpMapper;
import org.opensearch.client.json.ObjectBuilderDeserializer;
import org.opensearch.client.json.ObjectDeserializer;
import org.opensearch.client.json.PlainJsonSerializable;
import org.opensearch.client.opensearch._types.ErrorResponse;
import org.opensearch.client.opensearch._types.RequestBase;
import org.opensearch.client.transport.Endpoint;
import org.opensearch.client.transport.endpoints.SimpleEndpoint;
import org.opensearch.client.util.ApiTypeHelper;
import org.opensearch.client.util.CopyableBuilder;
import org.opensearch.client.util.ObjectBuilder;
import org.opensearch.client.util.ToCopyableBuilder;

// typedef: ml.create_connector.Request

/**
 * Creates a standalone connector.
 */
@JsonpDeserializable
@Generated("org.opensearch.client.codegen.CodeGenerator")
public final class CreateConnectorRequest extends RequestBase
    implements
        PlainJsonSerializable,
        ToCopyableBuilder<CreateConnectorRequest.Builder, CreateConnectorRequest> {

    @Nonnull
    private final List<Action> actions;

    @Nullable
    private final ClientConfig clientConfig;

    @Nonnull
    private final Credential credential;

    @Nonnull
    private final String description;

    @Nonnull
    private final String name;

    @Nonnull
    private final Parameters parameters;

    @Nonnull
    private final ConnectorProtocol protocol;

    @Nullable
    private final String provisionedBy;

    private final int version;

    // ---------------------------------------------------------------------------------------------

    private CreateConnectorRequest(Builder builder) {
        super(builder);
        this.actions = ApiTypeHelper.unmodifiableRequired(builder.actions, this, "actions");
        this.clientConfig = builder.clientConfig;
        this.credential = ApiTypeHelper.requireNonNull(builder.credential, this, "credential");
        this.description = ApiTypeHelper.requireNonNull(builder.description, this, "description");
        this.name = ApiTypeHelper.requireNonNull(builder.name, this, "name");
        this.parameters = ApiTypeHelper.requireNonNull(builder.parameters, this, "parameters");
        this.protocol = ApiTypeHelper.requireNonNull(builder.protocol, this, "protocol");
        this.provisionedBy = builder.provisionedBy;
        this.version = ApiTypeHelper.requireNonNull(builder.version, this, "version");
    }

    public static CreateConnectorRequest of(Function<CreateConnectorRequest.Builder, ObjectBuilder<CreateConnectorRequest>> fn) {
        return fn.apply(new Builder()).build();
    }

    /**
     * Required - API name: {@code actions}
     */
    @Nonnull
    public final List<Action> actions() {
        return this.actions;
    }

    /**
     * API name: {@code client_config}
     */
    @Nullable
    public final ClientConfig clientConfig() {
        return this.clientConfig;
    }

    /**
     * Required - API name: {@code credential}
     */
    @Nonnull
    public final Credential credential() {
        return this.credential;
    }

    /**
     * Required - API name: {@code description}
     */
    @Nonnull
    public final String description() {
        return this.description;
    }

    /**
     * Required - API name: {@code name}
     */
    @Nonnull
    public final String name() {
        return this.name;
    }

    /**
     * Required - API name: {@code parameters}
     */
    @Nonnull
    public final Parameters parameters() {
        return this.parameters;
    }

    /**
     * Required - API name: {@code protocol}
     */
    @Nonnull
    public final ConnectorProtocol protocol() {
        return this.protocol;
    }

    /**
     * An optional attribution tag identifying the plugin or client that created the connector (for example, <code>flow-framework</code>).
     * Set at creation time only; ignored by the Update Connector API.
     * <p>
     * API name: {@code provisioned_by}
     * </p>
     */
    @Nullable
    public final String provisionedBy() {
        return this.provisionedBy;
    }

    /**
     * Required - API name: {@code version}
     */
    public final int version() {
        return this.version;
    }

    /**
     * Serialize this object to JSON.
     */
    @Override
    public void serialize(JsonGenerator generator, JsonpMapper mapper) {
        generator.writeStartObject();
        serializeInternal(generator, mapper);
        generator.writeEnd();
    }

    protected void serializeInternal(JsonGenerator generator, JsonpMapper mapper) {
        generator.writeKey("actions");
        generator.writeStartArray();
        for (Action item0 : this.actions) {
            item0.serialize(generator, mapper);
        }
        generator.writeEnd();

        if (this.clientConfig != null) {
            generator.writeKey("client_config");
            this.clientConfig.serialize(generator, mapper);
        }

        generator.writeKey("credential");
        this.credential.serialize(generator, mapper);

        generator.writeKey("description");
        generator.write(this.description);

        generator.writeKey("name");
        generator.write(this.name);

        generator.writeKey("parameters");
        this.parameters.serialize(generator, mapper);

        generator.writeKey("protocol");
        this.protocol.serialize(generator, mapper);

        if (this.provisionedBy != null) {
            generator.writeKey("provisioned_by");
            generator.write(this.provisionedBy);
        }

        generator.writeKey("version");
        generator.write(this.version);
    }

    // ---------------------------------------------------------------------------------------------

    @Override
    @Nonnull
    public Builder toBuilder() {
        return new Builder(this);
    }

    @Nonnull
    public static Builder builder() {
        return new Builder();
    }

    /**
     * Builder for {@link CreateConnectorRequest}.
     */
    public static class Builder extends RequestBase.AbstractBuilder<Builder> implements CopyableBuilder<Builder, CreateConnectorRequest> {
        private List<Action> actions;
        @Nullable
        private ClientConfig clientConfig;
        private Credential credential;
        private String description;
        private String name;
        private Parameters parameters;
        private ConnectorProtocol protocol;
        @Nullable
        private String provisionedBy;
        private Integer version;

        public Builder() {}

        private Builder(CreateConnectorRequest o) {
            super(o);
            this.actions = _listCopy(o.actions);
            this.clientConfig = o.clientConfig;
            this.credential = o.credential;
            this.description = o.description;
            this.name = o.name;
            this.parameters = o.parameters;
            this.protocol = o.protocol;
            this.provisionedBy = o.provisionedBy;
            this.version = o.version;
        }

        private Builder(Builder o) {
            super(o);
            this.actions = _listCopy(o.actions);
            this.clientConfig = o.clientConfig;
            this.credential = o.credential;
            this.description = o.description;
            this.name = o.name;
            this.parameters = o.parameters;
            this.protocol = o.protocol;
            this.provisionedBy = o.provisionedBy;
            this.version = o.version;
        }

        @Override
        @Nonnull
        public Builder copy() {
            return new Builder(this);
        }

        @Override
        @Nonnull
        protected Builder self() {
            return this;
        }

        /**
         * Required - API name: {@code actions}
         *
         * <p>
         * Adds all elements of <code>list</code> to <code>actions</code>.
         * </p>
         */
        @Nonnull
        public final Builder actions(List<Action> list) {
            this.actions = _listAddAll(this.actions, list);
            return this;
        }

        /**
         * Required - API name: {@code actions}
         *
         * <p>
         * Adds one or more values to <code>actions</code>.
         * </p>
         */
        @Nonnull
        public final Builder actions(Action value, Action... values) {
            this.actions = _listAdd(this.actions, value, values);
            return this;
        }

        /**
         * Required - API name: {@code actions}
         *
         * <p>
         * Adds a value to <code>actions</code> using a builder lambda.
         * </p>
         */
        @Nonnull
        public final Builder actions(Function<Action.Builder, ObjectBuilder<Action>> fn) {
            return actions(fn.apply(new Action.Builder()).build());
        }

        /**
         * API name: {@code client_config}
         */
        @Nonnull
        public final Builder clientConfig(@Nullable ClientConfig value) {
            this.clientConfig = value;
            return this;
        }

        /**
         * API name: {@code client_config}
         */
        @Nonnull
        public final Builder clientConfig(Function<ClientConfig.Builder, ObjectBuilder<ClientConfig>> fn) {
            return clientConfig(fn.apply(new ClientConfig.Builder()).build());
        }

        /**
         * Required - API name: {@code credential}
         */
        @Nonnull
        public final Builder credential(Credential value) {
            this.credential = value;
            return this;
        }

        /**
         * Required - API name: {@code credential}
         */
        @Nonnull
        public final Builder credential(Function<Credential.Builder, ObjectBuilder<Credential>> fn) {
            return credential(fn.apply(new Credential.Builder()).build());
        }

        /**
         * Required - API name: {@code description}
         */
        @Nonnull
        public final Builder description(String value) {
            this.description = value;
            return this;
        }

        /**
         * Required - API name: {@code name}
         */
        @Nonnull
        public final Builder name(String value) {
            this.name = value;
            return this;
        }

        /**
         * Required - API name: {@code parameters}
         */
        @Nonnull
        public final Builder parameters(Parameters value) {
            this.parameters = value;
            return this;
        }

        /**
         * Required - API name: {@code parameters}
         */
        @Nonnull
        public final Builder parameters(Function<Parameters.Builder, ObjectBuilder<Parameters>> fn) {
            return parameters(fn.apply(new Parameters.Builder()).build());
        }

        /**
         * Required - API name: {@code protocol}
         */
        @Nonnull
        public final Builder protocol(ConnectorProtocol value) {
            this.protocol = value;
            return this;
        }

        /**
         * An optional attribution tag identifying the plugin or client that created the connector (for example,
         * <code>flow-framework</code>). Set at creation time only; ignored by the Update Connector API.
         * <p>
         * API name: {@code provisioned_by}
         * </p>
         */
        @Nonnull
        public final Builder provisionedBy(@Nullable String value) {
            this.provisionedBy = value;
            return this;
        }

        /**
         * Required - API name: {@code version}
         */
        @Nonnull
        public final Builder version(int value) {
            this.version = value;
            return this;
        }

        /**
         * Builds a {@link CreateConnectorRequest}.
         *
         * @throws NullPointerException if some of the required fields are null.
         */
        @Override
        @Nonnull
        public CreateConnectorRequest build() {
            _checkSingleUse();

            return new CreateConnectorRequest(this);
        }
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Json deserializer for {@link CreateConnectorRequest}
     */
    public static final JsonpDeserializer<CreateConnectorRequest> _DESERIALIZER = ObjectBuilderDeserializer.lazy(
        Builder::new,
        CreateConnectorRequest::setupCreateConnectorRequestDeserializer
    );

    protected static void setupCreateConnectorRequestDeserializer(ObjectDeserializer<CreateConnectorRequest.Builder> op) {
        op.add(Builder::actions, JsonpDeserializer.arrayDeserializer(Action._DESERIALIZER), "actions");
        op.add(Builder::clientConfig, ClientConfig._DESERIALIZER, "client_config");
        op.add(Builder::credential, Credential._DESERIALIZER, "credential");
        op.add(Builder::description, JsonpDeserializer.stringDeserializer(), "description");
        op.add(Builder::name, JsonpDeserializer.stringDeserializer(), "name");
        op.add(Builder::parameters, Parameters._DESERIALIZER, "parameters");
        op.add(Builder::protocol, ConnectorProtocol._DESERIALIZER, "protocol");
        op.add(Builder::provisionedBy, JsonpDeserializer.stringDeserializer(), "provisioned_by");
        op.add(Builder::version, JsonpDeserializer.integerDeserializer(), "version");
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Endpoint "{@code ml.create_connector}".
     */
    public static final Endpoint<CreateConnectorRequest, CreateConnectorResponse, ErrorResponse> _ENDPOINT = new SimpleEndpoint<>(
        // Request method
        request -> "POST",
        // Request path
        request -> "/_plugins/_ml/connectors/_create",
        // Request parameters
        request -> {
            Map<String, String> params = new HashMap<>();
            request.applyQueryParameters(params);
            return params;
        },
        SimpleEndpoint.emptyMap(),
        true,
        CreateConnectorResponse._DESERIALIZER
    );

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.actions.hashCode();
        result = 31 * result + Objects.hashCode(this.clientConfig);
        result = 31 * result + this.credential.hashCode();
        result = 31 * result + this.description.hashCode();
        result = 31 * result + this.name.hashCode();
        result = 31 * result + this.parameters.hashCode();
        result = 31 * result + this.protocol.hashCode();
        result = 31 * result + Objects.hashCode(this.provisionedBy);
        result = 31 * result + Integer.hashCode(this.version);
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || this.getClass() != o.getClass()) return false;
        CreateConnectorRequest other = (CreateConnectorRequest) o;
        return this.actions.equals(other.actions)
            && Objects.equals(this.clientConfig, other.clientConfig)
            && this.credential.equals(other.credential)
            && this.description.equals(other.description)
            && this.name.equals(other.name)
            && this.parameters.equals(other.parameters)
            && this.protocol.equals(other.protocol)
            && Objects.equals(this.provisionedBy, other.provisionedBy)
            && this.version == other.version;
    }
}
