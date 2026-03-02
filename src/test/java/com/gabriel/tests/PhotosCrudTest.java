package com.gabriel.tests;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.gabriel.base.BaseTest;
import com.gabriel.endpoints.PhotosEndpoint;

import io.restassured.response.Response;

class PhotosCrudTest extends BaseTest {

    private static final int EXISTING_PHOTO_ID = 1;
    private static final int NON_EXISTENT_PHOTO_ID = 99999;
    private static final int EXISTING_ALBUM_ID = 1;

    private final PhotosEndpoint photosEndpoint = new PhotosEndpoint();

    @Test
    @DisplayName("TC77 - GET /photos should return a list of photos")
    void shouldListPhotosSuccessfully() {
        Response response = photosEndpoint.getPhotos();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
    }

    @Test
    @DisplayName("TC78 - GET /photos/{id} should return an existing photo")
    void shouldGetPhotoByIdSuccessfully() {
        Response response = photosEndpoint.getPhotoById(EXISTING_PHOTO_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_PHOTO_ID));
        assertThat(response.path("title"), notNullValue());
        assertThat(response.path("url"), notNullValue());
        assertThat(response.path("thumbnailUrl"), notNullValue());
    }

    @Test
    @DisplayName("TC79 - GET /photos/{id} should return 404 for a non-existing photo")
    void shouldReturnNotFoundForNonExistingPhoto() {
        Response response = photosEndpoint.getPhotoById(NON_EXISTENT_PHOTO_ID);

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    @DisplayName("TC80 - POST /photos should create a new photo")
    void shouldCreateNewPhoto() {
        Map<String, Object> payload = Map.of(
                "albumId", EXISTING_ALBUM_ID,
                "title", "Automation Photo",
                "url", "https://example.com/photo.jpg",
                "thumbnailUrl", "https://example.com/thumb.jpg");

        Response response = photosEndpoint.createPhoto(payload);

        assertThat(response.statusCode(), equalTo(201));
        assertThat(response.path("albumId"), equalTo(payload.get("albumId")));
        assertThat(response.path("title"), equalTo(payload.get("title")));
        assertThat(response.path("url"), equalTo(payload.get("url")));
        assertThat(response.path("id"), notNullValue());
    }

    @Test
    @DisplayName("TC81 - PUT /photos/{id} should update an existing photo")
    void shouldUpdateExistingPhoto() {
        Map<String, Object> payload = Map.of(
                "id", EXISTING_PHOTO_ID,
                "albumId", EXISTING_ALBUM_ID,
                "title", "Updated Photo Title",
                "url", "https://example.com/updated-photo.jpg",
                "thumbnailUrl", "https://example.com/updated-thumb.jpg");

        Response response = photosEndpoint.updatePhoto(EXISTING_PHOTO_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_PHOTO_ID));
        assertThat(response.path("albumId"), equalTo(payload.get("albumId")));
        assertThat(response.path("title"), equalTo(payload.get("title")));
        assertThat(response.path("url"), equalTo(payload.get("url")));
    }

    @Test
    @DisplayName("TC82 - PATCH /photos/{id} should partially update an existing photo")
    void shouldPartiallyUpdatePhoto() {
        Map<String, Object> payload = Map.of(
                "title", "Patched Photo Title");

        Response response = photosEndpoint.patchPhoto(EXISTING_PHOTO_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_PHOTO_ID));
        assertThat(response.path("title"), equalTo(payload.get("title")));
    }

    @Test
    @DisplayName("TC83 - DELETE /photos/{id} should remove an existing photo")
    void shouldDeleteExistingPhoto() {
        Response response = photosEndpoint.deletePhoto(EXISTING_PHOTO_ID);

        assertThat(response.statusCode(), equalTo(200));
    }

    @Test
    @DisplayName("TC84 - GET /photos?albumId=1 should filter photos by album")
    void shouldFilterPhotosByAlbumId() {
        Response response = photosEndpoint.getPhotosByAlbumId(EXISTING_ALBUM_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
        assertThat(response.path("[0].albumId"), equalTo(EXISTING_ALBUM_ID));
    }
}
