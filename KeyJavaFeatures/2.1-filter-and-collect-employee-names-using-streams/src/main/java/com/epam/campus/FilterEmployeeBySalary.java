package com.epam.campus;

import java.util.List;

public class FilterEmployeeBySalary {

    /**
     * @param employee object
     * @return filtered employee based on salary
     */
    public List<String> createStream(List<Employee> employee){
        return employee.stream()
                .filter(employee1->employee1.getSalary()>50000)
                .map(Employee::getName)
                .toList();
    }
}
