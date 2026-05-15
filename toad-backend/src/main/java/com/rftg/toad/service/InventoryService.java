package com.rftg.toad.service;

import com.rftg.toad.model.Inventory;
import com.rftg.toad.model.Rental;
import com.rftg.toad.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final RentalService rentalService;

    public InventoryService(InventoryRepository inventoryRepository, RentalService rentalService) {
        this.inventoryRepository = inventoryRepository;
        this.rentalService = rentalService;
    }

    public List<Inventory> getAllInventories() {
        return inventoryRepository.findAll();
    }

    public Inventory getInventoryById(Integer id) {
        return inventoryRepository.findById(id).orElse(null);
    }

    public Inventory saveInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    public void deleteInventory(Integer id) {
        inventoryRepository.deleteById(id);
    }

    // Verifie le statut d'un DVD
    public boolean checkIfDVDIsAvailable(Integer inventoryId) {
        List<Rental> activeRentals = rentalService.getActiveRentalsByInventoryId(inventoryId);
        return activeRentals.isEmpty();
    }

    // Récupère les inventories disponibles pour un film donné
    public List<Inventory> getInventoriesByFilmIdIfAvailable(Integer filmId) {
        List<Inventory> allInventories = inventoryRepository.findByFilmId(filmId);
        return allInventories.stream()
                .filter(inventory -> checkIfDVDIsAvailable(inventory.getInventoryId()))
                .toList();
    }
}
