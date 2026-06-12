package com.epam.campus;

import java.util.Scanner;

public class InputReader {
    Scanner sc = new Scanner(System.in);

    /**
     * Validates Student count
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
        int id;
        while(true){
            try{
                System.out.print("Enter Student id: ");
                id = StudentValidator.validateId(Integer.parseInt(sc.nextLine()));
                break;
            }catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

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
        return new Student(id,name);
    }
}
