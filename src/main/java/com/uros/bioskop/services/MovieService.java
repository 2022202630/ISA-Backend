package com.uros.bioskop.services;

import com.uros.bioskop.dtos.MovieDTO;
import com.uros.bioskop.dtos.MovieResponseDTO;
import com.uros.bioskop.entities.ActorEntity;
import com.uros.bioskop.entities.DirectorEntity;
import com.uros.bioskop.entities.GenreEntity;
import com.uros.bioskop.entities.MovieEntity;
import com.uros.bioskop.repositories.ActorRepo;
import com.uros.bioskop.repositories.DirectorRepo;
import com.uros.bioskop.repositories.GenreRepo;
import com.uros.bioskop.repositories.MovieRepo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MovieService {

    private final MovieRepo movieRepo;
    private final DirectorRepo directorRepo;
    private final GenreRepo genreRepo;
    private final ActorRepo actorRepo;

    public MovieService(MovieRepo movieRepo, DirectorRepo directorRepo, GenreRepo genreRepo, ActorRepo actorRepo) {
        this.movieRepo = movieRepo;
        this.directorRepo = directorRepo;
        this.genreRepo = genreRepo;
        this.actorRepo = actorRepo;
    }

    public List<MovieEntity> getAllMovies() {
        return movieRepo.findAll();
    }

    public Optional<MovieEntity> getMovieById(Long id) {
        return movieRepo.findById(id);
    }

    public List<MovieEntity> searchMoviesByTitle(String title) {
        return movieRepo.findByNameContainingIgnoreCase(title);
    }

    public List<MovieEntity> getMoviesByGenre(String genre) {
        return movieRepo.findByGenres_NameIgnoreCase(genre);
    }

    public List<MovieEntity> searchMovies(String title, String director, String genre) {
        return movieRepo.searchMovies(title, director, genre);
    }

    public List<MovieResponseDTO> getAllMoviesSafe() {
        return movieRepo.findAll().stream()
                .map(movie -> new MovieResponseDTO(
                        movie.getId(),
                        movie.getName(),
                        movie.getDuration() != null ? movie.getDuration() : 0,
                        movie.getPosterUrl(),
                        movie.getDirector() != null ? movie.getDirector().getName() : "Unknown",
                        movie.getGenres().stream().map(GenreEntity::getName).toList(),
                        movie.getActors().stream().map(ActorEntity::getName).toList()
                ))
                .toList();
    }

    @Transactional
    public MovieEntity createMovieSafe(MovieDTO dto) {
        MovieEntity movie = new MovieEntity();
        movie.setName(dto.getName());
        movie.setDuration(dto.getDuration());
        movie.setPosterUrl(dto.getPosterUrl());

        if (dto.getDirector() != null && !dto.getDirector().isBlank()) {
            DirectorEntity director = directorRepo.findByNameContainingIgnoreCase(dto.getDirector())
                    .stream()
                    .findFirst()
                    .orElseGet(() -> directorRepo.save(new DirectorEntity(dto.getDirector())));
            movie.setDirector(director);
        }

        Set<GenreEntity> genres = new HashSet<>();
        if (dto.getGenres() != null) {
            for (String genreName : dto.getGenres()) {
                if (genreName != null && !genreName.isBlank()) {
                    GenreEntity genre = genreRepo.findByNameContainingIgnoreCase(genreName)
                            .stream()
                            .findFirst()
                            .orElseGet(() -> genreRepo.save(new GenreEntity(genreName)));
                    genres.add(genre);
                }
            }
        }
        movie.setGenres(genres);

        Set<ActorEntity> actors = new HashSet<>();
        if (dto.getActors() != null) {
            for (String actorName : dto.getActors()) {
                if (actorName != null && !actorName.isBlank()) {
                    ActorEntity actor = actorRepo.findByNameContainingIgnoreCase(actorName)
                            .stream()
                            .findFirst()
                            .orElseGet(() -> actorRepo.save(new ActorEntity(actorName)));
                    actors.add(actor);
                }
            }
        }
        movie.setActors(actors);

        return movieRepo.save(movie);
    }

    @Transactional
    public MovieEntity updateMovie(Long id, MovieDTO dto) {
        MovieEntity movie = movieRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id " + id));

        if (dto.getName() != null) movie.setName(dto.getName());
        if (dto.getDuration() != null) movie.setDuration(dto.getDuration());
        if (dto.getPosterUrl() != null) movie.setPosterUrl(dto.getPosterUrl());

        if (dto.getDirector() != null && !dto.getDirector().isBlank()) {
            DirectorEntity director = directorRepo.findByNameContainingIgnoreCase(dto.getDirector())
                    .stream()
                    .findFirst()
                    .orElseGet(() -> directorRepo.save(new DirectorEntity(dto.getDirector())));
            movie.setDirector(director);
        }

        if (dto.getGenres() != null) {
            Set<GenreEntity> genres = new HashSet<>();
            dto.getGenres().forEach(name -> {
                GenreEntity genre = genreRepo.findByNameContainingIgnoreCase(name)
                        .stream()
                        .findFirst()
                        .orElseGet(() -> genreRepo.save(new GenreEntity(name)));
                genres.add(genre);
            });
            movie.setGenres(genres);
        }

        if (dto.getActors() != null) {
            Set<ActorEntity> actors = new HashSet<>();
            dto.getActors().forEach(name -> {
                ActorEntity actor = actorRepo.findByNameContainingIgnoreCase(name)
                        .stream()
                        .findFirst()
                        .orElseGet(() -> actorRepo.save(new ActorEntity(name)));
                actors.add(actor);
            });
            movie.setActors(actors);
        }

        return movieRepo.save(movie);
    }

    @Transactional
    public void deleteMovie(Long id) {
        movieRepo.deleteById(id);
    }
}
