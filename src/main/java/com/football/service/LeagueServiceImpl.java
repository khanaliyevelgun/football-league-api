package com.football.service;

import com.football.dao.entity.League;
import com.football.dao.repository.LeagueRepository;
import com.football.dto.LeagueRequestDto;
import com.football.dto.LeagueResponseDto;
import com.football.exception.LeagueNotFoundException;
import com.football.mapper.LeagueMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import static com.football.mapper.LeagueMapper.mapLeagueEntityToLeagueResponseDto;
import static com.football.mapper.LeagueMapper.mapLeagueRequestDtoToLeagueEntity;

@Service
@RequiredArgsConstructor
public class LeagueServiceImpl implements LeagueService{
    private final LeagueRepository leagueRepository;
    @Override
    public Page<LeagueResponseDto> getAllLeagues(int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        return leagueRepository.findAll(pageable).map(LeagueMapper::mapLeagueEntityToLeagueResponseDto);
    }

    @Override
    public LeagueResponseDto getLeagueById(Long id) {
        return mapLeagueEntityToLeagueResponseDto(fetchLeagueIfExists(id));
    }

    @Override
    public void createLeague(LeagueRequestDto requestDto) {
        leagueRepository.save(mapLeagueRequestDtoToLeagueEntity(requestDto));
    }

    @Override
    public void updateLeague(Long id, LeagueRequestDto requestDto) {
        League league = fetchLeagueIfExists(id);
        league.setCountry(requestDto.getCountry());
        league.setName(requestDto.getName());
        league.setNumberOfTeams(requestDto.getNumberOfTeams());
        league.setSeason(requestDto.getSeason());
        leagueRepository.save(league);
    }

    @Override
    public void deleteLeague(Long id) {
        leagueRepository.delete(fetchLeagueIfExists(id));
    }
    private League fetchLeagueIfExists(Long id){
        return leagueRepository.findById(id).orElseThrow(()->new LeagueNotFoundException("League not found with id: " + id));
    }
}


