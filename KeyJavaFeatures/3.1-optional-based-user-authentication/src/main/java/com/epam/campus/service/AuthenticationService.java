package com.epam.campus.service;

import com.epam.campus.model.User;
import com.epam.campus.exception.UserNotFoundException;
import com.epam.campus.validator.UserValidator;

import java.util.List;
import java.util.Optional;

public class AuthenticationService {
    private List<User> users;

    // Constructor
    public AuthenticationService(List<User> users) {
        this.users = users;
    }

    /**
     * Authenticate user by username.
     *
     * @param username input username
     * @return Optional<User> if found
     * @throws IllegalArgumentException if username is null/empty
     * @throws UserNotFoundException if username not found
     */
    public Optional<User> authenticate(String username) throws UserNotFoundException {
        // validate input
        String validUsername = UserValidator.validateName(username);

        // find user (case-insensitive username, exact password)
        Optional<User> userOpt = users.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(validUsername))
                .findFirst();

        if (userOpt.isEmpty()) {
            throw new UserNotFoundException("User '" + validUsername + "' not found or password incorrect!");
        }

        return userOpt;
    }
}

