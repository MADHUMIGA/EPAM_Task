package com.epam.inventory.service;

import com.epam.inventory.client.ProductFeignClient;
import com.epam.inventory.exception.InventoryNotFoundException;
import com.epam.inventory.model.Inventory;
import com.epam.inventory.model.InventoryDetail;
import com.epam.inventory.model.ProductResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class InventoryServiceImpl implements InventoryService {

    private static final Logger log = LoggerFactory.getLogger(InventoryServiceImpl.class);

    private final List<Inventory> inventoryStore = new CopyOnWriteArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    private final ProductFeignClient productFeignClient;

    public InventoryServiceImpl(ProductFeignClient productFeignClient) {
        this.productFeignClient = productFeignClient;
    }

    @Override
    public Inventory addInventory(Inventory inventory) {
        inventory.setId(idCounter.getAndIncrement());
        inventoryStore.add(inventory);
        log.info("Added inventory: id={}, productId={}, quantity={}", inventory.getId(), inventory.getProductId(), inventory.getQuantity());
        return inventory;
    }

    @Override
    public List<Inventory> getAllInventory() {
        log.debug("Fetching all inventory, count={}", inventoryStore.size());
        return Collections.unmodifiableList(inventoryStore);
    }

    @Override
    public Inventory getInventoryById(Long id) {
        log.debug("Fetching inventory with id={}", id);
        return inventoryStore.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.warn("Inventory not found: id={}", id);
                    return new InventoryNotFoundException(id);
                });
    }

    @Override
    public InventoryDetail getInventoryDetailById(Long id) {
        Inventory inventory = getInventoryById(id);
        log.info("Fetching product details via Feign for productId={}", inventory.getProductId());
        ProductResponse product = productFeignClient.getProductById(inventory.getProductId());
        return new InventoryDetail(inventory.getId(), inventory.getQuantity(), product);
    }
}
