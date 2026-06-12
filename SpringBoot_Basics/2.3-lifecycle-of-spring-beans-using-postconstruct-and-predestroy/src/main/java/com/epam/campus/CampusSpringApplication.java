package com.epam.campus;

import com.epam.campus.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CampusSpringApplication implements CommandLineRunner {

    private final UserService userService;

    public CampusSpringApplication(UserService userService) {
        this.userService = userService;
    }

    public static void main(String[] args) {
		SpringApplication.run(CampusSpringApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Application Started...");
        System.out.println(userService.getUsers());
    }
}
