package com.epam.campus;

import java.util.*;

public class RemoveEvenNumbers {

    private final List<Integer> list=new ArrayList<>();

    /**
     * add element to list
     * @param num input
     */
    void addNumber(int num){
        list.add(num);
    }

    /**
     * iterates and remove even number
     */
    void printList(){
        Iterator<Integer> it= list.iterator();

        while(it.hasNext()){
            if(it.next() % 2 == 0){
                it.remove();
            }
        }
        System.out.println("After removing even numbers: " + list);
    }


}
