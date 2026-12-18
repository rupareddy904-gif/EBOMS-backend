
package com.example.demo.service;

import com.example.demo.entity.Inventory;
import java.util.List;
import java.util.Optional;

public interface InventoryService {

    Inventory saveInventory(Inventory inventory);

    List<Inventory> getAllInventory();

    Optional<Inventory> getInventoryById(Long id);

    Inventory updateInventory(Long id, Inventory inventory);

    void deleteInventory(Long id);
}
