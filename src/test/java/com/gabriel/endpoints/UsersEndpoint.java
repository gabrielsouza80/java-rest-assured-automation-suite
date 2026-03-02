package com.gabriel.endpoints;

import static io.restassured.RestAssured.given;

import java.util.Map;

import com.gabriel.config.TestConfig;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UsersEndpoint {

    private RequestSpecification request() {
        return given()
                .baseUri(TestConfig.getPracticeBaseUrl());
    }

    public Response getUsers() {
        return request()
                .when()
                .get("/users");
    }

    public Response getUserById(int userId) {
        return request()
                .when()
                .get("/users/{id}", userId);
    }

    public Response getUsersByUsername(String username) {
        return request()
                .queryParam("username", username)
                .when()
                .get("/users");
    }

    public Response createUser(Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .post("/users");
    }

    public Response updateUser(int userId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .put("/users/{id}", userId);
    }

    public Response patchUser(int userId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .patch("/users/{id}", userId);
    }

    public Response deleteUser(int userId) {
        return request()
                .when()
                .delete("/users/{id}", userId);
    }
}
