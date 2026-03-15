package com.football.service;

import com.football.dto.LeagueRequestDto;
import com.football.dto.TeamRequestDto;
import com.football.dto.TeamResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TeamService {
    TeamResponseDto getTeamById(Long id);
    Page<TeamResponseDto> getAllTeams(int page,int size);
    void createTeam(TeamRequestDto teamRequestDto);
    List<TeamResponseDto> getTeamsByLeagueId(Long leagueId);
    void updateTeam(Long id, TeamRequestDto teamRequestDto);
    void deleteTeam(Long id);
}
