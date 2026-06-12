package com.epam.ProductService.exception;

/**
 * Thrown when a requested product does not exist in the catalog.
 */
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Product not found with id: " + id);
    }
}
