package com.epam.campus;

import java.util.Scanner;

/**
 * program that compresses a given string by replacing consecutive duplicate characters
 */
public class StringProcessor {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String: ");

        String string = sc.nextLine().trim().replace(" ","");
        StringCompressor compressor=new StringCompressor();

        //validates
         StringCompressor.isValid(string);

        //compress
        String compressedString = compressor.compress(string);

        //output
        System.out.println("Original String: "+string);
        System.out.println("Compressed String: "+compressedString);

    }
}


