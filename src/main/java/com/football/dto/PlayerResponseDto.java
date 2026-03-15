package com.football.dto;

import com.football.enums.Position;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PlayerResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private Integer age;
    private String nationality;
    private Integer jerseyNumber;
    private Position position;
    private String teamName;
    private String leagueName;
}
