package com.epam.campus;

/**
 * Use lambda to filter all even numbers from the list
 */
public class App {
    public static void main(String[] args) {

        InputReader inputReader=new InputReader();
        FilterEvenNumbers removeEvenNumbers=new FilterEvenNumbers();


        //input logic
        int count = inputReader.readInputCount();

        System.out.println("Enter inputs: ");
        for(int i=0;i<count;i++){
            removeEvenNumbers.addNumber(inputReader.readInteger());
        }

        //output logic
        removeEvenNumbers.printList();
    }
}
