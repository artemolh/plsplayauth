package com.plsplay.plsplayauth.service;

import com.plsplay.plsplayauth.dto.LoginRequest;
import com.plsplay.plsplayauth.dto.RegisterRequest;
import com.plsplay.plsplayauth.dto.TokenResponse;

public interface AuthService {
	TokenResponse login(LoginRequest request);
	TokenResponse refresh(String refreshToken);
    void register(RegisterRequest request);
}


