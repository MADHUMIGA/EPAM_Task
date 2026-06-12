package com.epam.campus;

import java.util.List;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        try {
            InputReader reader = new InputReader();
            StringService service = new StringService();

            List<String> strings = reader.readStrings();
            InputValidator.validate(strings);

            boolean result = service.hasStringLengthGreaterThanFive(strings);
            ResultPrinter.printResult(result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
