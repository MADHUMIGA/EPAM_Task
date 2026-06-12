package com.epam.campus;

import java.util.Scanner;

public class AddressFormatter {

    private static final String ERROR_MSG ="Input cannot be Empty";

    /**
     *
     * @param sc scanner object
     * @param message placeholder
     * @return input if not empty else print error
     */
    public static String readNonEmptyInput(Scanner sc, String message){
        String input;
        while(true){
            System.out.println(message);
            input =sc.nextLine().trim();
            if(!input.isEmpty()){
                return input;
            }
            System.out.println(ERROR_MSG);

        }
    }

    /**
     *
     * @return concatenated address
     */
    public static String formatAddress(String doorNo, String street, String city, String state, String pinCode){
        StringBuffer address = new StringBuffer();

        address.append(doorNo).append(", ").append(street).append(",\n")
                .append(city).append(", ")
                .append(state).append(" - ")
                .append(pinCode).append(".");

        return address.toString();
    }
}
