package com.uros.bioskop.services;

import com.uros.bioskop.entities.DirectorEntity;
import com.uros.bioskop.repositories.DirectorRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DirectorService {

    private final DirectorRepo directorRepo;

    public DirectorService(DirectorRepo directorRepo) {
        this.directorRepo = directorRepo;
    }

    public List<DirectorEntity> getAllDirectors() {
        return directorRepo.findAll();
    }

    public Optional<DirectorEntity> getDirectorById(Long id) {
        return directorRepo.findById(id);
    }

    public DirectorEntity saveDirector(DirectorEntity director) {
        return directorRepo.save(director);
    }

    public void deleteDirector(Long id) {
        directorRepo.deleteById(id);
    }
}
