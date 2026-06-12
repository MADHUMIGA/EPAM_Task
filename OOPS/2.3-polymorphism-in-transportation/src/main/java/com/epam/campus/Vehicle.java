package com.epam.campus;

/*
* Generic Class for Vehicles shares property and behaviour
*
 */
public abstract class Vehicle {
    private final String brand;
    private final int numberOfWheels;


    public Vehicle(String brand, int numberOfWheels) {
        if(brand==null || brand.trim().isEmpty()){
            throw new IllegalArgumentException("Brand should not be null");
        }

        if(numberOfWheels<=0){
            throw new IllegalArgumentException("Wheels should not be Zero or Negative");
        }
        this.brand = brand;
        this.numberOfWheels = numberOfWheels;

    }

    public String getBrand() {
        return brand;
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public abstract void move();
}
