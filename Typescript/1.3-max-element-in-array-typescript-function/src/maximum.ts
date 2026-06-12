
export class MaximumFinder{

   /**
    * Finds the maximum number in an array.
    * @param numbers An array of numbers
    * @returns The maximum value found
    */
   public  findMaximum(numbers: number[]): number {
       if (numbers.length === 0) {
           throw new Error("Array cannot be empty");
       }

       // Standard loop approach (Very similar to Java)
       let max : number = numbers[0]!;

       for (let i = 1; i < numbers.length; i++) {
           if (numbers[i]! > max) {
               max = numbers[i]!;
           }
       }

       return max;
     }
    }