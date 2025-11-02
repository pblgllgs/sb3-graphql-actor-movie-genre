package com.pblgllgs.graphql.service;
/*
 *
 * @author pblgl
 * Created on 15-11-2023
 *
 */

import com.pblgllgs.graphql.models.Movie;
import com.pblgllgs.graphql.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovieService {
    private final MovieRepository movieRepository;

    public Movie findById(Long id) {
        Optional<Movie> movie = movieRepository.findById(id);
        if (movie.isEmpty()) {
            throw new RuntimeException("NOT_FOUND");
        }
        return movie.get();
    }

    public Movie addMovie(String title, int year, String director) {
        Movie movie = Movie.builder()
                .title(title)
                .year(year)
                .director(director)
                .build();
        return movieRepository.save(movie);
    }
}
