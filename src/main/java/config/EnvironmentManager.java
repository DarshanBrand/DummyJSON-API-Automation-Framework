package config;

public class EnvironmentManager {

    // 🔗 Get Base URL
    public static String getBaseUrl() {
        return ConfigReader.get("baseUrl");
    }

    // 🔑 Get API Key
    public static String getApiKey() {
        return ConfigReader.get("apiKey");
    }

    // 🌍 Get Environment (QA / Dev / Prod)
    public static String getEnv() {
        return ConfigReader.get("env");
    }

}