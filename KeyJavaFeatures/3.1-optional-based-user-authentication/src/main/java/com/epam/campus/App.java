package com.epam.campus;

import com.epam.campus.exception.UserNotFoundException;
import com.epam.campus.model.User;
import com.epam.campus.printer.UserPrinter;
import com.epam.campus.reader.UserReader;
import com.epam.campus.service.AuthenticationService;

import java.util.*;
import java.util.Optional;

/**
 * Implemented a user authentication system using Optional.
 * Check if a user exists in a list, and return the user's details or an error message if the user is not found.
 */
public class App {
    public static void main(String[] args) {

        // Dynamic user list
        List<User> users = new ArrayList<>();

        try (UserReader reader = new UserReader()) {

            System.out.println("Create users:");
            for (int i = 0; i < 3; i++) {
                String name = reader.readName();
                String email = reader.readEmail();
                users.add(new User(name, email));
            }

            AuthenticationService authService = new AuthenticationService(users);
            UserPrinter printer = new UserPrinter();

            // Authenticate
            System.out.println("\nAuthentication:");
            String authName = reader.readName();
            Optional<User> userOpt = authService.authenticate(authName);

            printer.printResult(userOpt.get());

        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
