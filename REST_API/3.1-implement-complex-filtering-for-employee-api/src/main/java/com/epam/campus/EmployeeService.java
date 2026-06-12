package com.epam.campus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(EmployeeDTO dto){
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setDepartment(dto.getDepartment());
        employee.setSalary(dto.getSalary());
        employee.setEmail(dto.getEmail());

        return employeeRepository.save(employee);
    }

    public List<Employee> findAllEmployee(int page,int size,  String sortBy,
                                           String direction){
        //Sorting logic
        Sort sort = direction.equalsIgnoreCase("desc")?
                 Sort.by(sortBy).descending(): Sort.by(sortBy).ascending();

        //Pagination logic
        Pageable pageable = PageRequest.of(page,size,sort);

        return employeeRepository.findAll(pageable).getContent();
    }

    public Employee findEmployeeById(Long id){
        return employeeRepository.findById(id).orElseThrow(()->new UserNotFoundException("Employee not found"));
    }

    public Employee updateEmployeeById(Long id,EmployeeDTO employee){
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employee not found"));

        existing.setName(employee.getName());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());
        existing.setEmail(employee.getEmail());

        return employeeRepository.save(existing);
    }

    public void deleteEmployeeById(Long id){
        if (!employeeRepository.existsById(id)) {
            throw new UserNotFoundException("Employee not found");
        }
        employeeRepository.deleteById(id);


    }


    public Page<Employee> filterEmployees(
            String department,
            Double minSalary,
            Double maxSalary,
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Employee> spec =
                EmployeeSpecification.filterEmployees(department, minSalary, maxSalary);

        return employeeRepository.findAll(spec, pageable);
    }
}
