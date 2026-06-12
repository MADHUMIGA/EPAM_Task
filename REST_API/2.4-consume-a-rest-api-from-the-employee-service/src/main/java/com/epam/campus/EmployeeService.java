package com.epam.campus;

import com.epam.campus.apiService.ExternalApiService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ExternalApiService externalApiService;

    public EmployeeService(EmployeeRepository employeeRepository, ExternalApiService externalApiService) {
        this.employeeRepository = employeeRepository;
        this.externalApiService = externalApiService;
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

    //Service logic to get Employee with WeatherDTO
    public EmployeeWithWeatherDTO findEmployeeWithWeather(Long id, String city) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Employee not found"));

        WeatherDTO weather = externalApiService.getWeather(city);

        EmployeeWithWeatherDTO response = new EmployeeWithWeatherDTO();
        response.setName(employee.getName());
        response.setDepartment(employee.getDepartment());
        response.setSalary(employee.getSalary());
        response.setEmail(employee.getEmail());
        response.setWeather(weather);

        return response;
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


}
