package com.pblgllgs.graphql.repository;

import com.pblgllgs.graphql.models.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<Genre,Long> {
}
