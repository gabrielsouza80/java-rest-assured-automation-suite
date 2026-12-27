package com.jsonplaceholder.payloads;

import java.util.HashMap;
import java.util.Map;

public final class UserPayload {

    private UserPayload() {
    }

    public static Map<String, Object> create(String name, String username, String email) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        payload.put("username", username);
        payload.put("email", email);
        return payload;
    }

    public static Map<String, Object> update(int id, String name, String username, String email) {
        Map<String, Object> payload = create(name, username, email);
        payload.put("id", id);
        return payload;
    }

    public static Map<String, Object> patch(String name) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        return payload;
    }
}
