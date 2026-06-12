package com.epam.campus;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@Tag(name = "Employee API", description = "CRUD operations for Employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @Operation(summary = "Post Employee",
            description = "Create new employee and returns basic employee details")
    @PostMapping(value="/add",
                 consumes = {"application/json","application/xml"},
                 produces = {"application/json","application/xml"}
                )
    public Employee addEmployee(@Valid @RequestBody EmployeeDTO employee){
       return  employeeService.createEmployee(employee);
    }


    @Operation(summary = "Get All Employee",
            description = "Returns List of employee details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee found"),
            @ApiResponse(responseCode = "404", description = "Employee not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping(value="/get-all",
                produces = {"application/json","application/xml"}
               )
    public List<Employee> getAllEmployee(@Parameter(description = "Page number") @RequestParam(defaultValue="0") int page,
                                         @Parameter(description = "Page size") @RequestParam(defaultValue="5") int size,
                                         @Parameter(description = "Sort field") @RequestParam(defaultValue="id") String sortBy,
                                         @Parameter(description = "Sort direction") @RequestParam(defaultValue="asc") String direction){
        return  employeeService.findAllEmployee(page,size,sortBy,direction);
    }


    @Operation(summary = "Get Employee by ID",
            description = "Returns basic employee details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee found"),
            @ApiResponse(responseCode = "404", description = "Employee not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping(value="/get-by-id/{id}",
                produces = {"application/json","application/xml"}
               )
    public Employee getEmployeeById(@PathVariable Long id){
        return  employeeService.findEmployeeById(id);
    }


    @Operation(summary = "Update Employee by ID",
            description = "update and returns basic employee details")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee found"),
            @ApiResponse(responseCode = "404", description = "Employee not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PutMapping(value = "/update/{id}",
                consumes = {"application/json","application/xml"},
                produces = {"application/json","application/xml"}
               )
    public Employee updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDTO employee){
        return  employeeService.updateEmployeeById(id,employee);
    }


    @Operation(summary = "Delete Employee by ID",
            description = "Removes the Employee details from table")
    @DeleteMapping("/delete-by-id/{id}")
    public void removeEmployee(@PathVariable Long id){
         employeeService.deleteEmployeeById(id);
    }

}
