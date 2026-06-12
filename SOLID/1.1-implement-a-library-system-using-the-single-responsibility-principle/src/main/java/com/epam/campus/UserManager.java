package com.epam.campus;

import java.util.*;

public class UserManager implements IUserManager {
    private final Set<String> users = new HashSet<>();

    /**
     * adds user to set
     * @param user input user
     */
    @Override
    public void registerUser(String user) {
        if (user == null || user.isBlank())
            throw new IllegalArgumentException("User name cannot be empty");

        if (!users.add(user)) {
            System.out.println(user + " is already registered");
        } else {
            System.out.println(user + " registered");
        }
    }

    /**
     * remove user from set
     * @param user input user
     */
    @Override
    public void removeUser(String user) {
        if (!users.remove(user)) {
            System.out.println(user + " not found");
        } else {
            System.out.println(user + " removed");
        }
    }

    /**
     *
     * @return list of users
     */
    @Override
    public List<String> getAllUsers() {
        return new ArrayList<>(users);
    }
}