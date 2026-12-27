package com.jsonplaceholder.payloads;

import java.util.HashMap;
import java.util.Map;

public final class TodoPayload {

    private TodoPayload() {
    }

    public static Map<String, Object> create(String title, boolean completed, int userId) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", title);
        payload.put("completed", completed);
        payload.put("userId", userId);
        return payload;
    }

    public static Map<String, Object> update(int id, String title, boolean completed, int userId) {
        Map<String, Object> payload = create(title, completed, userId);
        payload.put("id", id);
        return payload;
    }

    public static Map<String, Object> patch(boolean completed) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("completed", completed);
        return payload;
    }
}
