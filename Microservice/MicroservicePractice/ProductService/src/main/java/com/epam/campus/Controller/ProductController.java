package com.epam.campus.Controller;

import com.epam.campus.entity.Product;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    private Map<Long, Product> productDb = new HashMap<>();

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        productDb.put(product.getId(), product);
        return product;
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productDb.get(id);
    }

    @GetMapping
    public Collection<Product> getAllProducts() {
        return productDb.values();
    }
}