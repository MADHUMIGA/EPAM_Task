package com.epam.campus;

import java.util.Iterator;

/**
 * Iterates and print Employee Names
 */
public class EmployeeIterator {

    private final Employee employee;

    public EmployeeIterator(Employee employee) {
        this.employee = employee;
    }

    /**
     * use Iterators loops to traverse collections.
     */
    public void iteratorPrintEmployee(){
        System.out.println("Iterator to print Employee names:");

        Iterator<String> it= employee.getEmployeeNames().iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }

    /**
     * use for-each loops to traverse collections.
     */
    public void foreachPrintEmployee(){
        System.out.println("For-each to print Employee names:");

        for(String name: employee.getEmployeeNames()){
            System.out.println(name);
        }
    }


}
