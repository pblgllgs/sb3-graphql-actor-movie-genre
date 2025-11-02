package com.pblgllgs.graphql.dataloader;
/*
 *
 * @author pblgl
 * Created on 15-11-2023
 *
 */

import com.github.javafaker.Faker;
import com.pblgllgs.graphql.models.*;
import com.pblgllgs.graphql.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final ActorRepository actorRepository;
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final MovieActorRepository movieActorRepository;
    private final MovieGenreRepository movieGenreRepository;

    @Override
    public void run(String... args) throws Exception {
        if (actorRepository.findAll().isEmpty()) {
            Faker faker = new Faker();
            for (int i = 0; i < 50; i++) {
                Actor actor = Actor.builder()
                        .name(faker.color().hex())
                        .build();
                Actor actorSaved = actorRepository.save(actor);
                Movie movie = Movie.builder()
                        .year(faker.number().numberBetween(1950, 2023))
                        .director(faker.book().author())
                        .title(UUID.randomUUID().toString())
                        .build();
                Movie movieSaved = movieRepository.save(movie);
                Genre genre = Genre.builder()
                        .name(faker.color().hex())
                        .build();
                Genre genreSaved = genreRepository.save(genre);
                MovieActor movieActor = MovieActor.builder()
                        .actor(actorSaved)
                        .movie(movieSaved)
                        .build();
                MovieGenre movieGenre = MovieGenre.builder()
                        .genero(genreSaved)
                        .movie(movieSaved)
                        .build();
                movieActorRepository.save(movieActor);
                movieGenreRepository.save(movieGenre);
            }
        }
    }
}
