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

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "actors")
@Builder
public class Actor {
    @Id
    @GeneratedValue
    private Long id;
    @Column(unique = true)
    private String name;
}