package com.rftg.toad.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rftg.toad.model.FilmComment;
import com.rftg.toad.repository.FilmCommentRepository;

@RestController
@RequestMapping("/films")
public class FilmCommentController {

    private final FilmCommentRepository filmCommentRepository;

    public FilmCommentController(FilmCommentRepository filmCommentRepository) {
        this.filmCommentRepository = filmCommentRepository;
    }

    @PostMapping("/commentaire")
    public ResponseEntity<List<Map<String, Object>>> getCommentsByFilm(@RequestBody Map<String, Integer> request) {
        Integer filmId = request.get("filmId");
        List<FilmComment> comments = filmCommentRepository.findCommentsByFilmId(filmId);

        List<Map<String, Object>> response = new ArrayList<>();
        for (FilmComment comment : comments) {
            Map<String, Object> map = new HashMap<>();
            map.put("commentId", comment.getCommentId());
            map.put("commentText", comment.getCommentText());
            map.put("createdDate", comment.getCreatedDate());
            map.put("customerId", comment.getCustomerId());
            map.put("customerName", comment.getCustomer().getFirstName() + " " + comment.getCustomer().getLastName());
            response.add(map);
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/commentaire/add")
    public ResponseEntity<Map<String, Object>> addComment(@RequestBody Map<String, Object> request) {
        FilmComment comment = new FilmComment();
        comment.setFilmId((Integer) request.get("filmId"));
        comment.setCustomerId((Integer) request.get("customerId"));
        comment.setCommentText((String) request.get("commentText"));

        FilmComment saved = filmCommentRepository.save(comment);

        FilmComment fullComment = filmCommentRepository.findById(saved.getCommentId()).get();

        Map<String, Object> response = new HashMap<>();
        response.put("commentId", fullComment.getCommentId());
        response.put("commentText", fullComment.getCommentText());
        response.put("createdDate", fullComment.getCreatedDate());
        response.put("customerId", fullComment.getCustomerId());
        
        
        return ResponseEntity.ok(response);
    }
}
