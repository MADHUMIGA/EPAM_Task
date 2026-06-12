package com.epam.campus;

public class ResultPrinter {
    public static void printResult(boolean result) {
        if (result) {
            System.out.println("✔ At least one string has length greater than 5");
        } else {
            System.out.println("✘ No string has length greater than 5");
        }
    }
}
