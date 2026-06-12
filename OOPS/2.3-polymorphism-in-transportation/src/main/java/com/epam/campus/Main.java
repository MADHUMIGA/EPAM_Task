package com.epam.campus;


public class Main {
    public static void main(String[] args) {

        Vehicle car =new Car("Toyota");
        Vehicle bike = new Bike("Pulsar");
        Vehicle truck =new Truck("Mahindra",8);

        car.move();
        System.out.println("Brand: "+car.getBrand()+" NumberOfWheels: "+ car.getNumberOfWheels());
        bike.move();
        System.out.println("Brand: "+bike.getBrand()+" NumberOfWheels: "+ bike.getNumberOfWheels());
        truck.move();
        System.out.println("Brand: "+truck.getBrand()+" NumberOfWheels: "+ truck.getNumberOfWheels());

    }
}
