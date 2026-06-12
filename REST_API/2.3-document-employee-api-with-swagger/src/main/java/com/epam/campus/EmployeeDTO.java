package com.epam.campus;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "Employee DTO")
public class EmployeeDTO {

    @Schema(description = "Employee name", example = "Madhu")
    @NotBlank(message = "Name cannot be empty")
    @Size(min = 2, max = 50)
    private String name;

    @Schema(description = "Employee email", example = "madhu@epam.com")
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email cannot be empty")
    private String email;

    @Schema(description = "Department", example = "IT")
    @NotBlank(message = "Department cannot be empty")
    private String department;

    @Schema(description = "Salary", example = "50000")
    @Positive(message = "Salary must be positive")
    private double salary;


    public EmployeeDTO() {
    }

    public EmployeeDTO(String name, String email, String department, double salary) {
        this.name = name;
        this.email=email;
        this.department = department;
        this.salary = salary;
    }



    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
