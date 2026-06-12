package com.epam.campus;

import java.util.Scanner;

public class StringReader {

    Scanner sc=new Scanner(System.in);



    /**
     * reads String details
     */
    public String readString() {

        String string;
        while (true) {
            try {
                string = sc.nextLine();
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        return string;
    }
}
