package com.epam.campus;

import java.util.List;

public interface IUserManager {
    void registerUser(String user);
    void removeUser(String user);
    List<String> getAllUsers();
}
