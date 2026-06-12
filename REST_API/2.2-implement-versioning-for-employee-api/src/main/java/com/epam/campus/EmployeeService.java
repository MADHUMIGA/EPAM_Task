package com.epam.campus;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // ================== CREATE ==================
    public EmployeeV1DTO createEmployeeV1(EmployeeV1DTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        return toV1DTO(employeeRepository.save(employee));
    }

    public EmployeeV2DTO createEmployeeV2(EmployeeV2DTO dto) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        return toV2DTO(employeeRepository.save(employee));
    }

    // ================== GET BY ID ==================
    public EmployeeV1DTO findV1EmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employee not found"));
        return toV1DTO(employee);
    }

    public EmployeeV2DTO findV2EmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employee not found"));
        return toV2DTO(employee);
    }

    // ================== GET ALL ==================
    public List<EmployeeV1DTO> findAllEmployeesV1(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return employeeRepository.findAll(pageable)
                .getContent()
                .stream()
                .map(this::toV1DTO)
                .toList();
    }

    public List<EmployeeV2DTO> findAllEmployeesV2(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return employeeRepository.findAll(pageable)
                .getContent()
                .stream()
                .map(this::toV2DTO)
                .toList();
    }

    // ================== UPDATE ==================
    public EmployeeV1DTO updateEmployeeV1(Long id, EmployeeV1DTO dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employee not found"));
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        return toV1DTO(employeeRepository.save(employee));
    }

    public EmployeeV2DTO updateEmployeeV2(Long id, EmployeeV2DTO dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employee not found"));
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        return toV2DTO(employeeRepository.save(employee));
    }

    // ================== DELETE ==================
    public void deleteEmployeeById(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new UserNotFoundException("Employee not found");
        }
        employeeRepository.deleteById(id);
    }

    // ================== DTO Mappers ==================
    private EmployeeV1DTO toV1DTO(Employee e) {
        EmployeeV1DTO dto = new EmployeeV1DTO();
        dto.setName(e.getName());
        dto.setEmail(e.getEmail());
        return dto;
    }

    private EmployeeV2DTO toV2DTO(Employee e) {
        EmployeeV2DTO dto = new EmployeeV2DTO();
        dto.setName(e.getName());
        dto.setEmail(e.getEmail());
        dto.setDepartment(e.getDepartment());
        dto.setSalary(e.getSalary());
        return dto;
    }
}