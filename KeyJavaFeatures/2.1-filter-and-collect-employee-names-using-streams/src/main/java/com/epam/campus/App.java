package com.epam.campus;

import java.util.List;
import java.util.Scanner;

/**
 * Filter and Collect Employee Names Using Streams
 */
public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeReader reader = new EmployeeReader(sc);
        EmployeeService service = new EmployeeService();
        FilterEmployeeBySalary filterEmployeeBySalary=new FilterEmployeeBySalary();
        EmployeePrinter employeePrinter=new EmployeePrinter();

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

        List<String> filteredNames=filterEmployeeBySalary.createStream(service.getEmployees());

        System.out.println("Employee names whose salary is greater than 50k :");
        employeePrinter.printNames(filteredNames);
    }
}
