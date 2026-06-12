package com.epam.campus;

public class StudentValidator {
    private static final String INVALID_NAME_MSG ="Name must contain only alphabets";
    private static final String EMPTY_NAME_MSG = "Student name cannot be empty/null";
    private static final String INVALID_ID_MSG = "Id should not be negative";


    /**
     *
     * @param id input id
     * @return id if valid else throw exception
     */
    public static int validateId(int id) {
        if(id<=0){
            throw new IllegalArgumentException(INVALID_ID_MSG);
        }
        return id;
    }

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

}
