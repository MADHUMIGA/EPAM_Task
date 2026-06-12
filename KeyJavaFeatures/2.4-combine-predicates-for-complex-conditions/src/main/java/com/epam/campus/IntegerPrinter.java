package com.epam.campus;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class IntegerPrinter {

    /**
     * prints filtered integer
     * @param list integer list
     */
    public void printInteger(List<Integer> list, Predicate<Integer> predicate){
        System.out.println(list.stream().filter(predicate).toList());
    }
}
