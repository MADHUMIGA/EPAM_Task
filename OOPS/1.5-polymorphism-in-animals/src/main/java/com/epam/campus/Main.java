package com.epam.campus;

public class Main {
    public static void main(String[] args) {
        Animal dog=new Dog("Labrador");
        dog.sound();
        System.out.println("Breed: "+dog.getBreed());
        Animal cat=new Cat("Siamese");
        cat.sound();
        System.out.print("Breed: "+cat.getBreed());
    }
}
