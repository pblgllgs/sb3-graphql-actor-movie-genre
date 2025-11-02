package com.pblgllgs.graphql.controllers;
/*
 *
 * @author pblgl
 * Created on 14-11-2023
 *
 */

import com.pblgllgs.graphql.models.Movie;
import com.pblgllgs.graphql.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    @QueryMapping
    public Movie movieById(@Argument Long id) {
        return movieService.findById(id);
    }

    @MutationMapping
    public Movie addMovie(@Argument String title, @Argument Integer year, @Argument String director) {
        return movieService.addMovie(title, year, director);
    }
}
