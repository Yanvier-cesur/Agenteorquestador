package AI;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class ModelFactory {

    public static ChatLanguageModel getModel() {
        return crearOllama();
    }

    private static ChatLanguageModel crearOllama() {
        return OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.1")
                .temperature(0.0)
                .build();
    }

    private static ChatLanguageModel crearGroq() {
        String apiKey = System.getenv("GROQ_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("Falta la variable de entorno GROQ_API_KEY");
        }
        return OpenAiChatModel.builder()
                .baseUrl("https://api.groq.com/openai/v1")
                .apiKey(apiKey)
                .modelName("llama-3.1-8b-instant")
                .temperature(0.0)
                .build();
    }
}