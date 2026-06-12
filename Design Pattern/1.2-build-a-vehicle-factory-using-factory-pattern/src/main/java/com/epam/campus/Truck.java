package com.epam.campus;

/*
* subclass for Vehicle truck
 */
public class Truck extends Vehicle{
    public Truck(String brand, int  mileage) {
        super(brand,mileage);

    }


    @Override
    public void move() {
        System.out.println("Truck is moving");
    }
}
