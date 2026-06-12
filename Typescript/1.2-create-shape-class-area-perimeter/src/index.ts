import { Rectangle } from "./Rectangle";
import { Circle } from "./Circle";

const rect = new Rectangle(10, 5);
console.log("Rectangle Area:", rect.area());
console.log("Rectangle Perimeter:", rect.perimeter());

const circle = new Circle(7);
console.log("Circle Area:", circle.area());
console.log("Circle Perimeter:", circle.perimeter());