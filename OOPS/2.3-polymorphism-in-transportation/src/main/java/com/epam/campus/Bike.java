package com.epam.campus;

/*
 * subclass for Vehicle car
 */
public class Bike extends Vehicle{
    public Bike(String brand) {
        super(brand, 2);

    }

    @Override
    public void move() {
        System.out.println("Bike is moving");
    }
}
