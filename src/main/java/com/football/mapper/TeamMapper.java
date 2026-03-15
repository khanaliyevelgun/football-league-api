package com.football.mapper;

import com.football.dao.entity.League;
import com.football.dao.entity.Team;
import com.football.dto.TeamRequestDto;
import com.football.dto.TeamResponseDto;

public class TeamMapper {
    private TeamMapper(){}
    public static TeamResponseDto mapTeamEntityToResponseDto(Team team){
        return TeamResponseDto.builder()
                .id(team.getId())
                .city(team.getCity())
                .name(team.getName())
                .stadium(team.getStadium())
                .foundYear(team.getFoundYear())
                .leagueName(team.getLeague().getName())
                .build();
    }
    public static Team mapTeamRequestDtoToTeamEntity(TeamRequestDto teamRequestDto, League league){
        return Team.builder().city(teamRequestDto.getCity())
                .name(teamRequestDto.getName())
                .stadium(teamRequestDto.getStadium())
                .foundYear(teamRequestDto.getFoundYear())
                .league(league).build();
    }

}
