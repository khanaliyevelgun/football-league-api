package com.football.service;

import com.football.dto.LoginRequestDto;
import com.football.dto.LoginResponseDto;
import com.football.dto.RegisterRequestDto;

public interface AuthService {
    void register(RegisterRequestDto requestDto);
    LoginResponseDto login(LoginRequestDto requestDto);
}
