package com.epam.campus;

public class MovieValidator {

    /**
     * validates movie name
     * @param title name
     * @return valid name
     */
    public static String validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        return title.trim();
    }

    /**
     * validates movie year
     * @param year release year
     * @return valid year
     */
    public static int validateYear(int year) {
        if (year <= 1800 || year > 2100) {
            throw new IllegalArgumentException("Release year must be realistic");
        }
        return year;
    }

    /**
     * validates rating
     * @param rating movie rating
     * @return valid rating
     */
    public static double validateRating(double rating) {
        if (rating < 0 || rating > 10) {
            throw new IllegalArgumentException("Rating must be between 0 and 10");
        }
        return rating;
    }
}
