package com.epam.campus;

/*
* subclass for Vehicle truck
 */
public class Truck extends Vehicle{
    public Truck(String brand, int numberOfWheels) {
        super(brand, validate(numberOfWheels));

    }

    /*
    * @throws IllegalArgumentException if wheels less than 4
    */
    private static int validate(int wheels){
        if(wheels<4){
            throw new IllegalArgumentException("Truck should have at least 4 wheels");
        }
        return wheels;
    }
    @Override
    public void move() {
        System.out.println("Truck is moving");
    }
}
