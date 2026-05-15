package com.rftg.toad.repository;

import com.rftg.toad.dto.RentalHistoryDTO;
import com.rftg.toad.model.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RentalRepository extends JpaRepository<Rental, Integer> {

    // Récupère les locations actives pour un inventory_id donné
    @Query("SELECT r FROM Rental r WHERE r.statusId != 1 AND r.inventoryId = :inventoryId")
    List<Rental> findActiveRentalsByInventoryId(@Param("inventoryId") Integer inventoryId);

    // Récupère tous les items du panier (status = 2) pour un customer
    @Query("SELECT r FROM Rental r WHERE r.customerId = :customerId AND r.statusId = 2")
    List<Rental> findCartItemsByCustomerId(@Param("customerId") Integer customerId);

    // Récupère l'historique des locations d'un customer (status != 2, hors panier), trié par date décroissante
    @Query("SELECT r FROM Rental r WHERE r.customerId = :customerId AND r.statusId != 2 ORDER BY r.rentalDate DESC")
    List<Rental> findRentalHistoryByCustomerId(@Param("customerId") Integer customerId);

    // Historique paginé (utiliser PageRequest.of(page, size) côté service)
    @Query("SELECT r FROM Rental r WHERE r.customerId = :customerId AND r.statusId != 2 ORDER BY r.rentalDate DESC")
    Page<Rental> findRentalHistoryByCustomerIdPaginated(@Param("customerId") Integer customerId, Pageable pageable);

    // Nombre total de locations dans l'historique d'un customer
    @Query("SELECT COUNT(r) FROM Rental r WHERE r.customerId = :customerId AND r.statusId != 2")
    long countRentalHistoryByCustomerId(@Param("customerId") Integer customerId);

    // Toutes les locations actives ou terminées (hors panier), paginées — avec DTO
    @Query("SELECT new com.rftg.toad.dto.RentalHistoryDTO(" +
           "r.rentalId, r.customerId, r.rentalDate, r.returnDate, i.film.title, r.inventoryId, r.statusId) " +
           "FROM Rental r JOIN r.inventory i " +
           "WHERE r.statusId != 2 ORDER BY r.rentalDate DESC")
    Page<RentalHistoryDTO> findAllRentalsExcludingCart(Pageable pageable);

    // Nombre total de locations hors panier
    @Query("SELECT COUNT(r) FROM Rental r WHERE r.statusId != 2")
    long countAllRentalsExcludingCart();
}
