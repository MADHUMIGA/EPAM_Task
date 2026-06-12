package com.epam.campus;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ParallelStreamsProcessor processor = new ParallelStreamsProcessor();
        InputReader inputReader=new InputReader();
        IntegerList integerList=new IntegerList();



        //input logic
        int count = inputReader.readInputCount();

        System.out.println("Enter inputs: ");
        for(int i=0;i<count;i++){
            integerList.addNumber(inputReader.readInteger());
        }

        //output logic
        int sum = processor.calculateSumOfEvenNumbers(integerList.getList());
        System.out.println("Sum of even numbers: " + sum);
    }
}
