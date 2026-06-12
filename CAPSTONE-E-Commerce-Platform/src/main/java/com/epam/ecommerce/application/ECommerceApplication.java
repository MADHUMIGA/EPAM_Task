package com.epam.ecommerce.application;

import com.epam.ecommerce.ui.UserReader;
import com.epam.ecommerce.user.model.User;
import com.epam.ecommerce.user.service.UserService;

import java.util.Scanner;

public class ECommerceApplication {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        UserService userService=new UserService();
        UserReader userReader=new UserReader(userService,scanner);

        System.out.println("Shop Online at Epam India \uD83D\uDECD\uFE0F ");

        User user = null;

        while (user == null) {

            System.out.println("Choose Register/Login");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            String input = scanner.nextLine();

            if (!input.matches("\\d+")) {
                System.out.println("Please enter a valid number(1/2/3)");
                continue;
            }

            int choice = Integer.parseInt(input);

            switch (choice) {
                case 1 -> {
                    userReader.readRegisterUser();
                    user = userReader.readLoginUser();
                }
                case 2 -> {
                    user = userReader.readLoginUser();
                }
                case 3 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }

        Controller controller=RoleFactory.getController(user.getRole());
        controller.handleUserSession(user);



    }
}


