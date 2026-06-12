package com.epam.campus;

import java.util.Scanner;

/**
 * Prints unique city names
 */
public class App {
    public static void main(String[] args) {
        
            Scanner sc=new Scanner(System.in);
            City city=new City();
            CityIterator cityIterator =new CityIterator(city);


            System.out.println("Enter Count of Cities: ");
            int len = city.readCityCount(sc);

            System.out.println("Enter names of Cities: ");
            city.addCity(len,sc);
            cityIterator.iteratorPrintCity();


            sc.close();
    }
}
