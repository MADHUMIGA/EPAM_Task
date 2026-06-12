package com.epam.campus;

import java.util.*;

public class VehicleFleet {
    private final List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        if (v == null) throw new IllegalArgumentException("Vehicle cannot be null");
        vehicles.add(v);
        System.out.println(v.getName() + " added to fleet");
    }

    public void moveAllVehicles() {
        for (Vehicle v : vehicles) {
            v.move();
        }
    }
}