package com.epam.campus;

import java.util.List;

public class EmployeePrinter {

    /**
     * prints employee names
     * @param list employee list
     */
    public void printNames(List<String> list){
        list.forEach(System.out::println);
    }
}
