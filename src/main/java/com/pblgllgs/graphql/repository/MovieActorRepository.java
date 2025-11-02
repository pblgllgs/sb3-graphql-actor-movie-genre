package com.pblgllgs.graphql.repository;

import com.pblgllgs.graphql.models.MovieActor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MovieActorRepository extends JpaRepository<MovieActor, Long> {

    Optional<MovieActor> findByMovie_IdAndActor_Id(Long idActor, Long idMovie);
}
