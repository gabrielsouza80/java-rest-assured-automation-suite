package com.jsonplaceholder.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class TestConfig {

    private static final Properties PROPERTIES = loadProperties(TestConfig.class.getClassLoader(),
            Path.of("src", "main", "java", "com", "jsonplaceholder", "resources", "config", "config.properties"));

    public static Properties loadProperties(ClassLoader classLoader, Path fallbackPath) {
        Properties properties = new Properties();
        try (InputStream inputStream = openConfigStream(classLoader, fallbackPath)) {
            properties.load(inputStream);
            return properties;
        } catch (IOException error) {
            throw new IllegalStateException("Failed to load test configuration.", error);
        }
    }

    public static InputStream openConfigStream(ClassLoader classLoader, Path fallbackPath) throws IOException {
        InputStream classpathStream = classLoader.getResourceAsStream("config/config.properties");
        if (classpathStream != null) {
            return classpathStream;
        }

        if (Files.exists(fallbackPath)) {
            return Files.newInputStream(fallbackPath);
        }

        throw new IllegalStateException("File config/config.properties was not found.");
    }

    private TestConfig() {
    }

    public static String getContentType() {
        return PROPERTIES.getProperty("api.content.type", "application/json");
    }

    public static String getPracticeBaseUrl() {
        return PROPERTIES.getProperty("api.practice.base.url", "https://jsonplaceholder.typicode.com");
    }
}
