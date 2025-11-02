package com.pblgllgs.graphql.repository;

import com.pblgllgs.graphql.models.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActorRepository extends JpaRepository<Actor, Long> {
}
