package com.rftg.toad.repository;

import com.rftg.toad.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    @Query("SELECT c FROM Category c LEFT JOIN FETCH c.films WHERE c.categoryId = :id")
    Optional<Category> findByIdWithFilms(@Param("id") Integer id);
}
