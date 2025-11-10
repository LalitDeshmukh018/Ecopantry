package com.ecopantry.service;

import com.ecopantry.dto.LoginRequestDto;
import com.ecopantry.dto.LoginResponseDto;
import com.ecopantry.dto.SignupDto;
import com.ecopantry.dto.UserDto;
import com.ecopantry.model.User;
import com.ecopantry.repository.UserRepository;
import com.ecopantry.security.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public UserDto signup(SignupDto signupDto) {
        if (userRepository.findByEmail(signupDto.getEmail()) != null) {
            throw new IllegalArgumentException("Email already registered");
        }

        User user = User.builder()
                .name(signupDto.getName())
                .email(signupDto.getEmail())
                .password(passwordEncoder.encode(signupDto.getPassword()))
                .createdAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);

        return new UserDto(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        User existing = userRepository.findByEmail(loginRequestDto.getEmail());
        if (existing == null) {
            throw new IllegalArgumentException("User not found");
        }

        if (!passwordEncoder.matches(loginRequestDto.getPassword(), existing.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(existing.getEmail());

        LoginResponseDto response = new LoginResponseDto();
        response.setId(existing.getId());
        response.setToken(token);

        return response;
    }
}
