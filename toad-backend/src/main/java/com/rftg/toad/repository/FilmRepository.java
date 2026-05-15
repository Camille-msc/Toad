package com.rftg.toad.repository;

import com.rftg.toad.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
// hérite de JpaRepository<Film, Integer>
public interface FilmRepository extends JpaRepository<Film, Integer> {
    @Query(value = "SELECT * FROM film limit 100", nativeQuery = true)
    List<Film> findTop100Films();

    @Query(value = "SELECT * FROM film LIMIT :limit OFFSET :offset", nativeQuery = true)
    List<Film> findFilmsWithPagination(int limit, int offset);
}