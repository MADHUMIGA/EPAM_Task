package com.epam.campus;
import java.util.*;
/**
 * Creates a list of Employee objects with attributes name, age, and salary.
 * Use a Comparator to sort the employees by salary in descending order.
 */
public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeReader reader = new EmployeeReader(sc);
        EmployeeService service = new EmployeeService();

        System.out.print("How many employees do you want to add? ");
        int count;
        while (true) {
            try {
                count = Integer.parseInt(sc.nextLine());
                if (count <= 0) throw new IllegalArgumentException();
                break;
            } catch (Exception e) {
                System.out.println("Enter a valid positive number:");
            }
        }

        for (int i = 0; i < count; i++) {
            System.out.println("\nEmployee #" + (i + 1));
            Employee emp = reader.readEmployee();
            service.addEmployee(emp);
        }

        service.printEmployeesSortedBySalaryDesc();
    }
}
