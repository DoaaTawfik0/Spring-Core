package com.doaatawfik.service;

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
    public void delete(Anime anime) {
        repo.removeAnime(anime);
    }
}
