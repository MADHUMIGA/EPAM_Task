package com.epam.campus;

/**
 * subclass for Vehicle car
 */
public class Car extends Vehicle{
    public Car(String brand, int  mileage) {
        super(brand,  mileage);
    }

    @Override
    public void move() {
        System.out.println("Car is moving");
    }

}
