package com.epam.campus;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        EmployeeReader reader = new EmployeeReader();
        EmployeeService service = new EmployeeService();
        EmployeePrinter printer = new EmployeePrinter();

        // Read employees from console
        List<Employee> employees = reader.readEmployees();

        // Group by department
        Map<String, List<Employee>> grouped = service.groupEmployeesByDepartment(employees);

        // Print grouped employees
        printer.printGroupedEmployees(grouped);
    }
}