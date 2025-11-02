package com.pblgllgs.graphql.controllers;
/*
 *
 * @author pblgl
 * Created on 15-11-2023
 *
 */

import com.pblgllgs.graphql.models.DeleteResponseMovieActor;
import com.pblgllgs.graphql.service.MovieActorService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MovieActorController {

    private final MovieActorService movieActorService;

    @MutationMapping(name = "deleteActorFromMovie")
    public DeleteResponseMovieActor deleteActorFromMovie(@Argument Long idActor, @Argument Long idMovie) {
        return movieActorService.deleteResponseMovieActor(idActor, idMovie);
    }
}
