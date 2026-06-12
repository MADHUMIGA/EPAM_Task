package com.epam.campus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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



}
