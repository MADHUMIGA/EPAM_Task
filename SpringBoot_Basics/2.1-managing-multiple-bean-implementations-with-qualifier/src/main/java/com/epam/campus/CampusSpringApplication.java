package com.epam.campus;

import com.epam.campus.controller.MessageController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CampusSpringApplication implements CommandLineRunner {

    @Autowired
    private MessageController messageController;

	public static void main(String[] args) {
		SpringApplication.run(CampusSpringApplication.class, args);
	}


    @Override
    public void run(String... args) throws Exception {
        messageController.processMessage("Happy Birthday, Madhu!");
    }
}
