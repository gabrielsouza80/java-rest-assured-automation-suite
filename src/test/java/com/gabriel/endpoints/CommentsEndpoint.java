package com.gabriel.endpoints;

import static io.restassured.RestAssured.given;

import java.util.Map;

import com.gabriel.config.TestConfig;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CommentsEndpoint {

    private RequestSpecification request() {
        return given()
                .baseUri(TestConfig.getPracticeBaseUrl());
    }

    public Response getComments() {
        return request()
                .when()
                .get("/comments");
    }

    public Response getCommentById(int commentId) {
        return request()
                .when()
                .get("/comments/{id}", commentId);
    }

    public Response getCommentsByPostId(int postId) {
        return request()
                .queryParam("postId", postId)
                .when()
                .get("/comments");
    }

    public Response createComment(Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .post("/comments");
    }

    public Response updateComment(int commentId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .put("/comments/{id}", commentId);
    }

    public Response patchComment(int commentId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .patch("/comments/{id}", commentId);
    }

    public Response deleteComment(int commentId) {
        return request()
                .when()
                .delete("/comments/{id}", commentId);
    }
}
