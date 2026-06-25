import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class OpenRouterConfig {
    private String apiKey;
    private String model;
    private String systemPrompt;
    private double temperature;
    private int maxTokens;

    public OpenRouterConfig() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
            this.apiKey = props.getProperty("api.key");
            this.model = props.getProperty("model");
            this.systemPrompt = props.getProperty("system.prompt", "You are a helpful assistant.");
            this.temperature = Double.parseDouble(props.getProperty("temperature", "0.7"));
            this.maxTokens = Integer.parseInt(props.getProperty("max.tokens", "500"));
        } catch (IOException e) {
            System.err.println("Erro ao carregar configurações: " + e.getMessage());
        }
    }

    public String getApiKey() { return apiKey; }
    public String getModel() { return model; }
    public String getSystemPrompt() { return systemPrompt; }
    public double getTemperature() { return temperature; }
    public int getMaxTokens() { return maxTokens; }
}
