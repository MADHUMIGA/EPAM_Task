package com.epam.campus;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NestedListReader {

    private final Scanner sc = new Scanner(System.in);

    /**
     * Reads a list of lists of integers from user
     */
    public List<List<Integer>> readNestedList() {
        System.out.print("Enter number of lists: ");
        int numLists = readInt();

        List<List<Integer>> nested = new ArrayList<>();

        for (int i = 0; i < numLists; i++) {
            System.out.print("Enter number of elements in list " + (i + 1) + ": ");
            int numElements = readInt();

            List<Integer> inner = new ArrayList<>();
            System.out.println("Enter " + numElements + " integers:");
            for (int j = 0; j < numElements; j++) {
                inner.add(readInt());
            }

            nested.add(inner);
        }

        return nested;
    }

    /**
     * reads count
     * @return valid count else throw exception
     */
    private int readInt() {
        while (true) {
            try {
                return NumberValidator.validateInteger(sc.nextLine());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + ", try again:");
            }
        }
    }
}
