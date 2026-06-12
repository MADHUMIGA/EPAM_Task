package com.epam.campus;

import java.util.*;

/**
 * Prints validation results.
 */
public class EmailPrinter {

    /**
     * Prints validation results alongside the emails.
     */
    public void printResults(List<String> emails, List<Boolean> results) {
        for (int i = 0; i < emails.size(); i++) {
            String status = results.get(i) ? "Valid" : "Invalid";
            System.out.println(emails.get(i) + " -> " + status);
        }
    }
}