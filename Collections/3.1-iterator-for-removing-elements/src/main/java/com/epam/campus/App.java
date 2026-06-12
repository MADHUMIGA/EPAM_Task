package com.epam.campus;

/**
 * Use an Iterator to remove all even numbers from the list
 */
public class App {
    public static void main(String[] args) {

        InputReader inputReader=new InputReader();
        RemoveEvenNumbers removeEvenNumbers=new RemoveEvenNumbers();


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
