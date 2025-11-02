package com.pblgllgs.graphql.repository;

import com.pblgllgs.graphql.models.MovieGenre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieGenreRepository extends JpaRepository<MovieGenre, Long> {
}
