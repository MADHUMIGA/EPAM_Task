package com.epam.campus;


public class UserValidator {

    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Name. Name should not be null or empty.");
        }
        return name;
    }


    public static int validateAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Invalid Age. Age should be greater than 0.");
        }
        return age;
    }

    public static String validateAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Address. Address should not be null or empty.");
        }
        return address;
    }

    public static String validateContact(String contact) {
        if (contact == null || contact.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Contact. Contact should not be null or empty.");
        }

        // Remove spaces
        contact = contact.trim();

        // Check if it contains only digits
        if (!contact.matches("\\d+")) {
            throw new IllegalArgumentException("Invalid Contact. Mobile number should contain digits only.");
        }

        // Check length (assuming 10 digits for mobile number)
        if (contact.length() != 10) {
            throw new IllegalArgumentException("Invalid Contact. Mobile number should be exactly 10 digits.");
        }

        // Optional: you could also check for valid prefixes like 6,7,8,9
        if (!contact.startsWith("6") && !contact.startsWith("7") &&
                !contact.startsWith("8") && !contact.startsWith("9")) {
            throw new IllegalArgumentException("Invalid Contact. Mobile number should start with 6, 7, 8, or 9.");
        }

        return contact;
    }

}
