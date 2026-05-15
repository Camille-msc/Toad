package com.rftg.toad.service;

import com.rftg.toad.model.Inventory;
import com.rftg.toad.model.Rental;
import com.rftg.toad.repository.InventoryRepository;
import com.rftg.toad.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CartService {

    @Autowired
    private RentalRepository rentalRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    /**
     * Ajoute un film au panier du customer
     * 1. Cherche un exemplaire disponible du film
     * 2. Si disponible, crée un rental avec status = 2 (dans le panier)
     *
     * @param customerId ID du customer
     * @param filmId ID du film à ajouter
     * @return Le rental créé ou null si aucun exemplaire disponible
     */
    @Transactional
    public Rental addToCart(Integer customerId, Integer filmId) {
        // Cherche les inventories disponibles pour ce film
        List<Inventory> availableInventories = inventoryRepository.findAvailableInventoriesByFilmId(filmId);

        if (availableInventories.isEmpty()) {
            return null; // Aucun exemplaire disponible
        }

        // Prend le premier exemplaire disponible
        Inventory inventory = availableInventories.get(0);

        // Crée un nouveau rental avec status = 2 (dans le panier)
        Rental rental = new Rental();
        rental.setCustomerId(customerId);
        rental.setInventoryId(inventory.getInventoryId());
        rental.setRentalDate(LocalDateTime.now());
        rental.setReturnDate(null);
        rental.setStatusId(2); // Status 2 = Dans le panier
        rental.setStaffId(1); // Staff par défaut
        rental.setLastUpdate(LocalDateTime.now());

        return rentalRepository.save(rental);
    }

    /**
     * Récupère tous les items du panier d'un customer
     *
     * @param customerId ID du customer
     * @return Liste des rentals avec status = 2
     */
    public List<Rental> getCartItems(Integer customerId) {
        return rentalRepository.findCartItemsByCustomerId(customerId);
    }

    /**
     * Retire un item du panier
     *
     * @param rentalId ID du rental à supprimer
     */
    @Transactional
    public void removeFromCart(Integer rentalId) {
        rentalRepository.deleteById(rentalId);
    }

    /**
     * Valide le panier : change tous les status de 2 à 3
     *
     * @param customerId ID du customer
     * @return Nombre de rentals validés
     */
    @Transactional
    public int checkoutCart(Integer customerId) {
        List<Rental> cartItems = rentalRepository.findCartItemsByCustomerId(customerId);

        // Met à jour le status de 2 à 3 pour chaque item
        for (Rental rental : cartItems) {
            rental.setStatusId(3); // Status 3 = Location active
            rental.setRentalDate(LocalDateTime.now()); // Met à jour la date de location
            rental.setLastUpdate(LocalDateTime.now());
            rentalRepository.save(rental);
        }

        return cartItems.size();
    }

    /**
     * Vide complètement le panier d'un customer
     *
     * @param customerId ID du customer
     */
    @Transactional
    public void clearCart(Integer customerId) {
        List<Rental> cartItems = rentalRepository.findCartItemsByCustomerId(customerId);
        rentalRepository.deleteAll(cartItems);
    }

    /**
     * Crée directement une location active (status = 3)
     *
     * @param customerId ID du customer
     * @param inventoryId ID de l'inventory à louer
     * @return Le rental créé
     */
    @Transactional
    public Rental createActiveRental(Integer customerId, Integer inventoryId) {
        Rental rental = new Rental();
        rental.setCustomerId(customerId);
        rental.setInventoryId(inventoryId);
        rental.setRentalDate(LocalDateTime.now());
        rental.setReturnDate(null);
        rental.setStatusId(3); // Status 3 = Location active
        rental.setStaffId(1); // Staff par défaut
        rental.setLastUpdate(LocalDateTime.now());

        return rentalRepository.save(rental);
    }

    /**
     * Récupère le premier inventory disponible pour un film
     *
     * @param filmId ID du film
     * @return L'inventory disponible ou null si aucun n'est disponible
     */
    public Inventory getFirstAvailableInventory(Integer filmId) {
        List<Inventory> availableInventories = inventoryRepository.findAvailableInventoriesByFilmId(filmId);

        if (availableInventories.isEmpty()) {
            return null;
        }

        return availableInventories.get(0);
    }
}
