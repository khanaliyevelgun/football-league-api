package com.football.mapper;

import com.football.dao.entity.League;
import com.football.dto.LeagueRequestDto;
import com.football.dto.LeagueResponseDto;

public class LeagueMapper {
    private LeagueMapper(){}
    public static League mapLeagueRequestDtoToLeagueEntity(LeagueRequestDto requestDto){
        return League.builder()
                .name(requestDto.getName())
                .country(requestDto.getCountry())
                .season(requestDto.getSeason())
                .numberOfTeams(requestDto.getNumberOfTeams()).build();
    }
    public static LeagueResponseDto mapLeagueEntityToLeagueResponseDto(League league){
       return LeagueResponseDto.builder().name(league.getName())
               .season(league.getSeason())
               .country(league.getCountry())
               .numberOfTeams(league.getNumberOfTeams())
               .id(league.getId()).build();
    }
}
