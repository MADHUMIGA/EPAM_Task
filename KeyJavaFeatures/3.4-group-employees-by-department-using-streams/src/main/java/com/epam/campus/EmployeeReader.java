package com.epam.campus;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeReader {

    private final Scanner sc = new Scanner(System.in);

    /**
     * Reads employees from console input.
     */
    public List<Employee> readEmployees() {
        List<Employee> employees = new ArrayList<>();
        System.out.print("Enter number of employees: ");
        int n = readInteger();

        for (int i = 0; i < n; i++) {
            System.out.printf("Enter name of employee %d: ", i + 1);
            String name = EmployeeValidator.validateName(sc.nextLine());

            System.out.printf("Enter salary of employee %d: ", i + 1);
            double salary = EmployeeValidator.validateSalary(sc.nextLine());

            System.out.printf("Enter department of employee %d: ", i + 1);
            String department = EmployeeValidator.validateDepartment(sc.nextLine());

            employees.add(new Employee(name, salary, department));
        }
        return employees;
    }

    private int readInteger() {
        while (true) {
            try {
                String input = sc.nextLine();
                return Integer.parseInt(input.trim());
            } catch (Exception e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }
}
