package com.epam.campus;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Utility class responsible for validating user input.
 */
public class InputValidator {

    public static final String INVALID_INPUT_MSG = "Invalid input. Please enter valid integer";
    public static final String UNDER_AGE_MSG = "Age should be greater than or equal to 18";

    final Scanner sc;


    public InputValidator(Scanner sc){
        this.sc=sc;
    }

    /**
     * @param message the prompt message shown to the user
     * @return a valid integer entered by the user
     */
    public int isValidDigit(String message){
        int digit;
        while(true){
            System.out.println(message);
            try {
                digit = sc.nextInt();
                return digit;
            } catch(InputMismatchException e){
                sc.nextLine();
                System.out.println(INVALID_INPUT_MSG);
            }
        }
    }

    public void validateRange(int digit){
        if(digit<18){
            throw new UnderAgeException(UNDER_AGE_MSG);
        }

    }
}
