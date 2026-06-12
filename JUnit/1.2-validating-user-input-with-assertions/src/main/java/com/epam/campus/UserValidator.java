package com.epam.campus;

public class UserValidator {
    /**
     * Validates if the given email address is valid.
     * Basic checks include:
     * - Email is not null or empty
     * - Contains exactly one @ symbol
     * - Has characters before and after @ symbol
     * - Has a domain with at least one dot
     */
    public boolean isValidEmail(String email) {
        // Check if email is null or empty
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        // Check if email contains exactly one @ symbol
        if (!email.contains("@") || email.indexOf("@") != email.lastIndexOf("@")) {
            return false;
        }

        // Split email into local part and domain
        String[] parts = email.split("@");
        if (parts.length != 2) {
            return false;
        }

        String localPart = parts[0];
        String domain = parts[1];

        // Check if local part and domain are not empty
        if (localPart.isEmpty() || domain.isEmpty()) {
            return false;
        }

        // Check if domain contains at least one dot
        if (!domain.contains(".")) {
            return false;
        }

        // Check if domain ends with a dot
        if (domain.endsWith(".")) {
            return false;
        }

        return true;
    }
}
