package com.recipeassistant.backend.services;

import com.recipeassistant.backend.dto.AuthResponse;
import com.recipeassistant.backend.dto.LoginRequest;
import com.recipeassistant.backend.dto.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);
    AuthResponse login(LoginRequest request);
}
