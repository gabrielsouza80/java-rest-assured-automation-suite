package com.jsonplaceholder.base;

import java.net.URI;

import org.junit.jupiter.api.BeforeAll;

import com.jsonplaceholder.config.TestConfig;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.ErrorLoggingFilter;

public abstract class BaseTest {

    private static final int DEFAULT_TIMEOUT_MS = 5000;

    @BeforeAll
    static void globalSetup() {
        String baseUrl = TestConfig.getPracticeBaseUrl();
        URI baseUri = URI.create(baseUrl);

        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setContentType(TestConfig.getContentType())
                .build();

        RestAssured.config = RestAssuredConfig.config()
                .httpClient(HttpClientConfig.httpClientConfig()
                        .setParam("http.connection.timeout", DEFAULT_TIMEOUT_MS)
                        .setParam("http.socket.timeout", DEFAULT_TIMEOUT_MS)
                        .setParam("http.connection-manager.timeout", (long) DEFAULT_TIMEOUT_MS));

        RestAssured.replaceFiltersWith(new ErrorLoggingFilter());
    }
}
