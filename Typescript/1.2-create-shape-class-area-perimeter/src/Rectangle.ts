
import { Shape } from "./Shapes";
export class Rectangle implements Shape{

    constructor(private width: number, private length: number){}

    area(): number{
        return this.width*this.length;
       }

    perimeter(): number{
        return 2*(this.width+this.length);
       }

   }

