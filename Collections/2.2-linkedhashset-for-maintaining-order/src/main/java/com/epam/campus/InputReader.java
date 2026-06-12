package com.epam.campus;

import java.util.Scanner;

public class InputReader {
    Scanner sc = new Scanner(System.in);

    /**
     * Validates Book count
     * @return count if valid else throw exception
     */
    public int readBookCount() {
        while (true) {
            try {
                System.out.println("Enter number of Books: ");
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
     * reads Book details
     *
     * @return Book object
     */
    public Book readBook() {

        String name;
        while (true) {
            try {
                System.out.print("Enter Book name: ");
                name = BookValidator.validateName(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return new Book(name);
    }
}
