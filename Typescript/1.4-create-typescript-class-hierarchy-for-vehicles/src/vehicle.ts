

export class Vehicle {
    protected brand: string;
    protected speed: number;

    constructor(brand: string, speed: number) {
        this.brand = brand;
        this.speed = speed;
    }

    public move(): void {
        console.log(`${this.brand} is moving.`);
    }
}

export class Car extends Vehicle {
    private fuelType: string;

    constructor(brand: string, speed: number, fuelType: string) {
        super(brand, speed);
        this.fuelType = fuelType;
    }

    public override move(): void {
        console.log(`${this.brand} car (${this.fuelType}) is cruising at ${this.speed} km/h.`);
    }
}

export class Truck extends Vehicle {
    private loadCapacity: number;

    constructor(brand: string, speed: number, loadCapacity: number) {
        super(brand, speed);
        this.loadCapacity = loadCapacity;
    }

    public transport(): void {
        console.log(`${this.brand} truck is carrying ${this.loadCapacity} tons.`);
    }
}