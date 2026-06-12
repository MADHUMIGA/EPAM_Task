package com.epam;

import com.epam.inventory.config.RoundRobinLoadBalancerConfig;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.epam.inventory.client")
@LoadBalancerClient(name = "product-service", configuration = RoundRobinLoadBalancerConfig.class)
public class InventoryServiceApplication {

        public static void main(String[] args) {
            org.springframework.boot.SpringApplication.run(InventoryServiceApplication.class, args);
        }
}

