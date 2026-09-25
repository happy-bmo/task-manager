package com.project.taskmanagerdemo.service;

import com.project.taskmanagerdemo.entity.Account;
import com.project.taskmanagerdemo.exception.AccountNotFound;
import com.project.taskmanagerdemo.repository.AccountRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final AccountRepository accountRepository;

    public void issueTokens(
            Account account,
            HttpServletResponse response
    ) {
        String accessToken =
                jwtService.generateAccessToken(account.getEmail(), account.getRole().getRoleName());

        String refreshToken =
                refreshTokenService.create(account.getId());

        setAccessTokenCookie(
                response,
                accessToken
        );

        setRefreshTokenCookie(
                response,
                refreshToken
        );
    }

    public void revokeRefreshToken(String refreshToken) {
        refreshTokenService.revoke(refreshToken);
        clearRefreshToken();
    }

    public void refresh(
            String oldRefreshToken,
            HttpServletResponse response
    ) {
        Long accountId =
                refreshTokenService.getAccountId(
                        oldRefreshToken
                );

        refreshTokenService.revoke(
                oldRefreshToken
        );

        Account account =
                accountRepository.findById(accountId)
                        .orElseThrow(() ->
                                new AccountNotFound(
                                        accountId
                                )
                        );

        issueTokens(
                account,
                response
        );
    }

    private void clearRefreshToken() {
        ResponseCookie
                .from("refresh_token", "")
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(0)
                .sameSite("Lax")
                .build();
    }

    private void setAccessTokenCookie(
            HttpServletResponse response,
            String accessToken
    ) {
        ResponseCookie cookie = ResponseCookie
                .from("access_token", accessToken)
                .httpOnly(true)
                .secure(false) // true khi production HTTPS
                .sameSite("Lax")
                .path("/")
                .maxAge(Duration.ofMinutes(15))
                .build();

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                cookie.toString()
        );
    }

    private void setRefreshTokenCookie(
            HttpServletResponse response,
            String refreshToken
    ) {
        ResponseCookie cookie = ResponseCookie
                .from("refresh_token", refreshToken)
                .httpOnly(true)
                .secure(false) // true khi production HTTPS
                .sameSite("Lax")
                .path("/api/auth")
                .maxAge(Duration.ofDays(30))
                .build();

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                cookie.toString()
        );
    }
}