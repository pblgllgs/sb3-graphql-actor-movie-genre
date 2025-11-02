package com.pblgllgs.graphql.controllers;
/*
 *
 * @author pblgl
 * Created on 14-11-2023
 *
 */

import com.pblgllgs.graphql.models.Actor;
import com.pblgllgs.graphql.models.DeleteResponse;
import com.pblgllgs.graphql.service.ActorService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ActorController {

    private final ActorService actorService;

    @QueryMapping
    public Actor actorById(@Argument Long id) {
        return actorService.getById(id);
    }

    @QueryMapping
    public List<Actor> findAllActors() {
        return actorService.findAllActors();
    }

    @MutationMapping(name = "deleteActor")
    public DeleteResponse deleteActor(@Argument Long id) {
        return actorService.deleteActor(id);
    }

    @MutationMapping(name = "addActor")
    public Actor addActor(@Argument String name) {
        return actorService.addActor(name);
    }

}