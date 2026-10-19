package com.devtechfusion.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class to read configuration from properties file
 */
public class ConfigReader {
    
    private static Properties properties;
    private static final String CONFIG_FILE = "config.properties";
    
    static {
        loadProperties();
    }
    
    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                System.out.println("⚠️ Unable to find " + CONFIG_FILE + ", using default values");
                return;
            }
            properties.load(input);
            System.out.println("✅ Configuration loaded from " + CONFIG_FILE);
        } catch (IOException e) {
            System.out.println("⚠️ Error loading " + CONFIG_FILE + ": " + e.getMessage());
        }
    }
    
    /**
     * Get property value by key
     * @param key Property key
     * @return Property value or null if not found
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    /**
     * Get property value with default fallback
     * @param key Property key
     * @param defaultValue Default value if property not found
     * @return Property value or default value
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    // Convenience methods for common properties
    public static String getBaseUrl() {
        return getProperty("app.url", "http://119.73.109.209:8081");
    }
    
    public static String getLoginUrl() {
        return getProperty("app.login.url", getBaseUrl() + "/login");
    }
    
    public static String getDashboardUrl() {
        return getProperty("app.dashboard.url", getBaseUrl() + "/dashboard");
    }
    
    public static String getUsername() {
        return getProperty("app.username", "ali@gmail.com");
    }
    
    public static String getPassword() {
        return getProperty("app.password", "dtf123");
    }
    
    public static String getDefaultReorderLevel() {
        return getProperty("default.reorder.level", "10");
    }
    
    public static String getDefaultSupplier() {
        return getProperty("default.supplier", "Default Supplier");
    }
}
