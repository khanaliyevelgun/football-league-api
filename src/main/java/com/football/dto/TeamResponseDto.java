package com.football.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TeamResponseDto {
    private Long id;
    private String name;
    private String city;
    private String stadium;
    private Integer foundYear;
    private String leagueName;
}
