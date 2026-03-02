package com.jsonplaceholder.tests.configtest;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.instanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.jsonplaceholder.config.TestConfig;

class TestConfigInternalTest {

    @Test
    @DisplayName("TC01 - Should load properties from fallback file when classpath resource is missing")
    void shouldLoadPropertiesFromFallback() throws Exception {
        Path tempFile = Files.createTempFile("config", ".properties");
        Files.writeString(tempFile, "api.content.type=text/plain\napi.practice.base.url=https://example.test\n");

        ClassLoader emptyClassLoader = new ClassLoader(null) {
        };

        Properties loaded = TestConfig.loadProperties(emptyClassLoader, tempFile);

        assertThat(loaded.getProperty("api.content.type"), containsString("text/plain"));
        assertThat(loaded.getProperty("api.practice.base.url"), containsString("example.test"));

        Files.deleteIfExists(tempFile);
    }

    @Test
    @DisplayName("TC02 - Should throw when config file is missing in classpath and fallback")
    void shouldThrowWhenConfigIsMissing() {
        ClassLoader emptyClassLoader = new ClassLoader(null) {
        };

        IllegalStateException thrown = assertThrows(IllegalStateException.class,
                () -> TestConfig.openConfigStream(emptyClassLoader, Path.of("missing", "config.properties")));

        assertThat(thrown.getMessage(), containsString("config/config.properties"));
    }

    @Test
    @DisplayName("TC03 - Should wrap IO error while loading properties")
    void shouldWrapIOExceptionWhenLoadingProperties() throws Exception {
        Path tempDirectory = Files.createTempDirectory("config-dir");

        ClassLoader emptyClassLoader = new ClassLoader(null) {
        };

        IllegalStateException thrown = assertThrows(IllegalStateException.class,
                () -> TestConfig.loadProperties(emptyClassLoader, tempDirectory));

        assertThat(thrown.getCause(), instanceOf(java.io.IOException.class));

        Files.deleteIfExists(tempDirectory);
    }

    @Test
    @DisplayName("TC04 - Should open stream from fallback file")
    void shouldOpenConfigStreamFromFallback() throws Exception {
        Path tempFile = Files.createTempFile("config-stream", ".properties");
        Files.writeString(tempFile, "api.content.type=application/json\n");

        ClassLoader emptyClassLoader = new ClassLoader(null) {
        };

        try (InputStream stream = TestConfig.openConfigStream(emptyClassLoader, tempFile)) {
            Properties properties = new Properties();
            properties.load(stream);
            assertThat(properties.getProperty("api.content.type"), containsString("application/json"));
        }

        Files.deleteIfExists(tempFile);
    }
}
