
import { Car, Truck } from './vehicle';

const myCar = new Car("Tesla", 120, "Electric");
const myTruck = new Truck("Volvo", 80, 20);

console.log("--- Executing  ---");
myCar.move();
myTruck.move();
myTruck.transport();