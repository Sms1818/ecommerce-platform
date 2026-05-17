package com.app.ecommerce.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.app.ecommerce.entity.User;
import com.app.enums.Gender;
import com.app.enums.Role;

import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String username;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String profileImageUrl;
    private Boolean isEmailVerified;

    private Boolean isPhoneVerified;

    private Boolean isActive;

    private Role role;

    private LocalDateTime lastLogin;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public static UserResponse fromEntity(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setUsername(user.getUserName());
        response.setEmail(user.getEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setDateOfBirth(user.getDateOfBirth());
        response.setGender(user.getGender());
        response.setProfileImageUrl(user.getProfileImageUrl());
        response.setIsEmailVerified(user.getIsEmailVerified());
        response.setIsPhoneVerified(user.getIsPhoneVerified());
        response.setIsActive(user.getIsActive());
        response.setRole(user.getRole());
        response.setLastLogin(user.getLastLogin());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }
}
