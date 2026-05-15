package com.rftg.toad.repository;

import com.rftg.toad.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
    List<Inventory> findByFilmId(Integer filmId);

    // Récupère les inventories disponibles pour un film (pas dans rental avec status != 1)
    @Query("SELECT i FROM Inventory i WHERE i.filmId = :filmId " +
           "AND i.inventoryId NOT IN (SELECT r.inventoryId FROM Rental r WHERE r.statusId != 1)")
    List<Inventory> findAvailableInventoriesByFilmId(@Param("filmId") Integer filmId);
}
