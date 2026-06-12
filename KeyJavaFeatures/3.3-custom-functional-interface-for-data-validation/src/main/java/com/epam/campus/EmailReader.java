package com.epam.campus;


import java.util.*;
import java.util.Scanner;
/**
 * Generic input reader for console input.
 */
public class EmailReader implements AutoCloseable {

    private final Scanner sc = new Scanner(System.in);

    /**
     * Reads a validated positive integer from console.
     */
    public int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = sc.nextLine().trim();
                int value = Integer.parseInt(input);
                if (value <= 0) {
                    System.out.println("Please enter a positive integer.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Try again.");
            }
        }
    }

    /**
     * Reads a non-empty string from console.
     */
    public String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Try again.");
        }
    }

    @Override
    public void close() {
        sc.close();
    }
}