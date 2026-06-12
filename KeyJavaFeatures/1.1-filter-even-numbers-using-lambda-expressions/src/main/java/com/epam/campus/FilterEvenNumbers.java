package com.epam.campus;

import java.util.*;
import java.util.stream.Collectors;

public class FilterEvenNumbers {

    private final List<Integer> list=new ArrayList<>();

    /**
     * add element to list
     * @param num input
     */
    void addNumber(int num){
        list.add(num);
    }

    /**
     * filters even number
     */
    void printList(){
        List<Integer> filteredList = list.stream()
                        .filter(n->n%2==0)
                        .toList();
        System.out.println("After filtering even numbers: " + filteredList);
    }


}
