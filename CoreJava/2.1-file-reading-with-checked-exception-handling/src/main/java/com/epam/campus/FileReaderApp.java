package com.epam.campus;

import java.util.Scanner;

public class FileReaderApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Fully configurable service
        FileReaderConfig config = new FileReaderConfig.Builder()
                .encoding("UTF-8")       // changeable
                .maxFileSize(5 * 1024 * 1024)
                .build();

        FileReaderService service = new AdvancedFileReaderService(config);

        try {
            System.out.print("Enter the file path: ");
            String filePath = scanner.nextLine().trim();

            service.readFile(filePath);

        } catch (FileReadingException e) {
            System.out.println("\nError: " + e.getMessage());

        } finally {
            scanner.close();
            System.out.println("\nProgram execution completed.");
        }
    }
}