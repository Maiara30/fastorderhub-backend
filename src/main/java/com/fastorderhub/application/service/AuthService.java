package com.fastorderhub.application.service;

import com.fastorderhub.api.dto.auth.*;
import com.fastorderhub.api.exception.ApiException;
import com.fastorderhub.domain.repository.UserRepository;
import com.fastorderhub.infrastructure.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        var user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "CREDENCIAIS_INVALIDAS", "E-mail ou senha inválidos."));

        if (!user.isAtivo() || !passwordEncoder.matches(request.senha(), user.getSenhaHash())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "CREDENCIAIS_INVALIDAS", "E-mail ou senha inválidos.");
        }

        String token = jwtService.generateToken(user.getId(), user.getEmail(), user.getPerfil().name());
        return new LoginResponse(
                token,
                "Bearer",
                jwtService.getExpirationSeconds(),
                new LoginResponse.UserSummary(user.getId(), user.getNome(), user.getPerfil().name())
        );
    }
}
