
import { Shape } from "./Shapes";

export class Circle implements Shape{

    constructor(private radius: number){}

    area(): number{
          return Number((Math.PI * this.radius * this.radius).toFixed(2));
               }

    perimeter(): number{
        return Number((2 * Math.PI * this.radius).toFixed(2)) ;
       }

   }

