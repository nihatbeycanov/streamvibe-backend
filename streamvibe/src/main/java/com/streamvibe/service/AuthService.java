package com.streamvibe.service;

import com.streamvibe.dto.request.LoginRequest;
import com.streamvibe.dto.request.RegisterRequest;
import com.streamvibe.dto.response.AuthResponse;
import com.streamvibe.dto.response.UserResponse;

public interface AuthService {

    UserResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    AuthResponse refreshToken(String refreshToken);

    void logout(String refreshToken);

    UserResponse getCurrentUser(Long userId);
}
