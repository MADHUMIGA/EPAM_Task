package com.epam.campus;

import java.util.*;

public class StringPrinter {

    /**
     * prints string
     * @param list string list
     */
    public void printStrings(List<String> list){
        list.forEach(System.out::println);
    }
}
