package com.raghav.appium.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads framework settings from config.properties and secrets from credentials.properties
 * (both on the test classpath). credentials.properties is local only and ignored by Git.
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final String SECRETS_FILE = "credentials.properties";

    private static final Properties PROPERTIES = load(CONFIG_FILE, true);
    private static final Properties SECRETS = load(SECRETS_FILE, false);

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

    /**
     * Returns a secret such as a password.
     * 1. Environment variable (for CI), e.g. salespanda.test.email -> SALESPANDA_TEST_EMAIL
     * 2. credentials.properties (local runs)
     */
    public static String getSecret(String key) {
        String envName = key.toUpperCase().replace('.', '_');
        String fromEnv = System.getenv(envName);
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv;
        }

        String fromFile = SECRETS.getProperty(key);
        if (fromFile != null && !fromFile.isBlank()) {
            return fromFile.trim();
        }

        throw new IllegalStateException("Secret '" + key + "' not found. Add it to src/test/resources/"
                + SECRETS_FILE + " (see " + SECRETS_FILE + ".example) or set environment variable " + envName);
    }

    private static Properties load(String fileName, boolean required) {
        Properties properties = new Properties();
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                if (required) {
                    throw new IllegalStateException(fileName + " not found on the classpath (expected in src/test/resources)");
                }
                return properties; // optional file is absent: return empty
            }
            properties.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + fileName, e);
        }
        return properties;
    }
}