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

    @PostMapping("/add")
    public Employee addEmployee(@Valid @RequestBody Employee employee){
       return  employeeService.createEmployee(employee);
    }

    @GetMapping("/get-all")
    public List<Employee> getAllEmployee(@RequestParam(defaultValue="0") int page,
                                         @RequestParam(defaultValue="5") int size){
        return  employeeService.findAllEmployee(page,size);
    }

    @GetMapping("/get-by-id/{id}")
    public Employee getEmployeeById(@PathVariable Long id){
        return  employeeService.findEmployeeById(id);
    }

    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable Long id,@Valid @RequestBody Employee employee){
        return  employeeService.updateEmployeeById(id,employee);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public void removeEmployee(@PathVariable Long id){
         employeeService.deleteEmployeeById(id);
    }

}
