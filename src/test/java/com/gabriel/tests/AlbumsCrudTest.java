package com.gabriel.tests;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.gabriel.base.BaseTest;
import com.gabriel.endpoints.AlbumsEndpoint;
import com.gabriel.payloads.AlbumPayload;

import io.restassured.response.Response;

class AlbumsCrudTest extends BaseTest {

    private static final int EXISTING_ALBUM_ID = 1;
    private static final int NON_EXISTENT_ALBUM_ID = 99999;
    private static final int EXISTING_USER_ID = 1;

    private final AlbumsEndpoint albumsEndpoint = new AlbumsEndpoint();

    @Test
    @DisplayName("TC69 - GET /albums should return a list of albums")
    void shouldListAlbumsSuccessfully() {
        Response response = albumsEndpoint.getAlbums();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
    }

    @Test
    @DisplayName("TC70 - GET /albums/{id} should return an existing album")
    void shouldGetAlbumByIdSuccessfully() {
        Response response = albumsEndpoint.getAlbumById(EXISTING_ALBUM_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_ALBUM_ID));
        assertThat(response.path("userId"), notNullValue());
        assertThat(response.path("title"), notNullValue());
    }

    @Test
    @DisplayName("TC71 - GET /albums/{id} should return 404 for a non-existing album")
    void shouldReturnNotFoundForNonExistingAlbum() {
        Response response = albumsEndpoint.getAlbumById(NON_EXISTENT_ALBUM_ID);

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    @DisplayName("TC72 - POST /albums should create a new album")
    void shouldCreateNewAlbum() {
        Map<String, Object> payload = AlbumPayload.create(
                EXISTING_USER_ID,
                "Automation Album");

        Response response = albumsEndpoint.createAlbum(payload);

        assertThat(response.statusCode(), equalTo(201));
        assertThat(response.path("userId"), equalTo(payload.get("userId")));
        assertThat(response.path("title"), equalTo(payload.get("title")));
        assertThat(response.path("id"), notNullValue());
    }

    @Test
    @DisplayName("TC73 - PUT /albums/{id} should update an existing album")
    void shouldUpdateExistingAlbum() {
        Map<String, Object> payload = AlbumPayload.update(
                EXISTING_ALBUM_ID,
                EXISTING_USER_ID,
                "Updated Album Title");

        Response response = albumsEndpoint.updateAlbum(EXISTING_ALBUM_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_ALBUM_ID));
        assertThat(response.path("userId"), equalTo(payload.get("userId")));
        assertThat(response.path("title"), equalTo(payload.get("title")));
    }

    @Test
    @DisplayName("TC74 - PATCH /albums/{id} should partially update an existing album")
    void shouldPartiallyUpdateAlbum() {
        Map<String, Object> payload = AlbumPayload.patch("Patched Album Title");

        Response response = albumsEndpoint.patchAlbum(EXISTING_ALBUM_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_ALBUM_ID));
        assertThat(response.path("title"), equalTo(payload.get("title")));
    }

    @Test
    @DisplayName("TC75 - DELETE /albums/{id} should remove an existing album")
    void shouldDeleteExistingAlbum() {
        Response response = albumsEndpoint.deleteAlbum(EXISTING_ALBUM_ID);

        assertThat(response.statusCode(), equalTo(200));
    }

    @Test
    @DisplayName("TC76 - GET /albums?userId=1 should filter albums by user")
    void shouldFilterAlbumsByUserId() {
        Response response = albumsEndpoint.getAlbumsByUserId(EXISTING_USER_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
        assertThat(response.path("[0].userId"), equalTo(EXISTING_USER_ID));
    }
}
