package com.recipeassistant.backend.services;

public interface JwtService {
    String generateToken(String userId, String email);
}
