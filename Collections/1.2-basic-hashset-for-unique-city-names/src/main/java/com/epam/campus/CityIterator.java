package com.epam.campus;

import java.util.Iterator;

/**
 * Iterates and print city names
 */
public class CityIterator {
    private final City city;

    public CityIterator(City city) {
        this.city = city;
    }

    /**
     * use Iterators loops to traverse collections.
     */
    public void iteratorPrintCity(){
        System.out.println("Iterator to print Unique City Names:");

        Iterator<String> it= city.getCityNames().iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }


}
