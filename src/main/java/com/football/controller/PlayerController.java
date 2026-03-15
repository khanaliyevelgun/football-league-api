package com.football.controller;

import com.football.dto.PlayerRequestDto;
import com.football.dto.PlayerResponseDto;
import com.football.service.PlayerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
@Validated
public class PlayerController {
    private final PlayerService playerService;
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public PlayerResponseDto getPlayerById(@PathVariable @Min(0) Long id){
        return playerService.getPlayerById(id);
    }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<PlayerResponseDto> getAllPlayers(@RequestParam @Min(0) int page,@RequestParam @Min(0) int size){
        return playerService.getAllPlayers(page,size);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createPlayer(@RequestBody @Valid PlayerRequestDto playerRequestDto){
        playerService.createPlayer(playerRequestDto);
    }
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updatePlayer(@PathVariable @Min(0) Long id,@RequestBody @Valid PlayerRequestDto playerRequestDto){
         playerService.updatePlayer(id,playerRequestDto);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayer(@PathVariable @Min(0) Long id){
        playerService.deletePlayer(id);
    }
    @GetMapping("/teams/{teamId}")
    @ResponseStatus(HttpStatus.OK)
    public List<PlayerResponseDto> getPlayersByTeamId(@PathVariable @Min(0) Long teamId){
        return   playerService.getPlayersByTeamId(teamId);
    }

}
