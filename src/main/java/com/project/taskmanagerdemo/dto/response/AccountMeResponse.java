package com.project.taskmanagerdemo.dto.response;

public record AccountMeResponse(
        Long id,
        String email,
        String role
) {
}
