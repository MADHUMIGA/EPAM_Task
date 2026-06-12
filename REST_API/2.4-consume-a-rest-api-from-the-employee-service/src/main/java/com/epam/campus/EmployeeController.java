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


    //Endpoint to get Employee with Weather
    @GetMapping(value="/with-weather/{id}",
            produces = {"application/json","application/xml"}
    )
    public EmployeeWithWeatherDTO getEmployeeWithWeather(@PathVariable Long id,
                                           @RequestParam String city){
        return  employeeService.findEmployeeWithWeather(id,city);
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



}
