package com.epam.campus;

/*
 * subclass for Vehicle car
 */
public class Car extends Vehicle{
    public Car(String brand) {
        super(brand, 4);
    }

    @Override
    public void move() {
        System.out.println("Car is moving");
    }

}
