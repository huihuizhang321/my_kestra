package io.kestra.webserver.services.ai.openai;

import java.util.Map;

/**
 * Registry of known OpenAI-compatible API providers with their default base URLs and model names.
 * <p>
 * Any provider that implements the OpenAI chat completions API can be used by specifying
 * its type name in the configuration. If the provider is listed here, the base URL and
 * default model name will be applied automatically when not explicitly configured.
 * <p>
 * For unlisted providers, use type {@code "openai-compatible"} with an explicit {@code baseUrl}.
 */
public record OpenAiCompatibleProvider(String defaultBaseUrl, String defaultModelName) {

    private static final Map<String, OpenAiCompatibleProvider> KNOWN_PROVIDERS = Map.ofEntries(
        Map.entry("openai", new OpenAiCompatibleProvider(null, "gpt-4o")),
        Map.entry("deepseek", new OpenAiCompatibleProvider("https://api.deepseek.com/v1", "deepseek-chat")),
        Map.entry("minimax", new OpenAiCompatibleProvider("https://api.minimax.chat/v1", "MiniMax-Text-01")),
        Map.entry("moonshot", new OpenAiCompatibleProvider("https://api.moonshot.cn/v1", "moonshot-v1-auto")),
        Map.entry("zhipu", new OpenAiCompatibleProvider("https://open.bigmodel.cn/api/paas/v4", "glm-4-plus")),
        Map.entry("qwen", new OpenAiCompatibleProvider("https://dashscope.aliyuncs.com/compatible-mode/v1", "qwen-plus")),
        Map.entry("yi", new OpenAiCompatibleProvider("https://api.lingyiwanwu.com/v1", "yi-large")),
        Map.entry("groq", new OpenAiCompatibleProvider("https://api.groq.com/openai/v1", "llama-3.3-70b-versatile")),
        Map.entry("together", new OpenAiCompatibleProvider("https://api.together.xyz/v1", "meta-llama/Llama-3.3-70B-Instruct-Turbo")),
        Map.entry("mistral", new OpenAiCompatibleProvider("https://api.mistral.ai/v1", "mistral-large-latest")),
        Map.entry("openrouter", new OpenAiCompatibleProvider("https://openrouter.ai/api/v1", "openai/gpt-4o")),
        // Generic type for any unlisted OpenAI-compatible provider (requires explicit baseUrl)
        Map.entry("openai-compatible", new OpenAiCompatibleProvider(null, null))
    );

    /**
     * Returns the provider definition for the given type name, or {@code null} if unknown.
     */
    public static OpenAiCompatibleProvider fromType(String type) {
        return KNOWN_PROVIDERS.get(type);
    }

    /**
     * Returns whether the given type is a known OpenAI-compatible provider.
     */
    public static boolean isSupported(String type) {
        return KNOWN_PROVIDERS.containsKey(type);
    }

    /**
     * Returns a comma-separated list of all supported provider type names.
     */
    public static String supportedTypes() {
        return String.join(", ", KNOWN_PROVIDERS.keySet().stream().sorted().toList());
    }
}
