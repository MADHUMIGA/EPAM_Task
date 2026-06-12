package com.epam.campus.controller;



import com.epam.campus.dto.EmployeeResponse;
import com.epam.campus.entity.Employee;
import com.epam.campus.repository.EmployeeRepository;
import com.epam.campus.service.EmployeeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Get all employees
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<EmployeeResponse> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // Get employee by ID
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public EmployeeResponse getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }


    //  Get current logged-in user
    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public EmployeeResponse getCurrentUser(Authentication authentication) {// spring security automatically injects the authenticated user from security context
        String email = authentication.getName();
        return employeeService.getByEmail(email);
    }

    //  Public API (no token required)
    @GetMapping("/public")
    public String publicApi() {
        return "This is public API";
    }
}