package com.epam.inventory.model;

public class InventoryDetail {

    private Long inventoryId;
    private Integer quantity;
    private ProductResponse product;

    public InventoryDetail() {}

    public InventoryDetail(Long inventoryId, Integer quantity, ProductResponse product) {
        this.inventoryId = inventoryId;
        this.quantity = quantity;
        this.product = product;
    }

    public Long getInventoryId() { return inventoryId; }
    public void setInventoryId(Long inventoryId) { this.inventoryId = inventoryId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public ProductResponse getProduct() { return product; }
    public void setProduct(ProductResponse product) { this.product = product; }
}
