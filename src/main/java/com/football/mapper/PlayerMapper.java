package com.football.mapper;
import com.football.dao.entity.Player;
import com.football.dao.entity.Team;
import com.football.dto.PlayerRequestDto;
import com.football.dto.PlayerResponseDto;

public class PlayerMapper {
    private PlayerMapper(){}
    public static PlayerResponseDto mapPlayerEntityToPlayerResponseDto(Player player){
       return PlayerResponseDto.builder().id(player.getId())
                .age(player.getAge())
                .leagueName(player.getTeam().getLeague().getName())
                .firstName(player.getFirstName())
                .lastName(player.getLastName())
                .nationality(player.getNationality())
                .jerseyNumber(player.getJerseyNumber())
                .position(player.getPosition())
                .teamName(player.getTeam().getName()).build();
    }
    public static Player mapPlayerRequestDtoToPlayerEntity(PlayerRequestDto playerRequestDto, Team team){
        return Player.builder().firstName(playerRequestDto.getFirstName())
                .lastName(playerRequestDto.getLastName())
                .nationality(playerRequestDto.getNationality())
                .position(playerRequestDto.getPosition())
                .age(playerRequestDto.getAge())
                .jerseyNumber(playerRequestDto.getJerseyNumber())
                .team(team).build();
    }
}
