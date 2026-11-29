package com.raghav.appium.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads framework settings from config.properties on the test classpath.
 * A JVM system property with the same key (-Dkey=value) overrides the file value.
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPERTIES = loadProperties();

    // Utility class: no instances
    private ConfigReader() {
    }

    public static String get(String key) {
        // 1. Command-line override, e.g. -Ddevice.udid=R5CT1234ABC
        String override = System.getProperty(key);
        if (override != null && !override.isBlank()) {
            return override.trim();
        }

        // 2. Value from config.properties
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required config key '" + key + "' in " + CONFIG_FILE);
        }
        return value.trim();
    }

    public static int getInt(String key) {
        String value = get(key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalStateException("Config key '" + key + "' must be a whole number, but was '" + value + "'", e);
        }
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new IllegalStateException(CONFIG_FILE + " not found on the classpath (expected in src/test/resources)");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + CONFIG_FILE, e);
        }
        return properties;
    }
}
