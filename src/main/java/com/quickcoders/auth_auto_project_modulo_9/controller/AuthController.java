package com.quickcoders.auth_auto_project_modulo_9.controller;

import com.quickcoders.auth_auto_project_modulo_9.dto.LoginRequest;
import com.quickcoders.auth_auto_project_modulo_9.dto.LoginResponse;
import com.quickcoders.auth_auto_project_modulo_9.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.senha()));

        return new LoginResponse(tokenService.gerarToken(authentication), tokenService.getExpirationTime());

    }
}
