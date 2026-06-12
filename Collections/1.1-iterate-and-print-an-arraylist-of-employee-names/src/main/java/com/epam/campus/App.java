package com.epam.campus;

import java.util.Iterator;
import java.util.Scanner;

/**
 * Iterate and Print an ArrayList of Employee Names
 */
public class App {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Employee employee=new Employee();
        EmployeeIterator employeeIterator =new EmployeeIterator(employee);


        System.out.println("Enter Count of Employees: ");
        int len = employee.readEmployeeCount(sc);

        System.out.println("Enter names of Employees: ");
        employee.addEmployee(len,sc);
        employeeIterator.iteratorPrintEmployee();
        employeeIterator.foreachPrintEmployee();


    }




}
