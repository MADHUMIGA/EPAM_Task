package com.epam.campus;

import java.util.Scanner;

/**
 * Main application class managing user interaction and division execution.
 */
public class DivisionApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        InputValidator inputValidate=new InputValidator(sc);
        DivisorValidator divValidate=new DivisorValidator();

        int dividend = inputValidate.isValidDigit("Enter dividend");
        int divisor = inputValidate.isValidDigit("Enter divisor");

        int result=0;
        try{
            result = divValidate.divide(dividend,divisor);
            System.out.println("Result: "+result);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("Program Executed!!");
            sc.close();
        }

    }
}
