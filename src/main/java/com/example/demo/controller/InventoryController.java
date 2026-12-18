
package com.example.demo.controller;

import com.example.demo.dto.InventoryRequestDto;
import com.example.demo.entity.Inventory;
import com.example.demo.service.InventoryService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Add inventory with validation
    @PostMapping
    public Inventory saveInventory(
            @Valid @RequestBody InventoryRequestDto dto) {

        Inventory inventory = new Inventory();

        inventory.setProductName(dto.getProductName());
        inventory.setQuantity(dto.getQuantity());
        inventory.setWarehouse(dto.getWarehouse());

        return inventoryService.saveInventory(inventory);
    }

    // Get all inventory
    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }

    // Get inventory by ID
    @GetMapping("/{id}")
    public Optional<Inventory> getInventoryById(@PathVariable Long id) {
        return inventoryService.getInventoryById(id);
    }

    // Update inventory
    @PutMapping("/{id}")
    public Inventory updateInventory(
            @PathVariable Long id,
            @RequestBody Inventory inventory) {
        return inventoryService.updateInventory(id, inventory);
    }

    // Delete inventory
    @DeleteMapping("/{id}") 
    public String deleteInventory(@PathVariable Long id) {
        inventoryService.deleteInventory(id);
        return "Inventory deleted successfully";
    }
}
