package com.epam.campus;

/**
 * Enhanced a Coffee Shop System using Decorator Pattern
 */
public class App {
    public static void main(String[] args) {
        // Plain Espresso
        Coffee espresso = new Espresso();
        System.out.println(espresso.getDescription() + " : $" + espresso.cost());

        // Espresso with Milk and Sugar
        Coffee fancyEspresso = new Sugar(new Milk(new Espresso()));
        System.out.println(fancyEspresso.getDescription() + " : $" + fancyEspresso.cost());

        // Latte with Milk, Sugar, and Whipped Cream
        Coffee deluxeLatte = new WhippedCream(new Sugar(new Milk(new Latte())));
        System.out.println(deluxeLatte.getDescription() + " : $" + deluxeLatte.cost());
    }
}
