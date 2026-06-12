package com.epam.campus;

/**
 * Implements a Supplier functional interface to generate and print 10 random numbers.
 */
public class App {
    public static void main(String[] args) {

        System.out.println("Enter random range!");
        RangeReader rangeReader=new RangeReader();
        RandomNumberGenerator randomNumberGenerator=new RandomNumberGenerator();

        int bound = rangeReader.readInteger();
        randomNumberGenerator.createSupplier(bound);

        System.out.println("Random 10 numbers in given range:");
        randomNumberGenerator.printRandom();

    }
}
