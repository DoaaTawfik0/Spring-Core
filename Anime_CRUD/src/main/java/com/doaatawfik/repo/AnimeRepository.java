package com.doaatawfik.repo;

import com.doaatawfik.entity.Anime;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class AnimeRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<Anime> findAnimeList() {
        String selectQuery = "select a from Anime a";
        return em.createQuery(selectQuery, Anime.class)
                .getResultList();
    }

    public Optional<Anime> findAnimeById(Long id) {
        return Optional.ofNullable(em.find(Anime.class, id));
    }

    public void addAnime(Anime anime) {
        em.persist(anime);
    }

    @Transactional
    public void removeAnime(Anime anime) {
        em.remove(anime);
    }

    public Anime updateAnime(Anime anime) {
        return em.merge(anime);
    }

}
