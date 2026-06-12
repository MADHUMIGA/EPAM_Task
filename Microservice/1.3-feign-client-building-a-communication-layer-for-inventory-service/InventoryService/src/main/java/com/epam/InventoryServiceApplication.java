package com.epam;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.epam.inventory.client")
public class InventoryServiceApplication {

        public static void main(String[] args) {
            org.springframework.boot.SpringApplication.run(InventoryServiceApplication.class, args);
        }
}