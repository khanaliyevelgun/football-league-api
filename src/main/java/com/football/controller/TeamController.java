package com.football.controller;

import com.football.dto.TeamRequestDto;
import com.football.dto.TeamResponseDto;
import com.football.service.TeamService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
@Validated
public class TeamController {
    private final TeamService teamService;
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TeamResponseDto getTeamById(@PathVariable @Min(0) Long id){
       return teamService.getTeamById(id);
    }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<TeamResponseDto> getAllTeams(@RequestParam @Min(0) int page,@RequestParam @Min(0) int size){
        return teamService.getAllTeams(page,size);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createTeam(@RequestBody TeamRequestDto teamRequestDto){
        teamService.createTeam(teamRequestDto);
    }
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateTeam(@PathVariable @Min(0) Long id, @RequestBody TeamRequestDto teamRequestDto){
        teamService.updateTeam(id,teamRequestDto);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeam(@PathVariable @Min(0) Long id){
        teamService.deleteTeam(id);
    }
    @GetMapping("/leagues/{leagueId}")
    @ResponseStatus(HttpStatus.OK)
    public List<TeamResponseDto> getTeamsByLeagueId(@PathVariable @Min(0) Long leagueId){
        return teamService.getTeamsByLeagueId(leagueId);
    }
}
