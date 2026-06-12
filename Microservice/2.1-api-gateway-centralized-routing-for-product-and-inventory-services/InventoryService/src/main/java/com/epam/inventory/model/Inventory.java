package com.epam.inventory.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class Inventory {

    private Long id;

    @NotNull(message = "Product ID must not be null")
    private Long productId;

    @NotNull(message = "Quantity must not be null")
    @Min(value = 0, message = "Quantity must be zero or positive")
    private Integer quantity;

    public Inventory() {}

    public Inventory(Long id, Long productId, Integer quantity) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
