package com.pblgllgs.graphql.service;
/*
 *
 * @author pblgl
 * Created on 15-11-2023
 *
 */

import com.pblgllgs.graphql.models.DeleteResponseMovieActor;
import com.pblgllgs.graphql.models.MovieActor;
import com.pblgllgs.graphql.repository.MovieActorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MovieActorService {
    private final MovieActorRepository movieActorRepository;

    public DeleteResponseMovieActor deleteResponseMovieActor(Long idActor, Long idMovie) {
        Optional<MovieActor> byMovieIdAndActorId = movieActorRepository.findByMovie_IdAndActor_Id(idActor, idMovie);
        if (byMovieIdAndActorId.isEmpty()) {
            throw new RuntimeException("NOT_FOUND");
        }
        movieActorRepository.deleteById(byMovieIdAndActorId.get().getId());
        return new DeleteResponseMovieActor(true, "success");
    }
}
