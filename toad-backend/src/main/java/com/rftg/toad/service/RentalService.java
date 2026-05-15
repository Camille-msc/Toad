package com.rftg.toad.service;

import com.rftg.toad.dto.RentalHistoryDTO;
import com.rftg.toad.model.Rental;
import com.rftg.toad.repository.RentalRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RentalService {
    private final RentalRepository rentalRepository;

    public RentalService(RentalRepository rentalRepository) {
        this.rentalRepository = rentalRepository;
    }

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    public Rental getRentalById(Integer id) {
        return rentalRepository.findById(id).orElse(null);
    }

    public Rental saveRental(Rental rental) {
        return rentalRepository.save(rental);
    }

    public void deleteRental(Integer id) {
        rentalRepository.deleteById(id);
    }

    // Récupère les locations actives pour un inventory_id donné
    public List<Rental> getActiveRentalsByInventoryId(Integer inventoryId) {
        return rentalRepository.findActiveRentalsByInventoryId(inventoryId);
    }

    // Récupère l'historique des locations d'un customer (hors panier)
    public List<Rental> getRentalHistoryByCustomerId(Integer customerId) {
        return rentalRepository.findRentalHistoryByCustomerId(customerId);
    }

    // Historique paginé
    public Page<Rental> getRentalHistoryPaginated(Integer customerId, int limit, int offset) {
        int page = offset / limit;
        return rentalRepository.findRentalHistoryByCustomerIdPaginated(customerId, PageRequest.of(page, limit));
    }

    // Nombre total de locations dans l'historique
    public long countRentalHistory(Integer customerId) {
        return rentalRepository.countRentalHistoryByCustomerId(customerId);
    }

    // Toutes les locations (hors panier), paginées
    public Page<RentalHistoryDTO> getAllRentalsPaginated(int limit, int offset) {
        int page = offset / limit;
        return rentalRepository.findAllRentalsExcludingCart(PageRequest.of(page, limit));
    }

    public long countAllRentals() {
        return rentalRepository.countAllRentalsExcludingCart();
    }
}
