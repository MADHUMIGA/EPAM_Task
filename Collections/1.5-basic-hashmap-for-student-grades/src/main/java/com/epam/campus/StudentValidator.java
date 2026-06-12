package com.epam.campus;

public class StudentValidator {
    private static final String INVALID_NAME_MSG ="Name must contain only alphabets";
    private static final String EMPTY_NAME_MSG = "Student name cannot be empty/null";


    /**
     * Validates Student name
     * @param name input Student name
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
     * Validates customer grade
     * @param grade input customer name
     * @return grade if valid else throw exception
     */
    public static Grade validateGrade(String grade) {
        return Grade.fromCode(grade);
    }
}
