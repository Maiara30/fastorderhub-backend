package com.fastorderhub.api.controller;

import com.fastorderhub.api.dto.auth.LoginRequest;
import com.fastorderhub.api.dto.auth.LoginResponse;
import com.fastorderhub.application.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
    
}