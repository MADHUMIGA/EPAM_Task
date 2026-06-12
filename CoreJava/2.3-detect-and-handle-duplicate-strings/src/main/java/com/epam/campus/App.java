package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

/**
 * Demonstration application for duplicate detection.
 */
public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IDuplicateDetector detector = new DuplicateDetector();

        System.out.print("Enter number of strings: ");
        int n = readInt(scanner);

        List<String> items = new ArrayList<>(n);
        System.out.println("Enter strings (type exactly 'null' to insert a null value):");

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            if ("null".equals(line)) {
                items.add(null);
            } else {
                items.add(line);
            }
        }

        Set<String> duplicates = detector.findDuplicates(items);

        System.out.println("\nDetected Duplicates:");
        if (duplicates.isEmpty()) {
            System.out.println("No duplicates found.");
        } else {
            for (String d : duplicates) {
                System.out.println(d == null ? "null" : d);
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String s = scanner.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v < 0) {
                    System.out.print("Please enter a non-negative number: ");
                    continue;
                }
                return v;
            } catch (NumberFormatException ex) {
                System.out.print("Invalid number. Please enter again: ");
            }
        }
    }
}
