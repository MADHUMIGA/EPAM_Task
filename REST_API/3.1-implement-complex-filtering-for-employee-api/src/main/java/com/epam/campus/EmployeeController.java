package com.epam.campus;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping(value="/add",
                 consumes = {"application/json","application/xml"},
                 produces = {"application/json","application/xml"}
                )
    public Employee addEmployee(@Valid @RequestBody EmployeeDTO employee){
       return  employeeService.createEmployee(employee);
    }


    @GetMapping(value="/get-all",
                produces = {"application/json","application/xml"}
               )
    public List<Employee> getAllEmployee(@RequestParam(defaultValue="0") int page,
                                         @RequestParam(defaultValue="5") int size,
                                         @RequestParam(defaultValue="id") String sortBy,
                                         @RequestParam(defaultValue="asc") String direction){
        return  employeeService.findAllEmployee(page,size,sortBy,direction);
    }

    @GetMapping(value="/get-by-id/{id}",
                produces = {"application/json","application/xml"}
               )
    public Employee getEmployeeById(@PathVariable Long id){
        return  employeeService.findEmployeeById(id);
    }


    @PutMapping(value = "/update/{id}",
                consumes = {"application/json","application/xml"},
                produces = {"application/json","application/xml"}
               )
    public Employee updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDTO employee){
        return  employeeService.updateEmployeeById(id,employee);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public void removeEmployee(@PathVariable Long id){
         employeeService.deleteEmployeeById(id);
    }

    //Filter Employee
    @GetMapping("/filter")
    public Page<Employee> filterEmployees(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Double minSalary,
            @RequestParam(required = false) Double maxSalary,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return employeeService.filterEmployees(
                department, minSalary, maxSalary, page, size, sortBy, direction);
    }
}
