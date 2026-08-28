package com.project.taskmanagerdemo.dto.account;

import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(
        @NotEmpty
        String username,

        @NotEmpty
        String password
) {
}
