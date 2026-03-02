package com.gabriel.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasItems;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.gabriel.base.BaseTest;
import com.gabriel.config.TestConfig;
import com.gabriel.endpoints.PostsEndpoint;

import io.restassured.response.Response;

class PostsHardeningTest extends BaseTest {

    private static final int EXISTING_POST_ID = 1;
    private final PostsEndpoint postsEndpoint = new PostsEndpoint();

    @Test
    @DisplayName("TC40 - GET /posts/{id} should respect strict response contract")
    void shouldValidateStrictContractForPostById() {
        Response response = postsEndpoint.getPostById(EXISTING_POST_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_POST_ID));
        assertThat(response.path("size()"), equalTo(4));
        assertThat(response.path("keySet()"), hasItems("userId", "id", "title", "body"));
    }

    @Test
    @DisplayName("TC41 - GET /invalid-route should return 404")
    void shouldReturnNotFoundForInvalidRoute() {
        Response response = given()
                .baseUri(TestConfig.getPracticeBaseUrl())
                .when()
                .get("/invalid-route");

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    @DisplayName("TC42 - GET /posts should respond within acceptable threshold")
    void shouldRespondWithinAcceptableTime() {
        Response response = postsEndpoint.getPosts();

        assertThat(response.statusCode(), equalTo(200));
        assertThat((int) response.time(), greaterThan(0));
        assertThat(response.time() < 5000L, equalTo(true));
    }

    @Test
    @DisplayName("TC44 - GET /posts?userId=abc should return empty list")
    void shouldHandleInvalidFilterTypeGracefully() {
        Response response = given()
                .baseUri(TestConfig.getPracticeBaseUrl())
                .queryParam("userId", "abc")
                .when()
                .get("/posts");

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), equalTo(0));
    }

}
