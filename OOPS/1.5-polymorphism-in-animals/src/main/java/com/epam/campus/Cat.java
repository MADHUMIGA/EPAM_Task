package com.epam.campus;

public class Cat extends Animal{

    public Cat(String breed) {
        super.setBreed(breed);
    }
    /**
     * Produces the sound of a cat.
     */
    @Override
    public void sound(){
        System.out.println("Cat Meows: meow-meow! ");
    }
}