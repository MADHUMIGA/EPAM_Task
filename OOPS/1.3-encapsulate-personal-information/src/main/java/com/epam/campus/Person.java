package com.epam.campus;

/**
 * Encapsulate Personal Information
 */
public class Person {

    private String name;
    private int age;
    private String address;

    public Person(String name, int age, String address) {
        this.setName(name);
        this.setAge(age);
        this.setAddress(address);
    }

    //GETTER
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    //SETTER
    public void setName(String name) {
        if(name==null || name.trim().isEmpty()){
          throw new IllegalArgumentException("Invalid Name. Name Should not be null.");
        }
        this.name = name;
    }

    public void setAge(int age) {
        if(age <= 0){
            throw new IllegalArgumentException("Invalid Age. Age Should not be Zero or Negative.");
        }
        this.age = age;
    }

    /**
     * Sets the address of the user.
     *
     * @param address the address to set; must not be null or empty
     * @throws IllegalArgumentException if address is null or empty
     */
    public void setAddress(String address) {
        if(address==null || address.trim().isEmpty()){
            throw new IllegalArgumentException("Invalid Address. Address Should not be null.");
        }
        this.address = address.trim();
    }


}
