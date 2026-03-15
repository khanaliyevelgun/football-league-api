package com.football.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TeamRequestDto {
    @NotBlank
    private String name;

    @NotBlank
    private String city;

    @NotBlank
    private String stadium;

    @NotNull
    private Integer foundYear;

    @NotNull
    private Long leagueId;
}
