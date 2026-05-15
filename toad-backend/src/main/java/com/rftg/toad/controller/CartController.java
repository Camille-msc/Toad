package com.rftg.toad.controller;

import com.rftg.toad.model.Inventory;
import com.rftg.toad.model.Rental;
import com.rftg.toad.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    private CartService cartService;

    /**
     * Ajoute un film au panier
     * POST /cart/add
     * Body: { "customerId": 1, "filmId": 5 }
     */
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Map<String, Integer> request) {
        Integer customerId = request.get("customerId");
        Integer filmId = request.get("filmId");

        if (customerId == null || filmId == null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "customerId et filmId sont requis");
            return ResponseEntity.badRequest().body(error);
        }

        Rental rental = cartService.addToCart(customerId, filmId);

        if (rental == null) {
            Map<String, String> response = new HashMap<>();
            response.put("message", "Aucun exemplaire disponible pour ce film");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Film ajouté au panier avec succès");
        response.put("rental", rental);
        return ResponseEntity.ok(response);
    }

    /**
     * Récupère le panier d'un customer
     * GET /cart/{customerId}
     */
    @GetMapping("/{customerId}")
    public ResponseEntity<List<Rental>> getCart(@PathVariable Integer customerId) {
        List<Rental> cartItems = cartService.getCartItems(customerId);
        return ResponseEntity.ok(cartItems);
    }

    /**
     * Retire un item du panier
     * DELETE /cart/{rentalId}
     */
    @DeleteMapping("/{rentalId}")
    public ResponseEntity<?> removeFromCart(@PathVariable Integer rentalId) {
        cartService.removeFromCart(rentalId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Item retiré du panier avec succès");
        return ResponseEntity.ok(response);
    }

    /**
     * Valide le panier (change status de 2 à 3)
     * POST /cart/checkout
     * Body: { "customerId": 1 }
     */
    @PostMapping("/checkout")
    public ResponseEntity<?> checkoutCart(@RequestBody Map<String, Integer> request) {
        Integer customerId = request.get("customerId");

        if (customerId == null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "customerId est requis");
            return ResponseEntity.badRequest().body(error);
        }

        int count = cartService.checkoutCart(customerId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Panier validé avec succès");
        response.put("itemsCount", count);
        return ResponseEntity.ok(response);
    }

    /**
     * Vide complètement le panier
     * DELETE /cart/clear/{customerId}
     */
    @DeleteMapping("/clear/{customerId}")
    public ResponseEntity<?> clearCart(@PathVariable Integer customerId) {
        cartService.clearCart(customerId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Panier vidé avec succès");
        return ResponseEntity.ok(response);
    }

    /**
     * Crée directement une location active (status = 3)
     * POST /cart/rent
     * Body: { "customerId": 1, "inventoryId": 5 }
     */
    @PostMapping("/rent")
    public ResponseEntity<?> createRental(@RequestBody Map<String, Integer> request) {
        Integer customerId = request.get("customerId");
        Integer inventoryId = request.get("inventoryId");

        if (customerId == null || inventoryId == null) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "customerId et inventoryId sont requis");
            return ResponseEntity.badRequest().body(error);
        }

        Rental rental = cartService.createActiveRental(customerId, inventoryId);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Location créée avec succès");
        response.put("rental", rental);
        return ResponseEntity.ok(response);
    }

    /**
     * Récupère le premier inventory disponible pour un film
     * GET /cart/available/{filmId}
     * Retourne un tableau avec l'inventory ou un tableau vide si aucun disponible
     */
    @GetMapping("/available/{filmId}")
    public ResponseEntity<List<Inventory>> getAvailableInventory(@PathVariable Integer filmId) {
        Inventory inventory = cartService.getFirstAvailableInventory(filmId);

        List<Inventory> result = new ArrayList<>();
        if (inventory != null) {
            result.add(inventory);
        }

        return ResponseEntity.ok(result);
    }
}
