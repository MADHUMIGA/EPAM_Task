package com.epam.campus;

/**
 *   Produces a generic sound.
 *   Subclasses should override to provide specific behavior.
 */
public abstract class Animal {
    private String breed;

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        if(breed==null || breed.trim().isEmpty()){
            throw new IllegalArgumentException("Breed should not be null");
        }
        this.breed = breed;
    }

    public abstract void sound();
}




