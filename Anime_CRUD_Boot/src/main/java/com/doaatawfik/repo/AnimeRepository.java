package com.doaatawfik.repo;

import com.doaatawfik.entity.Anime;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AnimeRepository {

    @PersistenceContext
    private EntityManager em;

    public List<Anime> findAll() {
        return em.createQuery(
                "SELECT a FROM Anime a", Anime.class
        ).getResultList();
    }

    public Optional<Anime> findById(Long id) {
        return Optional.ofNullable(em.find(Anime.class, id));
    }

    public Optional<Anime> findByName(String name) {
        return em.createQuery(
                        "SELECT a FROM Anime a WHERE a.name = :name",
                        Anime.class
                ).setParameter("name", name)
                .getResultList()
                .stream()
                .findFirst();
    }

    public void save(Anime anime) {
        em.persist(anime);
    }

    public void remove(Anime anime) {
        em.remove(anime);
    }
}