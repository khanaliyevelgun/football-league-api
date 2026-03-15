package com.football.service;

import com.football.dao.entity.User;
import com.football.dao.repository.UserRepository;
import com.football.dto.LoginRequestDto;
import com.football.dto.LoginResponseDto;
import com.football.dto.RegisterRequestDto;
import com.football.enums.Role;
import com.football.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;




    @Override
    public void register(RegisterRequestDto requestDto) {
        userRepository.save(User.builder()
                .username(requestDto.getUsername())
                .email(requestDto.getEmail())
                .password(passwordEncoder.encode(requestDto.getPassword()))
                .role(Role.ROLE_USER)
                .build());


    }

    @Override
    public LoginResponseDto login(LoginRequestDto requestDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        requestDto.getUsername(),
                        requestDto.getPassword()
                )
        );
        String token = jwtService.generateToken(requestDto.getUsername());
        return new LoginResponseDto(token);
    }
}
