package com.epam.campus;

import java.util.*;
import java.util.regex.Pattern;

/**
 * Provides email validation utilities.
 */
public class EmailValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[^\\s@]+@[^\\s]+\\.[A-Za-zA-Z]{2,}$"
            // TLD and additional labels
    );



    /**
     * Returns a CustomEmailValidator that uses regex to validate emails.
     */
    public static CustomEmailValidator defaultValidator() {
        return email -> email != null && EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validates a list of email addresses using the provided CustomEmailValidator.
     *
     * @param emails    List of email addresses to validate.
     * @param validator CustomEmailValidator implementation.
     * @return List of validation results (true for valid, false for invalid).
     */
    public List<Boolean> validateEmails(List<String> emails, CustomEmailValidator validator) {
        List<Boolean> results = new ArrayList<>();
        for (String email : emails) {
            results.add(validator.validate(email));
        }
        return results;
    }
}
