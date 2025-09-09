package com.uros.bioskop.services;

import com.uros.bioskop.entities.GenreEntity;
import com.uros.bioskop.repositories.GenreRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GenreService {

    private final GenreRepo genreRepo;

    public GenreService(GenreRepo genreRepo) {
        this.genreRepo = genreRepo;
    }

    public List<GenreEntity> getAllGenres() {
        return genreRepo.findAll();
    }

    public Optional<GenreEntity> getGenreById(Long id) {
        return genreRepo.findById(id);
    }

    public GenreEntity saveGenre(GenreEntity genre) {
        return genreRepo.save(genre);
    }

    public void deleteGenre(Long id) {
        genreRepo.deleteById(id);
    }
}
