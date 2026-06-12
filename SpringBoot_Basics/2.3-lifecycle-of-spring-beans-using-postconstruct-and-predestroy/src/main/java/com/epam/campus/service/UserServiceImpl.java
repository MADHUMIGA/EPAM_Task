package com.epam.campus.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;


/**
 * Service demonstrating Spring Bean lifecycle callbacks.
 */
@Service
public class UserServiceImpl implements UserService{
    private final List<String> users=new ArrayList<>();

    @Value("${app.users:}")
    private String usersFromConfig;

    // Runs automatically after bean creation and dependency injection
    @PostConstruct
    public void init(){
        System.out.println("Initializing UserService...");

        if (!usersFromConfig.isBlank()) {
            users.addAll(
                    Arrays.stream(usersFromConfig.split(","))
                            .map(String::trim)
                            .filter(name -> !name.isBlank())
                            .toList()
            );
        }

        System.out.println("Loaded users: " + users);
    }


    public List<String> getUsers(){
        return users;
    }

    // Runs before application shutdown
    @PreDestroy
    public void cleanup(){
        System.out.println("UserService is being destroyed...");
        System.out.println("Performing cleanup tasks before shutdown.");
        users.clear();
    }
}
