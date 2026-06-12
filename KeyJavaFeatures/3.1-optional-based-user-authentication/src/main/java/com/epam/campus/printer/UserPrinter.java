package com.epam.campus.printer;

import com.epam.campus.model.User;

import java.util.Optional;

public class UserPrinter {

    /**
     * prints the existing username
     * @param user existing user object
     */
        public void printResult(User user) {
            System.out.println("User exists: " + user.getUsername());
        }

}
