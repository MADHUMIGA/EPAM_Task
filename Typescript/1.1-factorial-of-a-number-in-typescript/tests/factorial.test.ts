import factorial from '../factorial';

describe('factorial', () => {
    it('returns 1 for 0', () => {
        expect(factorial(0)).toBe(1);
    });

    it('returns 1 for 1', () => {
        expect(factorial(1)).toBe(1);
    });

    it('returns 2 for 2', () => {
        expect(factorial(2)).toBe(2);
    });

    it('returns 6 for 3', () => {
        expect(factorial(3)).toBe(6);
    });

    it('returns 24 for 4', () => {
        expect(factorial(4)).toBe(24);
    });

    it('returns 120 for 5', () => {
        expect(factorial(5)).toBe(120);
    });

    it('returns 3628800 for 10', () => {
        expect(factorial(10)).toBe(3628800);
    });

    it('throws an error for negative numbers', () => {
        expect(() => factorial(-1)).toThrow("Factorial is not defined for negative numbers.");
    });

    it('throws an error for large negative numbers', () => {
        expect(() => factorial(-100)).toThrow("Factorial is not defined for negative numbers.");
    });
});