package com.epam.inventory.controller;

import com.epam.inventory.model.Inventory;
import com.epam.inventory.model.InventoryDetail;
import com.epam.inventory.service.InventoryService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private static final Logger log = LoggerFactory.getLogger(InventoryController.class);

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping
    public ResponseEntity<Inventory> addInventory(@Valid @RequestBody Inventory inventory) {
        log.info("POST /inventory - adding inventory for productId={}", inventory.getProductId());
        return new ResponseEntity<>(inventoryService.addInventory(inventory), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Inventory>> getAllInventory() {
        log.info("GET /inventory - fetching all inventory");
        return ResponseEntity.ok(inventoryService.getAllInventory());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable Long id) {
        log.info("GET /inventory/{} - fetching inventory", id);
        return ResponseEntity.ok(inventoryService.getInventoryById(id));
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<InventoryDetail> getInventoryDetailById(@PathVariable Long id) {
        log.info("GET /inventory/{}/details - fetching inventory with product details", id);
        return ResponseEntity.ok(inventoryService.getInventoryDetailById(id));
    }
}
