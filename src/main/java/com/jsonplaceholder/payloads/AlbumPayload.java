package com.jsonplaceholder.payloads;

import java.util.HashMap;
import java.util.Map;

public final class AlbumPayload {

    private AlbumPayload() {
    }

    public static Map<String, Object> create(int userId, String title) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("userId", userId);
        payload.put("title", title);
        return payload;
    }

    public static Map<String, Object> update(int id, int userId, String title) {
        Map<String, Object> payload = create(userId, title);
        payload.put("id", id);
        return payload;
    }

    public static Map<String, Object> patch(String title) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", title);
        return payload;
    }
}
