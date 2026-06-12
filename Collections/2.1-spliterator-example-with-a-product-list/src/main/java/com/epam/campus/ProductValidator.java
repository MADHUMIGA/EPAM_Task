package com.epam.campus;

public class ProductValidator {
    private static final String INVALID_NAME_MSG ="Name must contain only alphabets";
    private static final String EMPTY_NAME_MSG = "Product name cannot be empty/null";
    private static final String INVALID_PRICE_MSG ="Price must be greater than zero.";
    private static final String INVALID_LIMIT_MSG ="Price exceeds allowed limit!";

    /**
     * Validates Product name
     * @param name input Product name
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
     * Validates Product price
     * @param price input Product name
     * @return price if valid else throw exception
     */
    public static double validatePrice(double price) {
        if(price <=0){
            throw new IllegalArgumentException(INVALID_PRICE_MSG);
        }
        if (price > 1_000_000) {
            throw new IllegalArgumentException(INVALID_LIMIT_MSG);
        }
        return price;
    }
}
