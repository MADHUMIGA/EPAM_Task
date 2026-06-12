package com.epam.campus;

public class NumberValidator {

    private static final String INVALID_NUMBER_MSG = "Please enter a valid integer";

    /**
     * validates input number
     * @param input input number
     * @return valid number
     */
    public static int validateInteger(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (Exception e) {
            throw new IllegalArgumentException(INVALID_NUMBER_MSG);
        }
    }
}
