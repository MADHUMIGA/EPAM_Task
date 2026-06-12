package com.epam.campus;

/**
 * subclass for Vehicle car
 */
public class Bike extends Vehicle{
    public Bike(String brand, int  mileage) {
        super(brand,  mileage);

    }

    @Override
    public void move() {
        System.out.println("Bike is moving");
    }
}
