package com.rftg.toad.repository;

import com.rftg.toad.model.FilmComment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FilmCommentRepository extends JpaRepository<FilmComment, Integer> {

    @Query("SELECT fc FROM FilmComment fc JOIN FETCH fc.customer WHERE fc.filmId = :filmId ORDER BY fc.createdDate DESC")
    List<FilmComment> findCommentsByFilmId(Integer filmId);
}
