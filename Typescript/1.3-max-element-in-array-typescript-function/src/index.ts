import { MaximumFinder } from "./maximum";

// Test Data
const data: number[] = [23, 45, 12, 89, 34, 67];

try {
    const maxObj = new MaximumFinder();
    const result = maxObj.findMaximum(data);
    console.log(`Input Array: [${data}]`);
    console.log(`Maximum Element: ${result}`);
} catch (error) {
    console.error(error);
}