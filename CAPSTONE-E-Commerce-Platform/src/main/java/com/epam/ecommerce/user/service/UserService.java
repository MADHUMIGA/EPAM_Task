package com.epam.ecommerce.user.service;

import com.epam.ecommerce.user.model.Role;
import com.epam.ecommerce.user.model.User;

import java.util.*;

public class UserService {
    private final Map<String, User> users =new HashMap<>();
    private int idCounter=1;

    public UserService(){
        User admin = new User(idCounter++,"Admin","admin@gmail.com","admin123", Role.ADMIN);
        users.put(admin.getEmail().toLowerCase(),admin);
    }

    public void registerUser(String name,String email,String password){
        if(users.containsKey(email)){
            throw new IllegalArgumentException("Email Already Exists!");
        }
        User user = new User(idCounter++, name, email, password, Role.USER);
        users.put(email.toLowerCase(), user);

    }

    public User login(String email,String password){
        User user= users.get(email.toLowerCase());
            if(user!=null && user.getPassword().equals(password)){
                return user;
            }

        throw new IllegalArgumentException("Invalid email or password. Try again.");
    }

    public List<User> getUsers(){
        return List.copyOf(users.values());
    }

    // update/delete methods here...
    public void updateUser(String currentEmail,
                           String newName,
                           String newEmail,
                           String newPassword) {

        User existing = users.get(currentEmail.toLowerCase());

        if (existing == null) {
            throw new IllegalArgumentException("User not found.");
        }

        String normalizedNewEmail = newEmail.toLowerCase();

        // If email is changing, check duplicate
        if (!currentEmail.equalsIgnoreCase(newEmail)
                && users.containsKey(normalizedNewEmail)) {
            throw new IllegalArgumentException("Email already exists.");
        }

        // Remove old entry if email changed
        if (!currentEmail.equalsIgnoreCase(newEmail)) {
            users.remove(currentEmail.toLowerCase());
            users.put(normalizedNewEmail, existing);
        }

        existing.setName(newName.trim());
        existing.setEmail(newEmail.trim());
        existing.setPassword(newPassword);

    }

    public void deleteUser(String email) {

        User removed = users.remove(email.toLowerCase());

        if (removed == null) {
            throw new IllegalArgumentException("User not found.");
        }
    }

}
