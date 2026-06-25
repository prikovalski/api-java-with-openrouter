import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.stream.Collectors;
import java.util.List;

import java.util.Locale;

public class OpenRouterClient {
    private final OpenRouterConfig config;
    private final HttpClient httpClient;

    public OpenRouterClient(OpenRouterConfig config) {
        this.config = config;
        this.httpClient = HttpClient.newHttpClient();
    }

    public void sendPrompt(String prompt) {
        String jsonPayload = String.format(Locale.US,
            "{" +
            "\"model\": \"%s\"," +
            "\"messages\": [" +
            "  {\"role\": \"system\", \"content\": \"%s\"}," +
            "  {\"role\": \"user\", \"content\": \"%s\"}" +
            "]," +
            "\"stream\": false," +
            "\"temperature\": %.1f," +
            "\"max_tokens\": %d," +
            "\"provider\": {}" +
            "}",
            config.getModel(),
            config.getSystemPrompt().replace("\"", "\\\""),
            prompt.replace("\"", "\\\""),
            config.getTemperature(),
            config.getMaxTokens()
        );

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://openrouter.ai/api/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + config.getApiKey())
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        try {
            System.out.println("Enviando requisição para OpenRouter...");
            System.out.println("Payload: " + jsonPayload);
            
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            
            System.out.println("\n--- Resposta da API ---");
            System.out.println("Status Code: " + response.statusCode());
            
            String responseBody = response.body();
            // Formatação simples de JSON para melhor visualização
            String formattedJson = responseBody
                    .replace("{", "{\n  ")
                    .replace("}", "\n}")
                    .replace("\",\"", "\",\n  \"")
                    .replace("\":", "\": ")
                    .replace(",\"", ",\n  \"")
                    .replace("[", "[\n    ")
                    .replace("]", "\n  ]");
            
            System.out.println("Corpo da Resposta:");
            System.out.println(formattedJson);
            
            // Também exibe apenas o conteúdo da mensagem para clareza
            if (responseBody.contains("\"content\":\"")) {
                String content = responseBody.split("\"content\":\"")[1].split("\"")[0];
                // Desfaz o escape de aspas e quebras de linha se houver
                content = content.replace("\\n", "\n").replace("\\\"", "\"");
                System.out.println("\n--- Conteúdo da Mensagem ---");
                System.out.println(content);
            }
            System.out.println("-----------------------");
            
        } catch (Exception e) {
            System.err.println("Erro ao chamar a API: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
