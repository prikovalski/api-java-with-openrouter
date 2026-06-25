import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class OpenRouterConfig {
    private String apiKey;
    private String models;
    private String sortBy;
    private String systemPrompt;
    private double temperature;
    private int maxTokens;

    public OpenRouterConfig() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            props.load(fis);
            this.apiKey = props.getProperty("api.key");
            this.models = props.getProperty("models");
            this.sortBy = props.getProperty("sort.by", "price");
            this.systemPrompt = props.getProperty("system.prompt", "You are a helpful assistant.");
            this.temperature = Double.parseDouble(props.getProperty("temperature", "0.7"));
            this.maxTokens = Integer.parseInt(props.getProperty("max.tokens", "500"));
        } catch (IOException e) {
            System.err.println("Erro ao carregar configurações: " + e.getMessage());
        }
    }

    public String getApiKey() { return apiKey; }
    public String getModels() { return models; }
    public String getSortBy() { return sortBy; }
    public String getSystemPrompt() { return systemPrompt; }
    public double getTemperature() { return temperature; }
    public int getMaxTokens() { return maxTokens; }
}
