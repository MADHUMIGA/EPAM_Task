package com.epam.campus;

import java.util.function.Predicate;

/**
 * program that uses combined Predicate functional interfaces
 * to filter a list of integers for numbers greater than 10 and divisible by 3.
 */
public class App {
    public static void main(String[] args) {

        InputReader inputReader=new InputReader();
        IntegerList integerList=new IntegerList();
        IntegerPrinter integerPrinter=new IntegerPrinter();


        //input logic
        int count = inputReader.readInputCount();

        System.out.println("Enter inputs: ");
        for(int i=0;i<count;i++){
            integerList.addNumber(inputReader.readInteger());
        }

        //output logic
        Predicate<Integer> combinedPredicate=  IntegerPredicateFactory.getPredicate();
        System.out.println("After Filtering : ");
        integerPrinter.printInteger(integerList.getList(),combinedPredicate);

    }
}
