package com.football.dto;


import com.football.enums.Position;
import com.football.enums.Role;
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
public class PlayerRequestDto {
    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotNull
    private Integer age;

    @NotBlank
    private String nationality;

    @NotNull
    private Integer jerseyNumber;

    @NotNull
    private Position position;

    @NotNull
    private Long teamId;

}
