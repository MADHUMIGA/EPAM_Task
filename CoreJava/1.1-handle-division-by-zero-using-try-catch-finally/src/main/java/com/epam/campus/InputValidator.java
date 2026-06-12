package com.epam.campus;

import java.util.InputMismatchException;
import java.util.Scanner;

public class InputValidator {


        private static final String INVALID_INPUT_MSG="Invalid input! Please enter a valid integer.";

        private final Scanner sc;

    public InputValidator(Scanner sc) {
        this.sc = sc;
    }

    /**
     * Reads an integer from user with retry mechanism.
     *
     * @param message prompt for the user input
     * @return validated integer
     */
    public int isValidDigit(String message){

        int digit;
            while(true){
                System.out.println(message);
                try {
                    digit = sc.nextInt();
                    return digit;
                }
                catch(InputMismatchException e){
                    sc.nextLine(); // CLEAR INVALID INPUT
                    System.out.println(INVALID_INPUT_MSG);
                }

            }
        }

}
