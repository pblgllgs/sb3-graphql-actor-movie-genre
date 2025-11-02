package com.pblgllgs.graphql.service;
/*
 *
 * @author pblgl
 * Created on 14-11-2023
 *
 */

import com.pblgllgs.graphql.models.Actor;
import com.pblgllgs.graphql.models.DeleteResponse;
import com.pblgllgs.graphql.repository.ActorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ActorService {

    private final ActorRepository actorRepository;

    public Actor addActor(String name) {
        Actor actor = Actor.builder()
                .name(name)
                .build();
        return actorRepository.save(actor);
    }

    public DeleteResponse deleteActor(Long id) {
        Optional<Actor> actor = actorRepository.findById(id);
        if (actor.isEmpty()) {
            throw new RuntimeException("NOT_FOUND");
        }
        actorRepository.deleteById(actor.get().getId());
        return new DeleteResponse(
                true,
                "Delete Successfully!!"
        );
    }

    public List<Actor> findAllActors() {
        return actorRepository.findAll();
    }

    public Actor getById(Long id) {
        Optional<Actor> actor = actorRepository.findById(id);
        if (actor.isEmpty()) {
            throw new RuntimeException("NOT_FOUND");
        }
        return actor.get();
    }
}
