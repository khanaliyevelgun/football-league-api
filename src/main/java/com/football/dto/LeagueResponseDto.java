package com.football.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class LeagueResponseDto {
    private Long id;
    private String name;
    private String country;
    private String season;
    private Integer numberOfTeams;
}
