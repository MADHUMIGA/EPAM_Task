package com.epam.campus;

import java.util.Scanner;

/**
 * Use an ArrayDeque to simulate browser history.
 * Implement methods to go back and forward in the history.
 */
public class App {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        String homePage;

        while (true) {
            System.out.println("Search Google or type a Url ! \uD83D\uDD0D");
            try {
                homePage = UrlValidator.isValid(sc.nextLine());
                break; // valid input → exit loop
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }


        BrowserHistory history=new BrowserHistory(homePage);

        while(true){
            System.out.println("-------------------------------------");
            System.out.println("\n1. Visit new page");
            System.out.println("2. Back");
            System.out.println("3. Forward");
            System.out.println("4. Show current page");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");


            String choice = sc.nextLine();

                switch (choice) {
                    case "1" -> {
                        System.out.print("Enter URL: ");
                        try {
                            String validatedUrl = UrlValidator.isValid(sc.nextLine());
                            history.visit(validatedUrl);
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    case "2" -> {
                        if (!history.back()) {
                            System.out.println("No previous page");
                        }
                    }
                    case "3" -> {
                        if (!history.forward()) {
                            System.out.println("No forward page");
                        }
                    }
                    case "4" -> {
                        System.out.println("Current page: " + history.getCurrentPage());
                    }
                    case "0" -> {
                        System.out.println("Exiting browser...");
                        return;
                    }
                    default -> System.out.println("Invalid option");
                }
            }
        }

}
