package com.epam.campus;

import java.util.*;

public class EmployeePrinter {
    /**
     * Prints employees grouped by department.
     */
    public void printGroupedEmployees(Map<String, List<Employee>> groupedEmployees) {
        groupedEmployees.forEach((dept, emps) -> {
            System.out.println("Department: " + dept);
            emps.forEach(e -> System.out.println("  - " + e));
        });
    }
}
