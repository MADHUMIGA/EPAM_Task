package com.epam.campus;

import java.util.Arrays;

/**
 * process and separates the FullName
 */
public class NameProcessing {

    //constants
    public static final String EMPTY_NAME_MSG = "Name cannot be empty";
    public static final String INVALID_NAME_MSG= "Invalid Name. Only alphabets and spaces are allowed";
    public static final String MISSING_NAME_MSG= "Please Provide both firstname and lastname";

    /**
     *
     * @param name input
     * @return true if name is valid else false
     */
    public static boolean validateName(String name){
        String normalized = name.trim().replaceAll("\\s+", " ");
        return normalized.matches("[\\p{L}]+(\\s+[\\p{L}]+)+");
    }

    /**
     *
     * @param fullName input
     * @return firstname
     */
    public static String getFirstName(String[] fullName){
        return fullName[0].trim().toUpperCase();
    }

    /**
     *
     * @param fullName input
     * @return middleName
     */
    public static String getMiddleName(String[] fullName){
        return fullName.length > 2 ?
                String.join(" ", Arrays.copyOfRange(fullName, 1, fullName.length - 1)).toUpperCase()
                : "";
    }

    /**
     *
     * @param fullName input
     * @return lastname
     */
    public static String getLastName(String[] fullName){
        return fullName[fullName.length-1].trim().toUpperCase();
    }




}
