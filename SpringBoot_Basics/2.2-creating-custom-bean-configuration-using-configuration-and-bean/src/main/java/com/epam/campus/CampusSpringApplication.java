package com.epam.campus;

import com.epam.campus.service.PaymentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CampusSpringApplication implements CommandLineRunner {

    private final PaymentService paymentService;

    public CampusSpringApplication(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public static void main(String[] args) {
		SpringApplication.run(CampusSpringApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        paymentService.processPayment(1000);
    }
}
