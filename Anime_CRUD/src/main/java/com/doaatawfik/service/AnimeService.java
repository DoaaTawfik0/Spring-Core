package com.doaatawfik.service;

import com.doaatawfik.dto.AnimeRequest;
import com.doaatawfik.dto.AnimeResponse;
import com.doaatawfik.entity.Anime;
import com.doaatawfik.exception.AnimeNotFoundException;
import com.doaatawfik.repo.AnimeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AnimeService {
    private final AnimeRepository repo;

    public AnimeService(AnimeRepository repo) {
        this.repo = repo;
    }

    public List<Anime> findAll() {
        return repo.findAnimeList();
    }


    public Anime findById(Long id) {
        return repo.findAnimeById(id)
                .orElseThrow(() -> new AnimeNotFoundException("Anime not found with id " + id));
    }


    @Transactional()
    public void save(Anime anime) {
        repo.addAnime(anime);
    }

    @Transactional()
    public void delete(Long id) {
        Anime anime = findById(id);
        repo.removeAnime(anime);
    }

    @Transactional()
    public Anime update(Anime current, AnimeRequest anime) {
        current.setName(anime.name());
        current.setDescription(anime.description());
        return repo.updateAnime(current);
    }

    public List<AnimeResponse> mapToResponse(List<Anime> animeList) {
        return animeList.stream().map(
                this::mapOneToResponse
        ).toList();
    }

    public AnimeResponse mapOneToResponse(Anime anime) {
        return new AnimeResponse(anime.getId(), anime.getName(), anime.getDescription());
    }

    public Anime mapFromRequest(AnimeRequest animeRequest) {
        System.out.println(animeRequest);
        return new Anime(animeRequest.name(), animeRequest.description());
    }
}
