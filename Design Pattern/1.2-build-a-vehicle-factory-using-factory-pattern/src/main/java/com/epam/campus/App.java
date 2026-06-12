package com.epam.campus;

/**
 *  Built a Vehicle Factory using Factory Pattern
 */
public class App {
    public static void main(String[] args) {
        Vehicle car=null;
        Vehicle bike =null;
        Vehicle truck =null;

        try {
            car = VehicleFactory.getVehicle("car", "Toyota", 100);
            bike = VehicleFactory.getVehicle("bike", "Pulsar", 103);
            truck = VehicleFactory.getVehicle("truck", "Mahindra", 102);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return;
        }

        car.move();
        System.out.println("Brand: "+car.getBrand()+"  mileage: "+ car.getMileage());
        bike.move();
        System.out.println("Brand: "+bike.getBrand()+"  mileage: "+ bike.getMileage());
        truck.move();
        System.out.println("Brand: "+truck.getBrand()+"  mileage: "+ truck.getMileage());

    }
}
