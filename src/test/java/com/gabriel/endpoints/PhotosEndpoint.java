package com.gabriel.endpoints;

import static io.restassured.RestAssured.given;

import java.util.Map;

import com.gabriel.config.TestConfig;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PhotosEndpoint {

    private RequestSpecification request() {
        return given()
                .baseUri(TestConfig.getPracticeBaseUrl());
    }

    public Response getPhotos() {
        return request()
                .when()
                .get("/photos");
    }

    public Response getPhotoById(int photoId) {
        return request()
                .when()
                .get("/photos/{id}", photoId);
    }

    public Response getPhotosByAlbumId(int albumId) {
        return request()
                .queryParam("albumId", albumId)
                .when()
                .get("/photos");
    }

    public Response createPhoto(Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .post("/photos");
    }

    public Response updatePhoto(int photoId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .put("/photos/{id}", photoId);
    }

    public Response patchPhoto(int photoId, Map<String, Object> body) {
        return request()
                .body(body)
                .when()
                .patch("/photos/{id}", photoId);
    }

    public Response deletePhoto(int photoId) {
        return request()
                .when()
                .delete("/photos/{id}", photoId);
    }
}
