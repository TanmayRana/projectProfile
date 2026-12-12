package com.example.projectProfile.dto;

import com.example.projectProfile.entity.User;

import java.time.LocalDateTime;

public record UserResponse(Long id, String username, String email, User.Role role,
                           LocalDateTime createdAt, LocalDateTime updatedAt, boolean active) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole(),
                user.getCreatedAt(), user.getUpdatedAt(), user.isActive());
    }
}
