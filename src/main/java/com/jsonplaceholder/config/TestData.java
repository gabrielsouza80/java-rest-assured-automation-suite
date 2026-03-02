package com.jsonplaceholder.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public final class TestData {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final JsonNode ROOT = loadRoot(TestData.class.getClassLoader(),
            Path.of("src", "main", "java", "com", "jsonplaceholder", "resources", "data", "tests-data.json"));

    private TestData() {
    }

    public static JsonNode loadRoot(ClassLoader classLoader, Path fallbackPath) {
        try (InputStream inputStream = openTestDataStream(classLoader, fallbackPath)) {
            return OBJECT_MAPPER.readTree(inputStream);
        } catch (IOException error) {
            throw new IllegalStateException("Failed to load test data.", error);
        }
    }

    public static InputStream openTestDataStream(ClassLoader classLoader, Path fallbackPath) throws IOException {
        InputStream classpathStream = classLoader.getResourceAsStream("data/tests-data.json");
        if (classpathStream != null) {
            return classpathStream;
        }

        if (Files.exists(fallbackPath)) {
            return Files.newInputStream(fallbackPath);
        }

        throw new IllegalStateException("File data/tests-data.json was not found.");
    }

    public static Map<String, Object> getCreatePostData() {
        return OBJECT_MAPPER.convertValue(ROOT.path("posts").path("create"), new TypeReference<>() {
        });
    }

    public static Map<String, Object> getExistingPostData() {
        return getResourceData("posts", "existing");
    }

    public static Map<String, Object> getPostFilterByUserIdData() {
        return getResourceData("posts", "filterByUserId");
    }

    public static Map<String, Object> getUpdatePostData() {
        return OBJECT_MAPPER.convertValue(ROOT.path("posts").path("update"), new TypeReference<>() {
        });
    }

    public static Map<String, Object> getPatchPostData() {
        return OBJECT_MAPPER.convertValue(ROOT.path("posts").path("patch"), new TypeReference<>() {
        });
    }

    public static Map<String, Object> getCreateUserData() {
        return getResourceData("users", "create");
    }

    public static Map<String, Object> getExistingUserData() {
        return getResourceData("users", "existing");
    }

    public static Map<String, Object> getUserFilterByUsernameData() {
        return getResourceData("users", "filterByUsername");
    }

    public static Map<String, Object> getUpdateUserData() {
        return getResourceData("users", "update");
    }

    public static Map<String, Object> getPatchUserData() {
        return getResourceData("users", "patch");
    }

    public static Map<String, Object> getCreateTodoData() {
        return getResourceData("todos", "create");
    }

    public static Map<String, Object> getExistingTodoData() {
        return getResourceData("todos", "existing");
    }

    public static Map<String, Object> getTodoFilterByCompletedData() {
        return getResourceData("todos", "filterByCompleted");
    }

    public static Map<String, Object> getUpdateTodoData() {
        return getResourceData("todos", "update");
    }

    public static Map<String, Object> getPatchTodoData() {
        return getResourceData("todos", "patch");
    }

    public static Map<String, Object> getCreateCommentData() {
        return getResourceData("comments", "create");
    }

    public static Map<String, Object> getUpdateCommentData() {
        return getResourceData("comments", "update");
    }

    public static Map<String, Object> getPatchCommentData() {
        return getResourceData("comments", "patch");
    }

    public static Map<String, Object> getCreateAlbumData() {
        return getResourceData("albums", "create");
    }

    public static Map<String, Object> getExistingAlbumData() {
        return getResourceData("albums", "existing");
    }

    public static Map<String, Object> getAlbumFilterByUserIdData() {
        return getResourceData("albums", "filterByUserId");
    }

    public static Map<String, Object> getUpdateAlbumData() {
        return getResourceData("albums", "update");
    }

    public static Map<String, Object> getPatchAlbumData() {
        return getResourceData("albums", "patch");
    }

    public static Map<String, Object> getCreatePhotoData() {
        return getResourceData("photos", "create");
    }

    public static Map<String, Object> getUpdatePhotoData() {
        return getResourceData("photos", "update");
    }

    public static Map<String, Object> getPatchPhotoData() {
        return getResourceData("photos", "patch");
    }

    public static int getExpectedResourceCount(String resource) {
        JsonNode countNode = ROOT.path("meta").path("resourceCounts").path(resource);
        if (!countNode.isNumber()) {
            throw new IllegalStateException("Missing expected resource count for: " + resource);
        }
        return countNode.asInt();
    }

    private static Map<String, Object> getResourceData(String resource, String operation) {
        return OBJECT_MAPPER.convertValue(ROOT.path(resource).path(operation), new TypeReference<>() {
        });
    }
}
