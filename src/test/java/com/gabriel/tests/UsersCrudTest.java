package com.gabriel.tests;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.gabriel.base.BaseTest;
import com.gabriel.endpoints.UsersEndpoint;

import io.restassured.response.Response;

class UsersCrudTest extends BaseTest {

    private static final int EXISTING_USER_ID = 1;
    private static final int NON_EXISTENT_USER_ID = 99999;
    private static final String EXISTING_USERNAME = "Bret";

    private final UsersEndpoint usersEndpoint = new UsersEndpoint();

    @Test
    @DisplayName("TC45 - GET /users should return a list of users")
    void shouldListUsersSuccessfully() {
        Response response = usersEndpoint.getUsers();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
    }

    @Test
    @DisplayName("TC46 - GET /users/{id} should return an existing user")
    void shouldGetUserByIdSuccessfully() {
        Response response = usersEndpoint.getUserById(EXISTING_USER_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_USER_ID));
        assertThat(response.path("name"), notNullValue());
        assertThat(response.path("username"), notNullValue());
        assertThat(response.path("email"), notNullValue());
    }

    @Test
    @DisplayName("TC47 - GET /users/{id} should return 404 for a non-existing user")
    void shouldReturnNotFoundForNonExistingUser() {
        Response response = usersEndpoint.getUserById(NON_EXISTENT_USER_ID);

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    @DisplayName("TC48 - POST /users should create a new user")
    void shouldCreateNewUser() {
        Map<String, Object> payload = Map.of(
                "name", "Gabriel QA",
                "username", "gabriel.qa",
                "email", "gabriel.qa@example.com");

        Response response = usersEndpoint.createUser(payload);

        assertThat(response.statusCode(), equalTo(201));
        assertThat(response.path("name"), equalTo(payload.get("name")));
        assertThat(response.path("username"), equalTo(payload.get("username")));
        assertThat(response.path("email"), equalTo(payload.get("email")));
        assertThat(response.path("id"), notNullValue());
    }

    @Test
    @DisplayName("TC49 - PUT /users/{id} should update an existing user")
    void shouldUpdateExistingUser() {
        Map<String, Object> payload = Map.of(
                "id", EXISTING_USER_ID,
                "name", "Updated User",
                "username", "updated.user",
                "email", "updated.user@example.com");

        Response response = usersEndpoint.updateUser(EXISTING_USER_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_USER_ID));
        assertThat(response.path("name"), equalTo(payload.get("name")));
        assertThat(response.path("username"), equalTo(payload.get("username")));
        assertThat(response.path("email"), equalTo(payload.get("email")));
    }

    @Test
    @DisplayName("TC50 - PATCH /users/{id} should partially update an existing user")
    void shouldPartiallyUpdateUser() {
        Map<String, Object> payload = Map.of(
                "name", "Patched User");

        Response response = usersEndpoint.patchUser(EXISTING_USER_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_USER_ID));
        assertThat(response.path("name"), equalTo(payload.get("name")));
    }

    @Test
    @DisplayName("TC51 - DELETE /users/{id} should remove an existing user")
    void shouldDeleteExistingUser() {
        Response response = usersEndpoint.deleteUser(EXISTING_USER_ID);

        assertThat(response.statusCode(), equalTo(200));
    }

    @Test
    @DisplayName("TC52 - GET /users?username=Bret should filter users by username")
    void shouldFilterUsersByUsername() {
        Response response = usersEndpoint.getUsersByUsername(EXISTING_USERNAME);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
        assertThat(response.path("[0].username"), equalTo(EXISTING_USERNAME));
    }
}
