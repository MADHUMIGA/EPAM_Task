package com.epam.campus.validator;

import java.util.regex.Pattern;

public class UserValidator {

    private static final String EMPTY_NAME_MSG = "Name cannot be null or empty";
    private static final String EMPTY_EMAIL_MSG = "Email cannot be null or empty";
    private static final String INVALID_EMAIL_MSG = "Email is invalid";

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(EMPTY_NAME_MSG);
        }
        return name.trim();
    }

    public static String validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(EMPTY_EMAIL_MSG);
        }
        email = email.trim();
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException(INVALID_EMAIL_MSG);
        }
        return email;
    }
}