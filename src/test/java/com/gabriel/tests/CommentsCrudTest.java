package com.gabriel.tests;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.gabriel.base.BaseTest;
import com.gabriel.endpoints.CommentsEndpoint;

import io.restassured.response.Response;

class CommentsCrudTest extends BaseTest {

    private static final int EXISTING_COMMENT_ID = 1;
    private static final int NON_EXISTENT_COMMENT_ID = 99999;
    private static final int EXISTING_POST_ID = 1;

    private final CommentsEndpoint commentsEndpoint = new CommentsEndpoint();

    @Test
    @DisplayName("TC61 - GET /comments should return a list of comments")
    void shouldListCommentsSuccessfully() {
        Response response = commentsEndpoint.getComments();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
    }

    @Test
    @DisplayName("TC62 - GET /comments/{id} should return an existing comment")
    void shouldGetCommentByIdSuccessfully() {
        Response response = commentsEndpoint.getCommentById(EXISTING_COMMENT_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_COMMENT_ID));
        assertThat(response.path("name"), notNullValue());
        assertThat(response.path("email"), notNullValue());
        assertThat(response.path("body"), notNullValue());
    }

    @Test
    @DisplayName("TC63 - GET /comments/{id} should return 404 for a non-existing comment")
    void shouldReturnNotFoundForNonExistingComment() {
        Response response = commentsEndpoint.getCommentById(NON_EXISTENT_COMMENT_ID);

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    @DisplayName("TC64 - POST /comments should create a new comment")
    void shouldCreateNewComment() {
        Map<String, Object> payload = Map.of(
                "postId", EXISTING_POST_ID,
                "name", "Automation Comment",
                "email", "automation.comment@example.com",
                "body", "This is a synthetic comment for API tests");

        Response response = commentsEndpoint.createComment(payload);

        assertThat(response.statusCode(), equalTo(201));
        assertThat(response.path("postId"), equalTo(payload.get("postId")));
        assertThat(response.path("name"), equalTo(payload.get("name")));
        assertThat(response.path("email"), equalTo(payload.get("email")));
        assertThat(response.path("id"), notNullValue());
    }

    @Test
    @DisplayName("TC65 - PUT /comments/{id} should update an existing comment")
    void shouldUpdateExistingComment() {
        Map<String, Object> payload = Map.of(
                "id", EXISTING_COMMENT_ID,
                "postId", EXISTING_POST_ID,
                "name", "Updated Comment Name",
                "email", "updated.comment@example.com",
                "body", "Updated comment body");

        Response response = commentsEndpoint.updateComment(EXISTING_COMMENT_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_COMMENT_ID));
        assertThat(response.path("name"), equalTo(payload.get("name")));
        assertThat(response.path("email"), equalTo(payload.get("email")));
        assertThat(response.path("body"), equalTo(payload.get("body")));
    }

    @Test
    @DisplayName("TC66 - PATCH /comments/{id} should partially update an existing comment")
    void shouldPartiallyUpdateComment() {
        Map<String, Object> payload = Map.of(
                "name", "Patched Comment Name");

        Response response = commentsEndpoint.patchComment(EXISTING_COMMENT_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_COMMENT_ID));
        assertThat(response.path("name"), equalTo(payload.get("name")));
    }

    @Test
    @DisplayName("TC67 - DELETE /comments/{id} should remove an existing comment")
    void shouldDeleteExistingComment() {
        Response response = commentsEndpoint.deleteComment(EXISTING_COMMENT_ID);

        assertThat(response.statusCode(), equalTo(200));
    }

    @Test
    @DisplayName("TC68 - GET /comments?postId=1 should filter comments by post")
    void shouldFilterCommentsByPostId() {
        Response response = commentsEndpoint.getCommentsByPostId(EXISTING_POST_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
        assertThat(response.path("[0].postId"), equalTo(EXISTING_POST_ID));
    }
}
