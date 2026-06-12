package com.epam.campus;

public class EmployeeValidator {

    /**
     * validates name
     * @param name employee name
     * @return valid name
     */
    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty");
        }
        return name.trim();
    }

    /**
     * validates employee age
     * @param age employee age
     * @return valid age
     */
    public static int validateAge(int age) {
        if (age <= 0 || age > 100) {
            throw new IllegalArgumentException("Age must be realistic");
        }
        return age;
    }

    /**
     * validates salary
     * @param salary employee salary
     * @return valid salary
     */
    public static double validateSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        return salary;
    }
}
