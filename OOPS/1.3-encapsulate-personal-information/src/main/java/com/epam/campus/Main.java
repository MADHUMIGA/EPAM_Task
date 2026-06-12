package com.epam.campus;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Madhu",20,"Hyderabad");
        person.setAge(21);
        System.out.println("Name: "+person.getName()+"\nAge: "+person.getAge());
    }
}
