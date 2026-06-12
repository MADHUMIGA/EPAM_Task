package com.epam.campus;

import java.util.List;

public class InputValidator {
    public static void validate(List<String> list) {
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List cannot be empty");
        }

        for (String s : list) {
            if (s == null || s.trim().isEmpty()) {
                throw new IllegalArgumentException("Strings cannot be null or empty");
            }
        }
    }
}
