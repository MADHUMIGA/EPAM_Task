package com.epam.ProductService.service;

import com.epam.ProductService.model.Product;

import java.util.List;

/**
 * Contract for product management operations.
 */
public interface ProductService {

    /**
     * Persists a new product and assigns it a unique ID.
     *
     * @param product the product to add (id field is ignored)
     * @return the saved product with its generated id
     */
    Product addProduct(Product product);

    /**
     * Returns all products currently stored.
     *
     * @return unmodifiable list of products
     */
    List<Product> getAllProducts();

    /**
     * Retrieves a single product by its ID.
     *
     * @param id the product identifier
     * @return the matching product
     * @throws com.epam.campus.exception.ProductNotFoundException if no product with the given id exists
     */
    Product getProductById(Long id);
}
