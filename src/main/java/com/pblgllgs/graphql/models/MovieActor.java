package com.pblgllgs.graphql.models;
/*
 *
 * @author pblgl
 * Created on 15-11-2023
 *
 */

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "movie_actor")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MovieActor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_actor")
    private Actor actor;

    @ManyToOne
    @JoinColumn(name = "id_movie")
    private Movie movie;

}
