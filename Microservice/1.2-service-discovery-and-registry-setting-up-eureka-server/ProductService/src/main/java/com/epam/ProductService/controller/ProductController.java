package com.epam.ProductService.controller;

import com.epam.ProductService.model.Product;
import com.epam.ProductService.service.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller exposing CRUD endpoints for the product catalog.
 */
@RestController
@RequestMapping("/products")
public class ProductController {

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Creates a new product.
     *
     * @param product validated product payload
     * @return the created product with HTTP 201
     */
    @PostMapping
    public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product) {
        log.info("POST /products - creating product: {}", product.getName());
        return new ResponseEntity<>(productService.addProduct(product), HttpStatus.CREATED);
    }

    /**
     * Returns all products in the catalog.
     *
     * @return list of products with HTTP 200
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        log.info("GET /products - fetching all products");
        return ResponseEntity.ok(productService.getAllProducts());
    }

    /**
     * Returns a single product by its ID.
     *
     * @param id the product identifier
     * @return the matching product, or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        log.info("GET /products/{} - fetching product", id);
        return ResponseEntity.ok(productService.getProductById(id));
    }
}
