package com.epam.campus;

/**
 * Designed a User Profile Builder using Builder Pattern
 */
public class App {
    public static void main(String[] args) {
        System.out.println("User Details!");

        // User with only name and contact
        User user1=new User
                .UserBuilder("madhu","9782342625")
                .build();

        // User with all fields
        User user2=new User
                .UserBuilder("Pavi","8765432100")
                .setAge(22)
                .setAddress("Chennai")
                .build();

        System.out.println(user1.getName() + " - " + user1.getContact());
        System.out.println(user2.getName() + " - " + user2.getContact());

    }
}
