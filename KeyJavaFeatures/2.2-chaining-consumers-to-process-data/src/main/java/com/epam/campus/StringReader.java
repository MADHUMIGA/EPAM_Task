package com.epam.campus;

import java.util.Scanner;

public class StringReader {

    Scanner sc=new Scanner(System.in);

    /**
     * Validates String count
     * @return count if valid else throw exception
     */
    public int readStringCount() {
        while (true) {
            try {
                System.out.println("Enter number of Strings: ");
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
     * reads String details
     */
    public String readString() {

        String string;
        while (true) {
            try {
                string = StringValidator.validateString(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return string;
    }
}
