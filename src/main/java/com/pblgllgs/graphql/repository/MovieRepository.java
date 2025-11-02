package com.pblgllgs.graphql.repository;

import com.pblgllgs.graphql.models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
