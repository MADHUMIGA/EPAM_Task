package com.epam.campus.reader;

import com.epam.campus.validator.UserValidator;

import java.util.Scanner;

public class UserReader implements AutoCloseable {

    private final Scanner sc = new Scanner(System.in);

    public String readName() {
        while (true) {
            try {
                System.out.print("Enter user name: ");
                String input = sc.nextLine();
                return UserValidator.validateName(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public String readEmail() {
        while (true) {
            try {
                System.out.print("Enter email: ");
                String input = sc.nextLine();
                return UserValidator.validateEmail(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    @Override
    public void close() {
        sc.close();
    }
}