package com.jsonplaceholder.payloads;

import java.util.HashMap;
import java.util.Map;

public final class PhotoPayload {

    private PhotoPayload() {
    }

    public static Map<String, Object> create(int albumId, String title, String url, String thumbnailUrl) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("albumId", albumId);
        payload.put("title", title);
        payload.put("url", url);
        payload.put("thumbnailUrl", thumbnailUrl);
        return payload;
    }

    public static Map<String, Object> update(int id, int albumId, String title, String url, String thumbnailUrl) {
        Map<String, Object> payload = create(albumId, title, url, thumbnailUrl);
        payload.put("id", id);
        return payload;
    }

    public static Map<String, Object> patch(String title) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", title);
        return payload;
    }
}
