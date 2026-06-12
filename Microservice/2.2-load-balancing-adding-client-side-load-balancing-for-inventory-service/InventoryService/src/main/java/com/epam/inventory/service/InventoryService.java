package com.epam.inventory.service;

import com.epam.inventory.model.Inventory;
import com.epam.inventory.model.InventoryDetail;

import java.util.List;

public interface InventoryService {

    Inventory addInventory(Inventory inventory);

    List<Inventory> getAllInventory();

    Inventory getInventoryById(Long id);

    InventoryDetail getInventoryDetailById(Long id);
}
