package com.project.taskmanagerdemo.dto.account;

public record LoginResult(
        String accessToken,
        String refreshToken
) {
}
