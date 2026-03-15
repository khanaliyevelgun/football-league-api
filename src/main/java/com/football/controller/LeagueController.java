package com.football.controller;

import com.football.dto.LeagueRequestDto;
import com.football.dto.LeagueResponseDto;
import com.football.service.LeagueService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leagues")
@RequiredArgsConstructor
@Validated
public class LeagueController {
    private final LeagueService leagueService;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public LeagueResponseDto getLeagueById(@PathVariable @Min(0) Long id){
        return leagueService.getLeagueById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<LeagueResponseDto> getAllLeagues(@RequestParam @Min(0) int page, @RequestParam @Min(0) int size){
        return leagueService.getAllLeagues(page,size);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createLeague(@RequestBody @Valid LeagueRequestDto leagueRequestDto){
        leagueService.createLeague(leagueRequestDto);
    }
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void  updateLeague(@PathVariable @Min(0) Long id,@RequestBody @Valid LeagueRequestDto leagueRequestDto){
        leagueService.updateLeague(id,leagueRequestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteLeague(@PathVariable @Valid Long id){
        leagueService.deleteLeague(id);
    }

}
