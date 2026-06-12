package com.epam.campus;


// Car with engine
public class Car implements EngineVehicle {
    private final String name;
    private boolean engineRunning = false;

    public Car(String name) {
        Validator.validateName(name, "Car");
        this.name = name;
    }

    @Override
    public void startEngine() {
        if (!engineRunning) {
            engineRunning = true;
            System.out.println(name + " engine started");
        } else {
            System.out.println(name + " engine is already running");
        }
    }

    @Override
    public void stopEngine() {
        if (engineRunning) {
            engineRunning = false;
            System.out.println(name + " engine stopped");
        } else {
            System.out.println(name + " engine is already stopped");
        }
    }

    @Override
    public void move() {
        if (engineRunning) {
            System.out.println(name + " is moving");
        } else {
            System.out.println(name + " cannot move, engine is off");
        }
    }

    @Override
    public String getName() {
        return name;
    }
}
