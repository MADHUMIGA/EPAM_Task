package com.epam.campus;

import java.util.*;

public class InputReader {
    private final Scanner sc = new Scanner(System.in);

    public List<String> readStrings() {
        System.out.print("Enter number of strings: ");
        int count = Integer.parseInt(sc.nextLine());

        List<String> list = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter string " + i + ": ");
            list.add(sc.nextLine());
        }
        return list;
    }
}
