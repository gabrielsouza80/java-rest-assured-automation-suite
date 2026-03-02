package com.gabriel.endpoints;

import static io.restassured.RestAssured.given;

import java.util.Map;

import com.gabriel.config.TestConfig;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TodosEndpoint {

    private RequestSpecification request() {
        return given()
                .baseUri(TestConfig.getPracticeBaseUrl());
    }

    public Response getTodos() {
        return request()
                .when()
                .get("/todos");
    }

    public Response getTodoById(int todoId) {
        return request()
                .when()
                .get("/todos/{id}", todoId);
    }

    public Response getTodosByCompleted(boolean completed) {
        return request()
                .queryParam("completed", completed)
                .when()
                .get("/todos");
    }

    public Response createTodo(Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .post("/todos");
    }

    public Response updateTodo(int todoId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .put("/todos/{id}", todoId);
    }

    public Response patchTodo(int todoId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .patch("/todos/{id}", todoId);
    }

    public Response deleteTodo(int todoId) {
        return request()
                .when()
                .delete("/todos/{id}", todoId);
    }
}
