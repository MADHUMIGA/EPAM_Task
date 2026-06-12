package com.epam.campus;

public class StringValidator {
    private static final String INVALID_NAME_MSG ="String must contain only alphabets";
    private static final String EMPTY_NAME_MSG = "String cannot be empty/null";


    /**
     * Validates String
     * @param name input String
     * @return name if valid else throw exception
     */
    public static String validateString(String name) {
        if (name == null) {
            throw new IllegalArgumentException(EMPTY_NAME_MSG);
        }
        name =name.trim();
        if (name.equalsIgnoreCase("null") || name.isEmpty() ) {
            throw new IllegalArgumentException(EMPTY_NAME_MSG);
        }
        // Optional: only letters and spaces
        if (!name.matches("[A-Za-z ]+")) {
            throw new IllegalArgumentException(INVALID_NAME_MSG);
        }
        return name.trim();
    }

}
