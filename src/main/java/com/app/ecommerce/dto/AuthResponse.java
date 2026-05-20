package com.app.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String message;
    private UserResponse response;
    /** JWT; set on login, null on signup until user signs in. */
    private String token;
}
