package com.rftg.toad.repository;

import com.rftg.toad.model.Staff;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StaffRepository extends JpaRepository<Staff, Integer> {
    // Spring Data JPA analyse le nom de la méthode
    // findBy indique une recherche
    // Email correspond au nom de l'attribut dans l'entité Staff
    // Génère une requête SQL équivalente à : SELECT * FROM staff WHERE email = ?
    Staff findByEmail(String email);
    boolean existsByEmail(String email);
}
