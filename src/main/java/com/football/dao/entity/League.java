package com.football.dao.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "leagues")
@Entity
@Builder
public class League {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "country")
    private String country;

    @Column(name = "season")
    private String season;

    @Column(name = "number_of_teams")
    private Integer numberOfTeams;

    @OneToMany(mappedBy = "league",cascade = CascadeType.ALL)
    private List<Team> teams;

}
