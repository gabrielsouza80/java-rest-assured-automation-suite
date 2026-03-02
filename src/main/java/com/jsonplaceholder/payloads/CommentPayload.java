package com.jsonplaceholder.payloads;

import java.util.HashMap;
import java.util.Map;

public final class CommentPayload {

    private CommentPayload() {
    }

    public static Map<String, Object> create(int postId, String name, String email, String body) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("postId", postId);
        payload.put("name", name);
        payload.put("email", email);
        payload.put("body", body);
        return payload;
    }

    public static Map<String, Object> update(int id, int postId, String name, String email, String body) {
        Map<String, Object> payload = create(postId, name, email, body);
        payload.put("id", id);
        return payload;
    }

    public static Map<String, Object> patch(String name) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        return payload;
    }
}
