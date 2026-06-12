package com.epam.campus;

import java.util.Scanner;

/**
 * generate a formatted address by concatenating several input strings
 */
public class ProcessAddress {
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        //input
        String doorNo = AddressFormatter.readNonEmptyInput(sc,"Enter Door No: ");

        String street = AddressFormatter.readNonEmptyInput(sc,"Enter Street Name: ");

        String city   = AddressFormatter.readNonEmptyInput(sc,"Enter City Name: ");

        String state  = AddressFormatter.readNonEmptyInput(sc,"Enter State Name: ");

        String pinCode = AddressFormatter.readNonEmptyInput(sc,"Enter Pin code: ");

        //output
       String formattedAddress = AddressFormatter.formatAddress(doorNo,street,city,state,pinCode);
       System.out.println("Formatted address:\n"+formattedAddress);

       sc.close();

    }
}
