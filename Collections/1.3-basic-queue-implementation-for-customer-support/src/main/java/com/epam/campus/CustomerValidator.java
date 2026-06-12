package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CustomerValidator {

    private static final String INVALID_NAME_MSG ="Name must contain only alphabets";
    private static final String EMPTY_NAME_MSG = "Customer name cannot be empty/null";
    private static final String EMPTY_ISSUE_MSG = "Issue description cannot be empty";

    /**
     * Validates customer name
     * @param name input customer name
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
     * Validates customer issue
     * @param issue input customer issue
     * @return issue if valid else throw exception
     */
    public static String validateIssue(String issue) {
        if (issue == null || issue.trim().isEmpty()) {
            throw new IllegalArgumentException(EMPTY_ISSUE_MSG);
        }
        return issue.trim();
    }

    /**
     * Validates customer priority
     * @param priority input customer name
     * @return Priority if valid else throw exception
     */
    public static Priority validatePriority(int priority) {
        return Priority.fromCode(priority);
    }





}
