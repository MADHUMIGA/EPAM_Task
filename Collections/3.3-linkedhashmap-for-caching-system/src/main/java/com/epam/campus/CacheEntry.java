package com.epam.campus;

import java.time.LocalDateTime;

public class CacheEntry {

    private final String value;
    private final LocalDateTime createdAt;

    public CacheEntry(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Cache value cannot be empty");
        }
        this.value = value;
        this.createdAt = LocalDateTime.now();
    }

    public String getValue() {
        return value;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return value + " (createdAt=" + createdAt + ")";
    }
}