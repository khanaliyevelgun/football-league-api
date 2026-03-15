package com.football.controller;

import com.football.exception.ExceptionResponse;
import com.football.exception.LeagueNotFoundException;
import com.football.exception.PlayerDoesNotExistException;
import com.football.exception.TeamNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.football.constants.ErrorCodes.*;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(LeagueNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse handleLeagueNotFoundException(LeagueNotFoundException ex){
        return new ExceptionResponse(LEAGUE_NOT_FOUND,ex.getMessage());
    }


    @ExceptionHandler(PlayerDoesNotExistException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse handlePlayerDoesNotExistException(PlayerDoesNotExistException ex){
        return new ExceptionResponse(PLAYER_NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(TeamNotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ExceptionResponse handleTeamDoesNotExistException(TeamNotFoundException ex){
        return new ExceptionResponse(TEAM_NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(BAD_REQUEST)
    public ExceptionResponse handleMethodArgumentNotValidException(MethodArgumentNotValidException ex){
        return new ExceptionResponse(VALIDATION_FAILED,ex.getMessage());
    }
    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ExceptionResponse handleBadCredentialsException(BadCredentialsException ex) {
        return new ExceptionResponse("INVALID_CREDENTIALS", "Invalid username or password");
    }
}
