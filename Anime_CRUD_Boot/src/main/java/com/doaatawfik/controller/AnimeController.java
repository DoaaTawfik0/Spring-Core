package com.doaatawfik.controller;

import com.doaatawfik.api.AnimeApi;
import com.doaatawfik.entity.Anime;
import com.doaatawfik.model.AnimeRequest;
import com.doaatawfik.model.AnimeResponse;
import com.doaatawfik.service.AnimeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AnimeController implements AnimeApi {

    private final AnimeService service;

    @Override
    public ResponseEntity<List<AnimeResponse>> findAll() {
        List<Anime> animeList = service.findAll();
        return ResponseEntity.ok(service.mapToResponse(animeList));
    }

    @Override
    public ResponseEntity<AnimeResponse> findById(Long id) {
        Anime anime = service.findById(id);
        return ResponseEntity.ok(service.mapOneToResponse(anime));
    }

    @Override
    public ResponseEntity<AnimeResponse> createAnime(@Valid AnimeRequest animeRequest) {
        Anime saved = service.save(service.mapFromRequest(animeRequest));
        return new ResponseEntity<>(service.mapOneToResponse(saved), HttpStatus.CREATED);
    }


    @Override
    public ResponseEntity<String> deleteAnime(Long id) {
        service.delete(id);
        return new ResponseEntity<>("Anime is deleted successfully", HttpStatus.OK);
    }


    @Override
    public ResponseEntity<AnimeResponse> updateAnime(Long id, @Valid AnimeRequest anime) {
        Anime updated = service.update(id, anime);
        return ResponseEntity.ok(service.mapOneToResponse(updated));
    }
}
