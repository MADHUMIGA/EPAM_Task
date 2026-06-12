package com.epam.campus;

/**
 * Validator class provides common validation utilities.
 */
public final class Validator {

    // Private constructor to prevent instantiation
    private Validator() {}

    /**
     * Validates that a name is not null or blank.
     * @param name the name to validate
     * @param entity the type of entity (for better error messages)
     * @throws IllegalArgumentException if the name is invalid
     */
    public static void validateName(String name, String entity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(entity + " name cannot be null or empty");
        }
    }
}
