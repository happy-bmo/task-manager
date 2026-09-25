package com.project.taskmanagerdemo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.types.Expiration;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final StringRedisTemplate redisTemplate;
    private final String PREFIX = "refresh_token:";

    @Value("${jwt.refresh-token-expiration}")
    private long refreshTokenExp;

    public String create(Long accountId) {
        String refreshToken = generateToken();

        String key = PREFIX + hash(refreshToken);

        redisTemplate.opsForValue().set(
                key,
                String.valueOf(accountId),
                Expiration.from(refreshTokenExp, TimeUnit.SECONDS)
        );

        return refreshToken;
    }

    private String generateToken() {
        byte[] bytes = new byte[32];

        new SecureRandom().nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

    private String hash(String refreshToken) {
        try {
            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash =
                    digest.digest(
                            refreshToken.getBytes(StandardCharsets.UTF_8)
                    );

            return Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(hash);

        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException(
                    "SHA-256 algorithm is not available",
                    exception
            );
        }
    }

    public Long getAccountId(String refreshToken) {
        String key = PREFIX + refreshToken;

        String accountId = redisTemplate.opsForValue().get(key);

        if (accountId == null) {
            throw new RuntimeException("REFRESH TOKEN INVALID OR EXPIRED");
        }

        return Long.valueOf(accountId);
    }

    public void revoke(String refreshToken) {
        redisTemplate.delete(PREFIX + refreshToken);
    }
}
