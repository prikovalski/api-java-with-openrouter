//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando Integração OpenRouter...");

        OpenRouterConfig config = new OpenRouterConfig();
        
        if (config.getApiKey() == null || config.getApiKey().isEmpty()) {
            System.err.println("Erro: API Key não encontrada no arquivo config.properties");
            return;
        }

        OpenRouterClient client = new OpenRouterClient(config);

        String prompt = "Explique brevemente o que é Inteligência Artificial.";
        client.sendPrompt(prompt);
    }
}