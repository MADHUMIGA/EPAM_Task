package com.epam.campus;


import java.time.*;
import java.time.format.*;

public class InputValidator {
    private static final String INVALID_NAME_MSG ="Name must contain only alphabets";
    private static final String EMPTY_NAME_MSG = "Task name cannot be empty/null";
    private static final String EMPTY_Description_MSG = "Description cannot be empty";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Validates Task name
     * @param name input Task name
     * @return name if valid else throw exception
     */
    public static String validateName(String name) {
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

    /**
     * Validates Task Description
     * @param description input Task Description
     * @return Description if valid else throw exception
     */
    public static String validateDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException(EMPTY_Description_MSG);
        }
        return description.trim();
    }

    /**
     * validates input date
     * @param input deadline date
     * @return valid date
     */
    public static LocalDate validateDate(String input) {

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Date cannot be empty");
        }

        try {
            return LocalDate.parse(input.trim(), DATE_FORMAT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Invalid date format. Use yyyy-MM-dd"
            );
        }
    }
}
