package com.epam.campus;

import com.epam.campus.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import java.util.Scanner;

@SpringBootApplication
public class CampusSpringApplication implements CommandLineRunner {
    private final BookService bookService;

    public CampusSpringApplication(BookService bookService) {
        this.bookService = bookService;
    }

    public static void main(String[] args) {
        SpringApplication.run(CampusSpringApplication.class, args);
    }

    @Override
    public void run(String... args) {

        try {
            System.out.println("Available Books:");
            bookService.getAvailableBooks()
                    .forEach(System.out::println);

            Scanner scanner = new Scanner(System.in);
            System.out.print("\nEnter book name to check availability: ");
            String input = scanner.nextLine();

            if (bookService.isBookAvailable(input)) {
                System.out.println("Book is available.");
            } else {
                System.out.println("Book not found.");
            }

        } catch (IllegalStateException ex) {
            System.out.println("Inventory Error: " + ex.getMessage());
        }

    }
}
