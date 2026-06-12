package com.epam.campus.service;


import com.epam.campus.dto.EmployeeResponse;
import com.epam.campus.entity.Employee;
import com.epam.campus.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Get all employees
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(emp -> new EmployeeResponse(
                        emp.getId(),
                        emp.getName(),
                        emp.getEmail()
                ))
                .toList();
    }

    // Get employee by ID
    public EmployeeResponse getEmployeeById(Long id) {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));

        return new EmployeeResponse(
                emp.getId(),
                emp.getName(),
                emp.getEmail()
        );
    }

    // Get employee by email (used internally)
    public EmployeeResponse getByEmail(String email) {
        Employee emp = employeeRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));

        return new EmployeeResponse(
                emp.getId(),
                emp.getName(),
                emp.getEmail()
        );
    }
}