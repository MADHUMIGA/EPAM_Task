package com.epam.campus;

import java.util.Scanner;

public class RangeReader {
    Scanner sc = new Scanner(System.in);


    /**
     * reads input
     * @return valid integer
     */
    public int readInteger() {
        while (true) {
            try {
                String input = sc.nextLine();
                return RangeValidator.validateInteger(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

    }



}
