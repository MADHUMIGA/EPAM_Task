package com.epam.campus;

import java.util.Scanner;

/**
 * Basic String Manipulation
 */
public class NameHandling {

    /**
     * Prints FirstName and LastName
     * Handles edge cases
     */
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your name(FirstName LastName):");
        String inputName=sc.nextLine().trim();

        //Validation
        if(inputName.isEmpty()){
            System.out.println(NameProcessing.EMPTY_NAME_MSG);
            return;
        }

        if(!NameProcessing.validateName(inputName)){
            System.out.println(NameProcessing.INVALID_NAME_MSG);
            return;
        }

        String[] fullName=inputName.split("\\s+");
        if(fullName.length<2){
            System.out.println(NameProcessing.MISSING_NAME_MSG);
            return;
        }

        //FirstName
        String firstName = NameProcessing.getFirstName(fullName);

        //MiddleName
        String middleName = NameProcessing.getMiddleName(fullName);

        //LastName
        String lastName  = NameProcessing.getLastName(fullName);

        System.out.println("FirstName: "+firstName+"\nMiddleName: "+middleName+"\nLastName: "+lastName);
        sc.close();
    }
}
