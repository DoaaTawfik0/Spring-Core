package com.doaatawfik.controller;


import com.doaatawfik.dto.AnimeRequest;
import com.doaatawfik.dto.AnimeResponse;
import com.doaatawfik.entity.Anime;
import com.doaatawfik.service.AnimeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/anime")
public class AnimeController {

    private final AnimeService service;

    public AnimeController(AnimeService service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<AnimeResponse>> findAll() {
        List<Anime> animeList = service.findAll();
        return ResponseEntity.ok(service.mapToResponse(animeList));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimeResponse> findById(@PathVariable("id") Long id) {
        Anime anime = service.findById(id);
        return ResponseEntity.ok(service.mapOneToResponse(anime));
    }

    @PostMapping
    public ResponseEntity<String> createAnime(@Valid @RequestBody AnimeRequest animeRequest) {
        service.save(service.mapFromRequest(animeRequest));
        return new ResponseEntity<>("Anime created successfully", HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAnime(@PathVariable("id") Long id) {
        service.delete(id);
        return new ResponseEntity<>("Anime with id: " + " is deleted successfully", HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Anime> updateAnime(@PathVariable("id")  Long id, @Valid @RequestBody AnimeRequest anime) {
        Anime current = service.findById(id);
        return ResponseEntity.ok(service.update(current, anime));
    }

}
