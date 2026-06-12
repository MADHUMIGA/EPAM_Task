package com.epam.campus;


public class EmployeeValidator {

    private static final String INVALID_NAME_MSG = "Employee name cannot be empty";
    private static final String INVALID_DEPT_MSG = "Department cannot be empty";
    private static final String INVALID_SALARY_MSG = "Salary must be positive";

    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(INVALID_NAME_MSG);
        }
        return name.trim();
    }

    public static String validateDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException(INVALID_DEPT_MSG);
        }
        return department.trim();
    }

    public static double validateSalary(String salaryStr) {
        try {
            double salary = Double.parseDouble(salaryStr.trim());
            if (salary <= 0) {
                throw new IllegalArgumentException(INVALID_SALARY_MSG);
            }
            return salary;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_SALARY_MSG);
        }
    }
}
