package com.epam.campus;

/**
 * Generic Class for Vehicles shares property and behaviour
 *
 */
public abstract class Vehicle {
    private final String brand;
    private final int  mileage;

    /**
     * Validates and initializes the fields
     * @param brand Vehicle brand
     * @param mileage vehicle mileage
     */
    public Vehicle(String brand, int  mileage) {
        // brand Validation
        if(brand==null || brand.trim().isEmpty()){
            throw new IllegalArgumentException("Brand should not be null");
        }

        //mileage Validation
        if( mileage<=0){
            throw new IllegalArgumentException("Mileage should not be Zero or Negative");
        }
        this.brand = brand;
        this. mileage =  mileage;

    }

    public String getBrand() {
        return brand;
    }

    public int getMileage() {
        return  mileage;
    }

    public abstract void move();
}
