package com.gabriel.tests;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

import java.util.Map;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.gabriel.base.BaseTest;
import com.gabriel.endpoints.TodosEndpoint;

import io.restassured.response.Response;

class TodosCrudTest extends BaseTest {

    private static final int EXISTING_TODO_ID = 1;
    private static final int NON_EXISTENT_TODO_ID = 99999;

    private final TodosEndpoint todosEndpoint = new TodosEndpoint();

    @Test
    @DisplayName("TC53 - GET /todos should return a list of todos")
    void shouldListTodosSuccessfully() {
        Response response = todosEndpoint.getTodos();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
    }

    @Test
    @DisplayName("TC54 - GET /todos/{id} should return an existing todo")
    void shouldGetTodoByIdSuccessfully() {
        Response response = todosEndpoint.getTodoById(EXISTING_TODO_ID);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_TODO_ID));
        assertThat(response.path("title"), notNullValue());
        assertThat(response.path("completed"), notNullValue());
        assertThat(response.path("userId"), notNullValue());
    }

    @Test
    @DisplayName("TC55 - GET /todos/{id} should return 404 for a non-existing todo")
    void shouldReturnNotFoundForNonExistingTodo() {
        Response response = todosEndpoint.getTodoById(NON_EXISTENT_TODO_ID);

        assertThat(response.statusCode(), equalTo(404));
    }

    @Test
    @DisplayName("TC56 - POST /todos should create a new todo")
    void shouldCreateNewTodo() {
        Map<String, Object> payload = Map.of(
                "title", "Learn Rest Assured",
                "completed", false,
                "userId", 1);

        Response response = todosEndpoint.createTodo(payload);

        assertThat(response.statusCode(), equalTo(201));
        assertThat(response.path("title"), equalTo(payload.get("title")));
        assertThat(response.path("completed"), equalTo(payload.get("completed")));
        assertThat(response.path("userId"), equalTo(payload.get("userId")));
        assertThat(response.path("id"), notNullValue());
    }

    @Test
    @DisplayName("TC57 - PUT /todos/{id} should update an existing todo")
    void shouldUpdateExistingTodo() {
        Map<String, Object> payload = Map.of(
                "id", EXISTING_TODO_ID,
                "title", "Updated Todo",
                "completed", true,
                "userId", 1);

        Response response = todosEndpoint.updateTodo(EXISTING_TODO_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_TODO_ID));
        assertThat(response.path("title"), equalTo(payload.get("title")));
        assertThat(response.path("completed"), equalTo(payload.get("completed")));
        assertThat(response.path("userId"), equalTo(payload.get("userId")));
    }

    @Test
    @DisplayName("TC58 - PATCH /todos/{id} should partially update an existing todo")
    void shouldPartiallyUpdateTodo() {
        Map<String, Object> payload = Map.of(
                "completed", true);

        Response response = todosEndpoint.patchTodo(EXISTING_TODO_ID, payload);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("id"), equalTo(EXISTING_TODO_ID));
        assertThat(response.path("completed"), equalTo(payload.get("completed")));
    }

    @Test
    @DisplayName("TC59 - DELETE /todos/{id} should remove an existing todo")
    void shouldDeleteExistingTodo() {
        Response response = todosEndpoint.deleteTodo(EXISTING_TODO_ID);

        assertThat(response.statusCode(), equalTo(200));
    }

    @Test
    @DisplayName("TC60 - GET /todos?completed=true should filter todos by completion")
    void shouldFilterTodosByCompletion() {
        Response response = todosEndpoint.getTodosByCompleted(true);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("size()"), greaterThan(0));
        assertThat(response.path("[0].completed"), equalTo(true));
    }
}
