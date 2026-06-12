package com.epam.campus;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeService {
    /**
     * Groups employees by their department.
     *
     * @param employees List of Employee objects.
     * @return Map where the key is the department name and the value is the list of employees in that department.
     */
    public Map<String, List<Employee>> groupEmployeesByDepartment(List<Employee> employees) {
        if (employees == null) {
            return null; // Handle null input gracefully
        }

        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

    }
}