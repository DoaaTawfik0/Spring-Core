package com.doaatawfik.service;

import com.doaatawfik.entity.Anime;
import com.doaatawfik.exception.AnimeNotFoundException;
import com.doaatawfik.repo.AnimeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class AnimeService {
    private final AnimeRepository repo;

    private static final String UPLOAD_DIR =
            "C:/Users/YOGA 640/Desktop/AnimeHub/uploads";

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
    public void delete(Anime anime) {
        repo.delete(anime);
    }

    @Transactional
    public void addAnime(
            String name,
            String description,
            MultipartFile image
    ) throws IOException {

        if (image.isEmpty()) {
            throw new IllegalArgumentException("Image is required");
        }

        String filename = UUID.randomUUID() + ".jpg";

        Path uploadPath = Paths.get(UPLOAD_DIR);

        Files.createDirectories(uploadPath);

        Path filePath = uploadPath.resolve(filename);

        image.transferTo(filePath.toFile());

        Anime anime = new Anime();

        anime.setName(name);
        anime.setDescription(description);
        anime.setImagePath(filename);

        repo.save(anime);
    }
}
