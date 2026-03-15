package com.football.service;

import com.football.dto.LeagueRequestDto;
import com.football.dto.LeagueResponseDto;
import org.springframework.data.domain.Page;


public interface LeagueService {
    Page<LeagueResponseDto> getAllLeagues(int page, int size);
    LeagueResponseDto getLeagueById(Long id);
    void createLeague(LeagueRequestDto requestDto);
    void updateLeague(Long id,LeagueRequestDto requestDto);
    void deleteLeague(Long id);

}
