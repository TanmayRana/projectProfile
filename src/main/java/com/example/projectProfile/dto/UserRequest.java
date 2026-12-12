package com.example.projectProfile.dto;

import com.example.projectProfile.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.ToString;

@Data
public class UserRequest {

    @NotBlank
    @Size(max = 50)
    private String username;

    @NotBlank
    @Size(max = 255)
    @ToString.Exclude
    private String password;

    @NotBlank
    @Email
    @Size(max = 100)
    private String email;

    @NotNull
    private User.Role role;

    private boolean active = true;
}
