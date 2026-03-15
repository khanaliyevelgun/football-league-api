package com.football.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LeagueRequestDto {
    @NotBlank
    private String name;
    @NotBlank
    private String country;
    @NotBlank
    private String season;
    @NotNull
    @Positive
    private Integer numberOfTeams;
}
