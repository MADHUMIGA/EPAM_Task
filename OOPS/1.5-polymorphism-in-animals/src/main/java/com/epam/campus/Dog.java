package com.epam.campus;


public class Dog extends Animal{

    public Dog(String breed) {
        super.setBreed(breed);
    }

    /**
     * Produces the sound of a dog.
     */

    @Override
    public void sound(){
        System.out.println("Dog Barks: Bow-wow");
    }
}