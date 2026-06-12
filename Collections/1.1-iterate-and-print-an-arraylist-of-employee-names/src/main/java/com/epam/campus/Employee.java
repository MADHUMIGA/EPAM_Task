package com.epam.campus;

import java.util.*;

/**
 * add and print the Employee names
 */
public class Employee {

    private static final String INVALID_NAME_MSG ="Employee name must contain only alphabets";
    private static final String EMPTY_NAME_MSG = "Employee name should not be null/empty";
    private final List<String> employeeNames =new ArrayList<String>();


    /**
     * validates employee name
     * @param name input Employee Name
     * @return name if valid else throw exception
     */
    public String isValidName(String name){

        if(name == null){
            throw new IllegalArgumentException(EMPTY_NAME_MSG);
        }
         name =name.trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException(EMPTY_NAME_MSG);
        }

        if (name.equalsIgnoreCase("null")) {
            throw new IllegalArgumentException(EMPTY_NAME_MSG);
        }

        if (!name.matches("[A-Za-z ]+")) {
            throw new IllegalArgumentException(INVALID_NAME_MSG);
        }
        return name.trim();
    }


    /**
     * validates employee count
     * @param sc scanner object
     * @return list length if valid else throw exception
     */
    public int readEmployeeCount(Scanner sc) {
        int count = 0;

        while (true) {
            try {
                count = Integer.parseInt(sc.nextLine());
                if (count <= 0) {
                    System.out.print("Count must be greater than 0. Try again: ");
                } else {
                    return count;
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Enter a valid count: ");
            }
        }
    }


    /**
     * Add employee names to list
     * @param len Employee count
     * @param sc scanner object
     */
    public void addEmployee(int len,Scanner sc){

        while(len-- !=0){
            employeeNames.add(isValidName(sc.nextLine()));
        }
    }


    /**
     * @return immutable list
     */
    public List<String> getEmployeeNames(){
        return Collections.unmodifiableList(employeeNames);
    }
}
