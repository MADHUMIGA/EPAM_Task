package com.epam.campus;

/**
 * Electric car implements Vehicle interface
 */
// ElectricCar (no traditional engine)
public class ElectricCar implements Vehicle {
    private final String name;
    private boolean batteryCharged = true;

    public ElectricCar(String name) {
        Validator.validateName(name, "ElectricCar");
        this.name = name;
    }

    public void chargeBattery() {
        batteryCharged = true;
        System.out.println(name + " battery charged");
    }

    @Override
    public void move() {
        if (batteryCharged) {
            System.out.println(name + " is moving silently");
            batteryCharged = false; // consuming battery
        } else {
            System.out.println(name + " cannot move, battery empty");
        }
    }

    @Override
    public String getName() {
        return name;
    }
}
