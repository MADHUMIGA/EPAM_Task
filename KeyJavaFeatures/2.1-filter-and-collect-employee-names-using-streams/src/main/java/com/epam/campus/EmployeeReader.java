package com.epam.campus;

import java.util.Scanner;

public class EmployeeReader {
    private final Scanner sc;

    public EmployeeReader(Scanner sc) {
        this.sc = sc;
    }

    /**
     * reads employee properties
     * @return employee object
     */
    public Employee readEmployee() {
        String name;
        while (true) {
            try {
                System.out.print("Enter employee name: ");
                name = EmployeeValidator.validateName(sc.nextLine());
                break;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        int age;
        while (true) {
            try {
                System.out.print("Enter employee age: ");
                age = EmployeeValidator.validateAge(Integer.parseInt(sc.nextLine()));
                break;
            } catch (Exception e) {
                System.out.println("Invalid age. Try again.");
            }
        }

        double salary;
        while (true) {
            try {
                System.out.print("Enter employee salary: ");
                salary = EmployeeValidator.validateSalary(Double.parseDouble(sc.nextLine()));
                break;
            } catch (Exception e) {
                System.out.println("Invalid salary. Try again.");
            }
        }

        return new Employee(name, age, salary);
    }
}
