package com.epam.campus;

import java.util.*;

/**
 * Refactored Vehicle Classes for Liskov Substitution Principle
 */
public class App {
    public static void main(String[] args) {
        VehicleFleet fleet = new VehicleFleet();

        Car car = new Car("Sedan");
        ElectricCar eCar = new ElectricCar("Tesla");

        fleet.addVehicle(car);
        fleet.addVehicle(eCar);


        System.out.println("\n--- Move All Vehicles ---");
        fleet.moveAllVehicles(); // Polymorphic LSP-safe calls

        System.out.println("\n--- Move Electric Car Again (Battery Test) ---");
        eCar.move(); // battery consumed
        eCar.move(); // battery empty

        System.out.println("\n--- Stop Engines ---");
        car.stopEngine();

    }
}

