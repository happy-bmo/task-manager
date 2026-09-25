package com.project.taskmanagerdemo.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Email is required")
        @Email(message = "Must be email (abc@gmail.com)")
        String email,

        @NotBlank(message = "Password is required")
        @Size( min = 8, message = "Password should be longer than 8 characters.")
        String password,

        @NotBlank(message = "Confirm password is required")
        String confirmPassword
) {
};
