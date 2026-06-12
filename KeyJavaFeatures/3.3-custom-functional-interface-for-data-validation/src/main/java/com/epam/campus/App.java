package com.epam.campus;


import java.util.*;

/**
 * Main application to demonstrate custom email validation.
 */
public class App {

    public static void main(String[] args) {

        try (EmailReader reader = new EmailReader()) {

            // Read number of emails
            int count = reader.readInt("How many emails do you want to validate? ");

            // Read emails
            List<String> emails = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                String email = reader.readString("Enter email " + (i + 1) + ": ");
                emails.add(email);
            }

            // Validation
            EmailValidator validatorUtil = new EmailValidator();
            CustomEmailValidator validator = EmailValidator.defaultValidator();

            List<Boolean> results = validatorUtil.validateEmails(emails, validator);

            // Print
            EmailPrinter printer = new EmailPrinter();
            printer.printResults(emails, results);

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}