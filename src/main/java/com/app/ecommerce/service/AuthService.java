package com.app.ecommerce.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.ecommerce.dto.AuthResponse;
import com.app.ecommerce.dto.LoginRequest;
import com.app.ecommerce.dto.SignupRequest;
import com.app.ecommerce.dto.UserResponse;
import com.app.ecommerce.entity.User;
import com.app.ecommerce.exception.DuplicateResourceException;
import com.app.ecommerce.exception.ResourceNotFoundException;
import com.app.ecommerce.repository.UserRepository;
import com.app.ecommerce.security.JwtService;
import com.app.enums.Role;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponse signUp(SignupRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }
        if (repository.existsByUserName(request.getUserName())) {
            throw new DuplicateResourceException("Username already exists");
        }

        if (repository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new DuplicateResourceException("Phone number already exists");
        }

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setDateOfBirth(request.getDateOfBirth());
        user.setGender(request.getGender());
        user.setProfileImageUrl(request.getProfileImageUrl());
        user.setRole(Role.CUSTOMER);

        User savedUser = repository.save(user);

        return new AuthResponse("User registered successfully", UserResponse.fromEntity(savedUser), null);
    }

    public AuthResponse login(LoginRequest request) {

        User user = repository.findByEmailOrUserName(request.getEmailOrUsername(), request.getEmailOrUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid email/username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResourceNotFoundException("Invalid email/username or password");
        }

        String token = jwtService.generateToken(user);
        return new AuthResponse("Login successful", UserResponse.fromEntity(user), token);
    }

}
