package com.epam.campus;

import java.util.Optional;

public class CheckNullString {
    private static final String DEFAULT_VALUE = "Default String";

    /**
     * checks null for string
     * @param input string
     * @return string if null return default string
     */
    public String getSafeString(String input) {
        return Optional.ofNullable(input)
                .map(String::trim)                 // remove spaces
                .filter(s -> !s.isEmpty())         // reject ""
                .filter(s -> !s.equalsIgnoreCase("null")) // reject "null"
                .orElse(DEFAULT_VALUE);
    }
}
