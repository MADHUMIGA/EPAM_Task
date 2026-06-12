package com.epam.campus;

import java.util.*;

public class InputHandling {

    private static final String PROMPT = "Enter a sentence:";
    private static final String EMPTY_ERROR = "Sentence cannot be empty. Please try again.";
    private static final String LIMIT_ERROR = "Sentence length should be less than or equal to 50";

    /**
     *
     * @return input if valid else print error
     */
    static String readValidSentence(Scanner sc) {
        String input;

        while(true) {
            System.out.println(PROMPT);
            input = sc.nextLine();

            if (input.trim().isEmpty()) {
                System.out.println(EMPTY_ERROR);
                continue;
            }
            if(input.length()>50){
                System.out.println(LIMIT_ERROR);
                continue;
            }

            //valid input
            return input;
        }
    }

    /**
     * @return reversed string
     */
    static String reverseSentence(String sentence) {
        return new StringBuilder(sentence).reverse().toString();
    }
}
