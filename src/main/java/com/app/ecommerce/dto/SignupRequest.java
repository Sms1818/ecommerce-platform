package com.app.ecommerce.dto;

import java.time.LocalDate;

import com.app.enums.Gender;

import lombok.Data;

@Data
public class SignupRequest {
    private String firstName;

    private String lastName;

    private String userName;

    private String email;

    private String password;

    private String phoneNumber;

    private LocalDate dateOfBirth;

    private Gender gender;

    private String profileImageUrl;
}
