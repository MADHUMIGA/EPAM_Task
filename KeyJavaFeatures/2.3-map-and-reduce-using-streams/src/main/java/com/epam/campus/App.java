package com.epam.campus;

/**
 * program that takes a list of integers, squares each number using map(),
 * and calculates the sum of all squares using reduce().
 */
public class App {
    public static void main(String[] args) {

        InputReader inputReader=new InputReader();
        IntegerList integerList=new IntegerList();


        //input logic
        int count = inputReader.readInputCount();

        System.out.println("Enter inputs: ");
        for(int i=0;i<count;i++){
            integerList.addNumber(inputReader.readInteger());
        }

        //output logic
        int sumOfSquare =  IntegerSquareSum.createStream(integerList.getList());
        System.out.println("Sum of squares of all Integer : "+sumOfSquare);
    }
}
