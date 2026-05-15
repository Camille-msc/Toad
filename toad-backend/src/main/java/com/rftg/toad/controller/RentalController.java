package com.rftg.toad.controller;

import com.rftg.toad.dto.RentalHistoryDTO;
import com.rftg.toad.model.Rental;
import com.rftg.toad.service.RentalService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rentals")
@CrossOrigin(origins = "*")
public class RentalController {
    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping
    public List<Rental> getAllRentals() {
        return rentalService.getAllRentals();
    }

    @GetMapping("/{id}")
    public Rental getRentalById(@PathVariable Integer id) {
        return rentalService.getRentalById(id);
    }

    @PostMapping
    public Rental createRental(@RequestBody Rental rental) {
        return rentalService.saveRental(rental);
    }

    @PutMapping("/{id}")
    public Rental updateRental(@PathVariable Integer id, @RequestBody Rental rental) {
        rental.setRentalId(id);
        return rentalService.saveRental(rental);
    }

    @DeleteMapping("/{id}")
    public void deleteRental(@PathVariable Integer id) {
        rentalService.deleteRental(id);
    }

    /**
     * Historique des locations d'un customer (status 1 = terminé, status 3 = en cours)
     * GET /rentals/history/{customerId}
     */
    @GetMapping("/history/{customerId}")
    public ResponseEntity<List<Rental>> getRentalHistory(@PathVariable Integer customerId) {
        return ResponseEntity.ok(rentalService.getRentalHistoryByCustomerId(customerId));
    }

    /**
     * Toutes les locations (hors panier), paginées — pour la page historique globale
     * GET /rentals/all?limit=10&offset=0
     */
    @GetMapping("/all")
    public Page<RentalHistoryDTO> getAllRentals(
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "0") int offset) {
        return rentalService.getAllRentalsPaginated(limit, offset);
    }

    /**
     * Nombre total de locations hors panier — pour la pagination côté Laravel
     * GET /rentals/all/count
     */
    @GetMapping("/all/count")
    public long countAllRentals() {
        return rentalService.countAllRentals();
    }
}
