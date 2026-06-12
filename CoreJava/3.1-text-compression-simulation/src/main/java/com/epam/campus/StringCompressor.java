package com.epam.campus;

import java.util.Scanner;

/**
 * Validate and compress the string
 */
public class StringCompressor implements Compressor {

    //constant
    private static final String NULL_STRING_MSG="String should not be null";
    private static final String CONTROL_STRING_MSG="Invalid input: contains control characters (e.g., newline, tab, escape).";
    private static final String SURROGATE_STRING_MSG="Invalid input: emojis and surrogate Unicode characters are not allowed.";
    private static final String VALID_PATTERN = "^[\\p{Print}\\p{Alnum}\\p{Punct}\\p{Space}]*$";


    /**
     *
     * @param input string input
     * validates input and throws corresponding error
     */
    public static void isValid(String input){


            if (input==null || input.isEmpty()) {
                throw new IllegalArgumentException(NULL_STRING_MSG); // valid
            }


            for (char c : input.toCharArray()) {
                // Reject control characters
                if (Character.isISOControl(c)) {
                    throw new IllegalArgumentException(CONTROL_STRING_MSG);
                }

                // Reject surrogate pairs (emoji, high-level unicode)
                if (Character.isSurrogate(c)) {
                    throw new IllegalArgumentException(SURROGATE_STRING_MSG);
                }
            }




            // Final validation using regular expression
            if (!input.matches(VALID_PATTERN)) {
                throw new IllegalArgumentException(
                        "Invalid input: contains unsupported characters."
                );
            }



    }

    /**
     *
     * @param str valid input
     * @return compressed string
     */
    public String compress(String str){

        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException(NULL_STRING_MSG);
        }

        StringBuilder result = new StringBuilder();
        int len = str.length();

        int i = 0;

        while (i < len) {
            char current = str.charAt(i);
            int count = 1;

            while (i + 1 < len && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }

            result.append(current);
            if (count > 1) {
                result.append(count);
            }

            i++;
        }

        return result.toString();
    }
}
