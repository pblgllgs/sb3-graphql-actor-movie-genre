package com.pblgllgs.graphql.models;
/*
 *
 * @author pblgl
 * Created on 14-11-2023
 *
 */

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "movies")
@Builder
public class Movie {
    @Id
    @GeneratedValue
    private Long id;
    @Column(unique = true)
    private String title;
    private int year;
    private String director;

}
