package com.epam.campus;


import java.util.*;
import java.util.Scanner;

public class City {
    private static final String INVALID_NAME_MSG ="City name must contain only alphabets";
    private static final String EMPTY_NAME_MSG = "City name should not be null/empty";
    private final Set<String> cityNames =new HashSet<String>();


    /**
     * validates city name
     * @param name input city Name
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
     * validates city count
     * @param sc scanner object
     * @return list length if valid else throw exception
     */
    public int readCityCount(Scanner sc) {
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
     * Add city names to list
     * @param len city count
     * @param sc scanner object
     */
    public void addCity(int len,Scanner sc){

        while(len-- !=0){
            cityNames.add(isValidName(sc.nextLine()));
        }
    }


    /**
     * @return immutable list
     */
    public Set<String> getCityNames(){
        return Collections.unmodifiableSet(cityNames);
    }
}
