package com.example.miniauth.dto;

import com.example.miniauth.domain.AppUser;

public record UserResponse(
        Long id,
        String username,
        String name,
        String role
) {

    public static UserResponse from(AppUser user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getName(),
                user.getRole().name()
        );
    }
}
