package com.epam.campus;

import java.util.Scanner;

/**
 * Entry point of the application.
 */
public class App {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        try (sc) {       //try with resource
            int age = 0;
            InputValidator inputValidate = new InputValidator(sc);
            age = inputValidate.isValidDigit("Enter Your Age: ");
            inputValidate.validateRange(age);
            System.out.println("Process Successful. Age: " + age);
        } catch (UnderAgeException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Program Executed!!");
        }


    }
}
