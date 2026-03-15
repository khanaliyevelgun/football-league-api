package com.football.service;

import com.football.dao.entity.League;
import com.football.dao.entity.Team;
import com.football.dao.repository.LeagueRepository;
import com.football.dao.repository.TeamRepository;
import com.football.dto.LeagueRequestDto;
import com.football.dto.TeamRequestDto;
import com.football.dto.TeamResponseDto;
import com.football.exception.LeagueNotFoundException;
import com.football.exception.TeamNotFoundException;
import com.football.mapper.TeamMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.football.mapper.TeamMapper.mapTeamEntityToResponseDto;
import static com.football.mapper.TeamMapper.mapTeamRequestDtoToTeamEntity;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService{
    private final TeamRepository teamRepository;
    private final LeagueRepository leagueRepository;
    @Override
    public TeamResponseDto getTeamById(Long id) {
        return mapTeamEntityToResponseDto(fetchTeamIfExists(id));
    }

    @Override
    public Page<TeamResponseDto> getAllTeams(int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        return teamRepository.findAll(pageable).map(TeamMapper::mapTeamEntityToResponseDto);
    }

    @Override
    public void createTeam(TeamRequestDto teamRequestDto) {
        League league = fetchLeagueIfExists(teamRequestDto.getLeagueId());
        teamRepository.save(mapTeamRequestDtoToTeamEntity(teamRequestDto,league));
    }

    @Override
    public List<TeamResponseDto> getTeamsByLeagueId(Long leagueId) {
        return fetchLeagueIfExists(leagueId).getTeams().stream().map(TeamMapper::mapTeamEntityToResponseDto).toList();

    }

    @Override
    public void updateTeam(Long id, TeamRequestDto teamRequestDto) {
        League league = fetchLeagueIfExists(teamRequestDto.getLeagueId());
        Team team = fetchTeamIfExists(id);
        team.setCity(teamRequestDto.getCity());
        team.setName(teamRequestDto.getName());
        team.setLeague(league);
        team.setStadium(teamRequestDto.getStadium());
        team.setFoundYear(teamRequestDto.getFoundYear());
        teamRepository.save(team);
    }

    @Override
    public void deleteTeam(Long id) {
        teamRepository.delete(fetchTeamIfExists(id));
    }

    private Team fetchTeamIfExists(Long id){
        return teamRepository.findById(id).orElseThrow(()->new TeamNotFoundException("Team is not found with id: " + id));
    }
    private League fetchLeagueIfExists(Long id){
        return leagueRepository.findById(id).orElseThrow(()->new LeagueNotFoundException("League not found with id: " + id));
    }
}
