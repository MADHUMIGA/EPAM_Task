package com.epam.campus;

import java.util.*;

public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();

    /**
     * adds employee to list
     * @param employee object
     */
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    /**
     * to get employee list
     * @return unmodifiable list
     */
    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    /**
     * prints employee based on salary
     */
    public void printEmployeesSortedBySalaryDesc() {
        List<Employee> sorted = new ArrayList<>(employees);
        // Sorting using Comparator for descending salary
        sorted.sort(Comparator.comparingDouble(Employee::getSalary).reversed());

        System.out.println("\nEmployees sorted by salary (descending):");
        sorted.forEach(System.out::println);
    }
}
