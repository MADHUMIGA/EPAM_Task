package com.epam.campus;

import java.util.Scanner;

public class InputReader {
    Scanner sc = new Scanner(System.in);

    /**
     * Validates Input count
     * @return count if valid else throw exception
     */
    public int readInputCount() {
        while (true) {
            try {
                System.out.println("Enter number of Inputs: ");
                int count = sc.nextInt();
                if (count <= 0) {
                    throw new IllegalArgumentException("Count should be greater than or equal to 1");
                }
                sc.nextLine();     //clear new line
                return count;
            } catch (Exception e) {
                System.out.println("Invalid count. Try again.");
                sc.nextLine();     //consume invalid input
            }

        }
    }


    /**
     * reads input
     * @return valid integer
     */
    public int readInteger() {
        while (true) {
            try {
                String input = sc.nextLine();
                return InputValidator.validateInteger(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

     }


    }

