package io.kestra.webserver.services.ai.openai;

import java.time.Duration;

import io.kestra.webserver.services.ai.AiConfiguration;

import io.micronaut.core.annotation.Nullable;
import io.micronaut.core.bind.annotation.Bindable;

public record OpenAiConfiguration(
    @Nullable String baseUrl,
    String apiKey,
    @Nullable String modelName,
    @Bindable(defaultValue = "0.7") Double temperature,
    @Nullable Double topP,
    @Nullable Double frequencyPenalty,
    @Nullable Double presencePenalty,
    @Bindable(defaultValue = "8000") int maxOutputTokens,
    @Bindable(defaultValue = "false") boolean logRequests,
    @Bindable(defaultValue = "false") boolean logResponses,
    @Nullable String organizationId,
    Duration timeout) implements AiConfiguration {

    /**
     * Creates a configuration with provider-specific defaults applied.
     * Explicit values in the configuration always take precedence.
     */
    public static OpenAiConfiguration withProviderDefaults(OpenAiConfiguration config, String providerType) {
        OpenAiCompatibleProvider provider = OpenAiCompatibleProvider.fromType(providerType);
        if (provider == null) {
            return config;
        }

        return new OpenAiConfiguration(
            config.baseUrl() != null ? config.baseUrl() : provider.defaultBaseUrl(),
            config.apiKey(),
            config.modelName() != null ? config.modelName() : provider.defaultModelName(),
            config.temperature(),
            config.topP(),
            config.frequencyPenalty(),
            config.presencePenalty(),
            config.maxOutputTokens(),
            config.logRequests(),
            config.logResponses(),
            config.organizationId(),
            config.timeout()
        );
    }

    public OpenAiConfiguration {
        if (temperature == null)
            temperature = 0.7;
        if (maxOutputTokens == 0)
            maxOutputTokens = 8000;
    }

    @Override
    public String type() {
        return "openai";
    }
}
