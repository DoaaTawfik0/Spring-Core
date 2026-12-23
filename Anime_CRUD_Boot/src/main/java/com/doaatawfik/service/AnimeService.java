package com.doaatawfik.service;


import com.doaatawfik.entity.Anime;
import com.doaatawfik.exception.DuplicatedKeyException;
import com.doaatawfik.exception.NotFoundException;
import com.doaatawfik.model.AnimeRequest;
import com.doaatawfik.model.AnimeResponse;
import com.doaatawfik.repo.AnimeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnimeService {

    private final AnimeRepository animeRepo;


    @Transactional(readOnly = true)
    public List<Anime> findAll() {
        return animeRepo.findAll();
    }

    @Transactional(readOnly = true)
    public Anime findById(Long id) {
        return animeRepo.findById(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Anime not found with id " + id
                        ));
    }

    @Transactional
    public Anime save(Anime anime) {
        animeRepo.findByName(anime.getName())
                .ifPresent(a -> {
                    throw new DuplicatedKeyException(
                            "Anime name is already taken"
                    );
                });
        animeRepo.save(anime);
        return anime;
    }

    @Transactional
    public void delete(Long id) {
        Anime anime = findById(id);
        animeRepo.remove(anime);
    }

    @Transactional
    public Anime update(Long id, AnimeRequest request) {
        Anime current = findById(id);

        current.setName(request.getName());
        current.setDescription(request.getDescription());

        return current;
    }

    public List<AnimeResponse> mapToResponse(List<Anime> animeList) {
        return animeList.stream().map(
                this::mapOneToResponse
        ).toList();
    }

    public AnimeResponse mapOneToResponse(Anime anime) {
        AnimeResponse response = new AnimeResponse();
        response.setId(anime.getId());
        response.setName(anime.getName());
        response.setDescription(anime.getDescription());
        return response;
    }

    public Anime mapFromRequest(AnimeRequest animeRequest) {
        System.out.println(animeRequest);
        return new Anime(animeRequest.getName(), animeRequest.getDescription());
    }
}