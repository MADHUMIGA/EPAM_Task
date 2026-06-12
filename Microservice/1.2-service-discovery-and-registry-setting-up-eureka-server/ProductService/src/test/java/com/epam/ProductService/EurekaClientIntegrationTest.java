package com.epam.ProductService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {"eureka.client.enabled=false"})
class EurekaClientIntegrationTest {

    @Autowired
    private DiscoveryClient discoveryClient;

    @Test
    void contextLoads() {
    }

    @Test
    void discoveryClientIsAvailable() {
        assertThat(discoveryClient).isNotNull();
    }

    @Test
    void serviceNameIsConfigured() {
        assertThat(discoveryClient.description()).isNotEmpty();
    }
}
