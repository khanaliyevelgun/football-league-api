package com.football.service;

import com.football.dao.entity.Player;
import com.football.dao.entity.Team;
import com.football.dao.repository.PlayerRepository;
import com.football.dao.repository.TeamRepository;
import com.football.dto.PlayerRequestDto;
import com.football.dto.PlayerResponseDto;
import com.football.exception.PlayerDoesNotExistException;
import com.football.exception.TeamNotFoundException;
import com.football.mapper.PlayerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.football.mapper.PlayerMapper.mapPlayerEntityToPlayerResponseDto;
import static com.football.mapper.PlayerMapper.mapPlayerRequestDtoToPlayerEntity;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService{
    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;
    @Override
    public PlayerResponseDto getPlayerById(Long id) {
        return mapPlayerEntityToPlayerResponseDto(fetchPlayerIfExists(id));
    }

    @Override
    public Page<PlayerResponseDto> getAllPlayers(int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        return playerRepository.findAll(pageable).map(PlayerMapper::mapPlayerEntityToPlayerResponseDto);
    }

    @Override
    public void createPlayer(PlayerRequestDto playerRequestDto) {
        Team team = fetchTeamIfExists(playerRequestDto.getTeamId());
        playerRepository.save(mapPlayerRequestDtoToPlayerEntity(playerRequestDto,team));
    }

    @Override
    public void deletePlayer(Long id) {
        playerRepository.delete(fetchPlayerIfExists(id));
    }

    @Override
    public void updatePlayer(Long id, PlayerRequestDto playerRequestDto) {
        Player player = fetchPlayerIfExists(id);
        player.setFirstName(playerRequestDto.getFirstName());
        player.setLastName(playerRequestDto.getLastName());
        player.setAge(playerRequestDto.getAge());
        player.setNationality(playerRequestDto.getNationality());
        player.setJerseyNumber(playerRequestDto.getJerseyNumber());
        player.setPosition(playerRequestDto.getPosition());
        player.setTeam(fetchTeamIfExists(playerRequestDto.getTeamId()));
        playerRepository.save(player);
    }

    @Override
    public List<PlayerResponseDto> getPlayersByTeamId(Long teamId) {
        Team team = fetchTeamIfExists(teamId);
        return team.getPlayers().stream().map(PlayerMapper::mapPlayerEntityToPlayerResponseDto).toList();
    }
    private Player fetchPlayerIfExists(Long id){
        return playerRepository.findById(id).orElseThrow(()->new PlayerDoesNotExistException("Player does not exist"));
    }
    private Team fetchTeamIfExists(Long teamId){
       return teamRepository.findById(teamId).orElseThrow(()->new TeamNotFoundException("Team is not found with id: " + teamId));
    }
}
