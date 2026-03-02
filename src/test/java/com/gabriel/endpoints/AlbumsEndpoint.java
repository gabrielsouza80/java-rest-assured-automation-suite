package com.gabriel.endpoints;

import static io.restassured.RestAssured.given;

import java.util.Map;

import com.gabriel.config.TestConfig;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AlbumsEndpoint {

    private RequestSpecification request() {
        return given()
                .baseUri(TestConfig.getPracticeBaseUrl());
    }

    public Response getAlbums() {
        return request()
                .when()
                .get("/albums");
    }

    public Response getAlbumById(int albumId) {
        return request()
                .when()
                .get("/albums/{id}", albumId);
    }

    public Response getAlbumsByUserId(int userId) {
        return request()
                .queryParam("userId", userId)
                .when()
                .get("/albums");
    }

    public Response createAlbum(Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .post("/albums");
    }

    public Response updateAlbum(int albumId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .put("/albums/{id}", albumId);
    }

    public Response patchAlbum(int albumId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .patch("/albums/{id}", albumId);
    }

    public Response deleteAlbum(int albumId) {
        return request()
                .when()
                .delete("/albums/{id}", albumId);
    }
}
