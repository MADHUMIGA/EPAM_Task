package com.epam.campus;

public class VehicleFactory {

    /**
     * Vehicle factory method for centralized object creation
     * @param type Object type
     * @param brand vehicle brand
     * @param mileage vehicle mileage
     * @return Object matches the type else throw exception
     */
    public static Vehicle getVehicle(String type,String brand,int  mileage){
        if ("car".equalsIgnoreCase(type)) {
            return new Car(brand, mileage);
        }

        if ("bike".equalsIgnoreCase(type)) {
            return new Bike(brand, mileage);
        }

        if ("truck".equalsIgnoreCase(type)) {
            return new Truck(brand, mileage);
        }

        throw new IllegalArgumentException("Type Mismatched! provide valid type.");
    }
}
