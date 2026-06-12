package com.epam.campus;

import java.util.Scanner;

public class InputReader {
    Scanner sc = new Scanner(System.in);

    /**
     * Validates student count
     * @return count if valid else throw exception
     */
    public int readStudentCount() {
        while (true) {
            try {
                System.out.println("Enter number of Students: ");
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
     * reads Student details
     *
     * @return Student object
     */
    public Student readStudent() {

        String name;
        while (true) {
            try {
                System.out.print("Enter Student name: ");
                name = StudentValidator.validateName(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        Grade grade;
        while (true) {
            try {

                System.out.print("Select choice O/A/B/C/D/U: ");

                grade = StudentValidator.validateGrade(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Invalid Grade! Select Valid Grade Number.");
            }
        }

        return new Student(name,grade);
    }
}
