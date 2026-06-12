package com.epam.ProductService.service;

import com.epam.ProductService.exception.ProductNotFoundException;
import com.epam.ProductService.model.Product;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory, thread-safe implementation of {@link ProductService}.
 */
@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    /** CopyOnWriteArrayList ensures safe concurrent reads without explicit locking. */
    private final List<Product> products = new CopyOnWriteArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    /**
     * {@inheritDoc}
     */
    @Override
    public Product addProduct(Product product) {
        product.setId(idCounter.getAndIncrement());
        products.add(product);
        log.info("Added product: id={}, name={}", product.getId(), product.getName());
        return product;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Product> getAllProducts() {
        log.debug("Fetching all products, count={}", products.size());
        return Collections.unmodifiableList(products);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Product getProductById(Long id) {
        log.debug("Fetching product with id={}", id);
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Product not found: id={}", id);
                    return new ProductNotFoundException(id);
                });
    }
}
