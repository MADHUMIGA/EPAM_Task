package com.epam.campus;

import java.util.*;

public class CacheService {
    private final Map<String, CacheEntry> cache;

    public CacheService() {
        // insertion-order LinkedHashMap
        this.cache = new LinkedHashMap<>();
    }

    public void put(String key, String value) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Cache key cannot be empty");
        }
        cache.put(key.trim(), new CacheEntry(value));
    }

    public CacheEntry get(String key) {
        return cache.get(key);
    }

    public Map<String, CacheEntry> getAll() {
        return cache;
    }
}
