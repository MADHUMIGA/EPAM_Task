package com.epam.campus;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.IntStream;


public class RandomNumberGenerator {
    Random random=new Random();
    Supplier<Integer> supplier;

    /**
     * create supplier object
     * @param range bound
     */
    public void createSupplier(int range) {
         supplier = () -> random.nextInt(range);
    }

    /**
     * prints 10 random numbers
     */
    void printRandom(){
         IntStream.range(0,10).forEach(i->System.out.println(supplier.get()));
    }

}
