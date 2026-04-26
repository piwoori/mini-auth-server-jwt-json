package com.example.miniauth.dto;

public record AuthResponse(
        String tokenType,
        String accessToken
) {

    public static AuthResponse bearer(String accessToken) {
        return new AuthResponse("Bearer", accessToken);
    }
}
