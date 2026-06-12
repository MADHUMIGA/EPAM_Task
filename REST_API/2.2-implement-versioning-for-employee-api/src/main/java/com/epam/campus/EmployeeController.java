package com.epam.campus;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ================== CREATE ==================
    @PostMapping(value = "/v1/add",
            consumes = {"application/json","application/xml"},
            produces = {"application/json","application/xml"})
    public EmployeeV1DTO addEmployeeV1(@Valid @RequestBody EmployeeV1DTO dto) {
        return employeeService.createEmployeeV1(dto);
    }

    @PostMapping(value = "/v2/add",
            consumes = {"application/json","application/xml"},
            produces = {"application/json","application/xml"})
    public EmployeeV2DTO addEmployeeV2(@Valid @RequestBody EmployeeV2DTO dto) {
        return employeeService.createEmployeeV2(dto);
    }

    // ================== GET BY ID ==================
    // V1: URI versioning
    @GetMapping(value = "/v1/get-by-id/{id}",
            produces = {"application/json","application/xml"})
    public EmployeeV1DTO getEmployeeV1ById(@PathVariable Long id) {
        return employeeService.findV1EmployeeById(id);
    }

    // V2: Header versioning
    @GetMapping(value = "/get-by-id/{id}",
            headers = "X-API-VERSION=2",
            produces = {"application/json","application/xml"})
    public EmployeeV2DTO getEmployeeV2ById(@PathVariable Long id) {
        return employeeService.findV2EmployeeById(id);
    }

    // Default GET if no version specified -> fallback to V1
    @GetMapping(value = "/get-by-id/{id}",
            produces = {"application/json","application/xml"})
    public EmployeeV1DTO getEmployeeDefault(@PathVariable Long id) {
        return employeeService.findV1EmployeeById(id);
    }

    // ================== GET ALL ==================
    @GetMapping(value = "/v1/get-all",
            produces = {"application/json","application/xml"})
    public List<EmployeeV1DTO> getAllEmployeeV1(@RequestParam(defaultValue="0") int page,
                                                @RequestParam(defaultValue="5") int size,
                                                @RequestParam(defaultValue="id") String sortBy,
                                                @RequestParam(defaultValue="asc") String direction) {
        return employeeService.findAllEmployeesV1(page, size, sortBy, direction);
    }

    @GetMapping(value = "/v2/get-all",
            headers = "X-API-VERSION=2",
            produces = {"application/json","application/xml"})
    public List<EmployeeV2DTO> getAllEmployeeV2(@RequestParam(defaultValue="0") int page,
                                                @RequestParam(defaultValue="5") int size,
                                                @RequestParam(defaultValue="id") String sortBy,
                                                @RequestParam(defaultValue="asc") String direction) {
        return employeeService.findAllEmployeesV2(page, size, sortBy, direction);
    }

    // Default GET ALL -> fallback to V1
    @GetMapping(value = "/get-all",
            produces = {"application/json","application/xml"})
    public List<EmployeeV1DTO> getAllEmployeeDefault(@RequestParam(defaultValue="0") int page,
                                                     @RequestParam(defaultValue="5") int size,
                                                     @RequestParam(defaultValue="id") String sortBy,
                                                     @RequestParam(defaultValue="asc") String direction) {
        return employeeService.findAllEmployeesV1(page, size, sortBy, direction);
    }

    // ================== UPDATE ==================
    @PutMapping(value = "/v1/update/{id}",
            consumes = {"application/json","application/xml"},
            produces = {"application/json","application/xml"})
    public EmployeeV1DTO updateEmployeeV1(@PathVariable Long id, @Valid @RequestBody EmployeeV1DTO dto) {
        return employeeService.updateEmployeeV1(id, dto);
    }

    @PutMapping(value = "/v2/update/{id}",
            consumes = {"application/json","application/xml"},
            produces = {"application/json","application/xml"})
    public EmployeeV2DTO updateEmployeeV2(@PathVariable Long id, @Valid @RequestBody EmployeeV2DTO dto) {
        return employeeService.updateEmployeeV2(id, dto);
    }

    // ================== DELETE ==================
    @DeleteMapping(value = "/v1/delete-by-id/{id}")
    public void deleteEmployeeV1(@PathVariable Long id) {
        employeeService.deleteEmployeeById(id);
    }

    @DeleteMapping(value = "/v2/delete-by-id/{id}",
            headers = "X-API-VERSION=2")
    public void deleteEmployeeV2(@PathVariable Long id) {
        employeeService.deleteEmployeeById(id);
    }

}
