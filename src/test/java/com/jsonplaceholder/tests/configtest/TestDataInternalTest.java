package com.jsonplaceholder.tests.configtest;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.JsonNode;
import com.jsonplaceholder.config.TestData;

class TestDataInternalTest {

    @Test
    @DisplayName("TC05 - Should load test data root from fallback file")
    void shouldLoadRootFromFallback() throws Exception {
        Path tempFile = Files.createTempFile("tests-data", ".json");
        Files.writeString(tempFile,
                "{\"posts\":{\"create\":{\"title\":\"x\",\"body\":\"y\",\"userId\":1},\"update\":{\"id\":1,\"title\":\"u\",\"body\":\"b\",\"userId\":1},\"patch\":{\"id\":1,\"title\":\"p\"}}}");

        ClassLoader emptyClassLoader = new ClassLoader(null) {
        };

        JsonNode root = TestData.loadRoot(emptyClassLoader, tempFile);

        assertThat(root.path("posts").isMissingNode(), equalTo(false));
        assertThat(root.path("posts").path("create").path("title").asText(), equalTo("x"));

        Files.deleteIfExists(tempFile);
    }

    @Test
    @DisplayName("TC06 - Should throw when tests-data file is missing in classpath and fallback")
    void shouldThrowWhenTestDataIsMissing() {
        ClassLoader emptyClassLoader = new ClassLoader(null) {
        };

        IllegalStateException thrown = assertThrows(IllegalStateException.class,
                () -> TestData.openTestDataStream(emptyClassLoader, Path.of("missing", "tests-data.json")));

        assertThat(thrown.getMessage(), containsString("data/tests-data.json"));
    }

    @Test
    @DisplayName("TC07 - Should wrap parse error when loading invalid json")
    void shouldWrapIOExceptionWhenJsonIsInvalid() throws Exception {
        Path tempFile = Files.createTempFile("invalid-tests-data", ".json");
        Files.writeString(tempFile, "{invalid-json}");

        ClassLoader emptyClassLoader = new ClassLoader(null) {
        };

        IllegalStateException thrown = assertThrows(IllegalStateException.class,
                () -> TestData.loadRoot(emptyClassLoader, tempFile));

        assertThat(thrown.getCause(), instanceOf(java.io.IOException.class));

        Files.deleteIfExists(tempFile);
    }

    @Test
    @DisplayName("TC08 - Should open stream from fallback tests-data file")
    void shouldOpenTestDataStreamFromFallback() throws Exception {
        Path tempFile = Files.createTempFile("tests-data-stream", ".json");
        Files.writeString(tempFile, "{\"posts\":{}}");

        ClassLoader emptyClassLoader = new ClassLoader(null) {
        };

        try (InputStream stream = TestData.openTestDataStream(emptyClassLoader, tempFile)) {
            JsonNode root = new com.fasterxml.jackson.databind.ObjectMapper().readTree(stream);
            assertThat(root.path("posts").isObject(), equalTo(true));
        }

        Files.deleteIfExists(tempFile);
    }
}
