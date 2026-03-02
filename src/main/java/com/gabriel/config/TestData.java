package com.gabriel.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public final class TestData {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final JsonNode ROOT = loadRoot(TestData.class.getClassLoader(),
            Path.of("src", "test", "resources", "data", "tests-data.json"));

    private TestData() {
    }

    static JsonNode loadRoot(ClassLoader classLoader, Path fallbackPath) {
        try (InputStream inputStream = openTestDataStream(classLoader, fallbackPath)) {
            return OBJECT_MAPPER.readTree(inputStream);
        } catch (IOException error) {
            throw new IllegalStateException("Failed to load test data.", error);
        }
    }

    static InputStream openTestDataStream(ClassLoader classLoader, Path fallbackPath) throws IOException {
        InputStream classpathStream = classLoader.getResourceAsStream("data/tests-data.json");
        if (classpathStream != null) {
            return classpathStream;
        }

        if (Files.exists(fallbackPath)) {
            return Files.newInputStream(fallbackPath);
        }

        throw new IllegalStateException("File data/tests-data.json was not found.");
    }

    public static Map<String, Object> getCreatePostData() {
        return OBJECT_MAPPER.convertValue(ROOT.path("posts").path("create"), new TypeReference<>() {
        });
    }

    public static Map<String, Object> getUpdatePostData() {
        return OBJECT_MAPPER.convertValue(ROOT.path("posts").path("update"), new TypeReference<>() {
        });
    }

    public static Map<String, Object> getPatchPostData() {
        return OBJECT_MAPPER.convertValue(ROOT.path("posts").path("patch"), new TypeReference<>() {
        });
    }
}
