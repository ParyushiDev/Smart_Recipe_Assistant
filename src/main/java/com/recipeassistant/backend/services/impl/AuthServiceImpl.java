package com.recipeassistant.backend.services.impl;

import com.recipeassistant.backend.dao.UserDao;
import com.recipeassistant.backend.dto.AuthResponse;
import com.recipeassistant.backend.dto.LoginRequest;
import com.recipeassistant.backend.dto.SignupRequest;
import com.recipeassistant.backend.exceptions.InvalidCredentialsException;
import com.recipeassistant.backend.exceptions.UserAlreadyExistsException;
import com.recipeassistant.backend.exceptions.UserNotFoundException;
import com.recipeassistant.backend.models.User;
import com.recipeassistant.backend.services.AuthService;
import com.recipeassistant.backend.services.JwtService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserDao userDao;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthServiceImpl(UserDao userDao, JwtService jwtService) {
        this.userDao = userDao;
        this.jwtService = jwtService;
    }

    @Override
    public AuthResponse signup(SignupRequest request) {
        if(userDao.findByEmail(request.getEmail()).isPresent()){
            throw new UserAlreadyExistsException("Email already registered. Try with another email Id.");
        }

        User savedUser = new User();

        String token = jwtService.generateToken(
                savedUser.getId(),
                savedUser.getEmail()
        );

        return new AuthResponse(token, savedUser.getId(), savedUser.getEmail());
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userDao.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException("Invalid email or Password."));

        if(!passwordEncoder.matches(request.getPassword(), user.getPasswords())){
            throw new InvalidCredentialsException("Invalid email or password.");
        }

        String token = jwtService.generateToken(
                user.getId(),
                user.getEmail()
        );

        return new AuthResponse(token, user.getId(), user.getEmail());
    }
}
