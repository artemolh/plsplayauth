package com.plsplay.plsplayauth.controller;

import com.plsplay.plsplayauth.dto.LoginRequest;
import com.plsplay.plsplayauth.dto.RefreshRequest;
import com.plsplay.plsplayauth.dto.TokenResponse;
import com.plsplay.plsplayauth.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import com.plsplay.plsplayauth.dto.RegisterRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @Operation(summary = "Login with phone+password", description = "Returns access/refresh tokens")
    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@RequestBody @Valid LoginRequest body) {
        return ResponseEntity.ok(authService.login(body));
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refresh(@RequestBody @Valid RefreshRequest body) {
        return ResponseEntity.ok(authService.refresh(body.refreshToken()));
    }

    @Operation(summary = "Register", description = "Регистрация пользователя по номеру телефона и паролю")
    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterRequest body) {
        authService.register(body);
        return ResponseEntity.ok().build();
    }
}



