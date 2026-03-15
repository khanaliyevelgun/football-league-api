package com.football.service;

import com.football.dto.PlayerRequestDto;
import com.football.dto.PlayerResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PlayerService {
    PlayerResponseDto getPlayerById(Long id);
    Page<PlayerResponseDto> getAllPlayers(int page,int size);
    void createPlayer(PlayerRequestDto playerRequestDto);
    void deletePlayer(Long id);
    void updatePlayer(Long id,PlayerRequestDto playerRequestDto);
    List<PlayerResponseDto> getPlayersByTeamId(Long teamId);
}
