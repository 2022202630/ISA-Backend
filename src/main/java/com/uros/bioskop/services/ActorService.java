package com.uros.bioskop.services;

import com.uros.bioskop.entities.ActorEntity;
import com.uros.bioskop.repositories.ActorRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ActorService {

    private final ActorRepo actorRepo;

    public ActorService(ActorRepo actorRepo) {
        this.actorRepo = actorRepo;
    }

    public List<ActorEntity> getAllActors() {
        return actorRepo.findAll();
    }

    public Optional<ActorEntity> getActorById(Long id) {
        return actorRepo.findById(id);
    }

    public ActorEntity saveActor(ActorEntity actor) {
        return actorRepo.save(actor);
    }

    public void deleteActor(Long id) {
        actorRepo.deleteById(id);
    }
}
