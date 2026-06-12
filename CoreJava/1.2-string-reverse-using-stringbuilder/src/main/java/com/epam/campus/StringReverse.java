package com.epam.campus;

import java.util.Scanner;


import static com.epam.campus.InputHandling.readValidSentence;
import static com.epam.campus.InputHandling.reverseSentence;

/**
 * program reverses the sentence using the StringBuilder class.
 */
public class StringReverse {
    public static void main(String[] args) {

        //input
        Scanner sc=new Scanner(System.in);
        String sentence = readValidSentence(sc);
        String reversedSentence = reverseSentence(sentence);

        //output
        System.out.println("Original Sentence: "+sentence);
        System.out.print("Reversed Sentence: "+reversedSentence);

        sc.close();


    }
}
