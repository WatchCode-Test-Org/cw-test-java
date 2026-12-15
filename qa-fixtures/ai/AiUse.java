package qa.ai;

// AI usage planted on purpose: see expected-findings.json. Nothing here runs.
import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.MessageCreateParams;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import java.net.URI;
import java.net.http.HttpRequest;
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelRequest;

public class AiUse {
    // We compared gpt-4-turbo last year and dropped it (a comment is not usage).
    static final String PRINTER_MODEL = "LaserJet-4000";

    OpenAiChatModel chat() {
        return OpenAiChatModel.builder().apiKey(System.getenv("OPENAI_API_KEY")).modelName("gpt-4o-mini").build();
    }

    OpenAiEmbeddingModel embeddings() {
        return OpenAiEmbeddingModel.builder().apiKey(System.getenv("OPENAI_API_KEY")).modelName("text-embedding-3-small").build();
    }

    OllamaChatModel local() {
        return OllamaChatModel.builder().baseUrl("http://localhost:11434").modelName("llama3.1:8b").build();
    }

    void claude() {
        AnthropicClient client = AnthropicOkHttpClient.fromEnv();
        client.messages().create(MessageCreateParams.builder().model("claude-sonnet-4-5").maxTokens(256)
            .addUserMessage("hello").build());
    }

    void bedrock(BedrockRuntimeClient client) {
        client.invokeModel(InvokeModelRequest.builder().modelId("amazon.titan-text-express-v1").build());
    }

    HttpRequest direct() {
        return HttpRequest.newBuilder(URI.create("https://api.mistral.ai/v1/chat/completions")).GET().build();
    }
}
