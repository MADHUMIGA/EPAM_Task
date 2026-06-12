package com.epam.campus.service;


import com.epam.campus.config.ProductClient;
import com.epam.campus.dto.Product;
import com.epam.campus.model.Order;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OrderService {

    private final Map<Long, Order> orderDb = new HashMap<>();

    private final ProductClient productClient;

    public OrderService(ProductClient productClient) {
        this.productClient = productClient;
    }


    @CircuitBreaker(name = "productService", fallbackMethod = "fallbackOrder")
    public Order createOrder(Order order) {

        //RestTemplate
        // Call Product Service
        //String url = "http://localhost:8081/products/" + order.getProductId();
        // Product product = restTemplate.getForObject(url, Product.class);

        //spring cloud openfeign
        Product product = productClient.getProduct(order.getProductId());

        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        order.setTotalPrice(product.getPrice() * order.getQuantity());

        orderDb.put(order.getId(), order);

        return order;
    }

    public Order getOrder(Long id) {
        return orderDb.get(id);
    }

    // 🔥 Fallback method
    public Order fallbackOrder(Order order, Exception ex) {
        order.setTotalPrice(0);
        System.out.println("Fallback: Product service is down");
        return order;
    }
}