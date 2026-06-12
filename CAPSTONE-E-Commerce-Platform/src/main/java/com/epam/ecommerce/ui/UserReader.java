package com.epam.ecommerce.ui;

import com.epam.ecommerce.user.model.User;
import com.epam.ecommerce.user.service.UserService;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserReader {

    private final Scanner scanner;
    private final UserService userService;

    public UserReader(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }


    private static final String EMAIL_REGEX="^[A-Za-z0-9][A-Za-z0-9._%+-]*@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final String PASSWORD_REGEX="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@_.])[A-Za-z\\d@_.]{8,}$";


    public void readRegisterUser(){
        String name = validateName();
        String email = validateEmail();
        String password = validatePassword();

        try{
            userService.registerUser(name,email,password);
            System.out.println("User Registered Successfully!\nLogin to continue...");
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }

    public User readLoginUser() {

        while (true) {

            System.out.println("Enter Email:");
            String email = scanner.nextLine();

            if (email == null || email.trim().isEmpty()) {
                System.out.println("Email cannot be empty!");
                continue;
            }

            System.out.println("Enter Password:");
            String password = scanner.nextLine();

            if (password == null || password.trim().isEmpty()) {
                System.out.println("Password cannot be empty!");
                continue;
            }

            try {
                User user = userService.login(email, password);
                System.out.println("Welcome Back, " + user.getName() + "!");
                return user;

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }


    public String validateName(){
        while(true){
            System.out.println("Enter your Name:");
            String name = scanner.nextLine();

            if(name.trim().isEmpty()){
                System.out.println("Name cannot be empty!!");
            }
            else{
                return name;
            }

        }
    }

    public String validateEmail(){
        while(true){
            System.out.println("Enter Email ID:");
            String email = scanner.nextLine();

            if(email.trim().isEmpty()){
                System.out.println("Email cannot be empty!!");
            }

            Pattern pattern = Pattern.compile(EMAIL_REGEX,Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(email);
            if(!matcher.matches()){
                System.out.println("Invalid Email!");
            }
            else{
                return email;
            }
        }
    }

    public String validatePassword(){
        while(true){
            System.out.println("Enter Password:");
            String password = scanner.nextLine();

            if(password.trim().isEmpty()){
                System.out.println("Password cannot be empty!!");
            }

            Pattern pattern = Pattern.compile(PASSWORD_REGEX);
            Matcher matcher = pattern.matcher(password);
            if (!matcher.matches()) {
                System.out.println(
                        "Password must contain at least:\n" +
                                "- 1 uppercase letter\n" +
                                "- 1 lowercase letter\n" +
                                "- 1 digit\n" +
                                "- 1 special character (@ _ .)\n" +
                                "- Minimum 8 characters"
                );
            }
            else{
                return password;
            }
        }
    }

    public void readUpdateUser(User currentUser) {

        String newName = validateName();
        String newEmail = validateEmail();
        String newPassword = validatePassword();

        try {
            userService.updateUser(
                    currentUser.getEmail(),
                    newName,
                    newEmail,
                    newPassword
            );

            System.out.println("Profile updated successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public void readDeleteUser(User currentUser) {

        System.out.println("Are you sure? (yes/no)");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            try {
                userService.deleteUser(currentUser.getEmail());
                System.out.println("Account deleted successfully.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
}
