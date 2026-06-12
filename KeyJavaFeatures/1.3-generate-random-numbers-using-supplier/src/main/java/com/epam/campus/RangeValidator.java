package com.epam.campus;

public class RangeValidator {

    private static final String INVALID_NUMBER_MSG = "Please enter a valid integer";

    /**
     * validates input
     * @param input input
     * @return valid input
     */
    public static int validateInteger(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(INVALID_NUMBER_MSG);
        }

        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_NUMBER_MSG);
        }

    }
}
