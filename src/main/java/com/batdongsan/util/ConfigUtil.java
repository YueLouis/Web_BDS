package com.batdongsan.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class de doc configuration tu application.properties
 */
public class ConfigUtil {

    private static Properties properties = new Properties();

    static {
        try (InputStream input = ConfigUtil.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input != null) {
                properties.load(input);
            } else {
                System.err.println("Unable to find application.properties");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Get property value by key
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get property value with default
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get integer property
     */
    public static int getIntProperty(String key, int defaultValue) {
        String value = properties.getProperty(key);
        if (value != null) {
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

    /**
     * Get database URL
     */
    public static String getDatabaseUrl() {
        return getProperty("db.url");
    }

    /**
     * Get database username
     */
    public static String getDatabaseUsername() {
        return getProperty("db.username");
    }

    /**
     * Get database password
     */
    public static String getDatabasePassword() {
        return getProperty("db.password");
    }
}
