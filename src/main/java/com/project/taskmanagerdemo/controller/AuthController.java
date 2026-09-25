package com.project.taskmanagerdemo.controller;

import com.project.taskmanagerdemo.dto.request.LoginRequest;
import com.project.taskmanagerdemo.dto.request.RegisterRequest;
import com.project.taskmanagerdemo.dto.response.AccountMeResponse;
import com.project.taskmanagerdemo.dto.response.RegisterResponse;
import com.project.taskmanagerdemo.dto.response.Response;
import com.project.taskmanagerdemo.service.AccountService;
import com.project.taskmanagerdemo.service.TokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Authentication",
        description = "Authentication and Authorization APIs"
)
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AccountService accountService;
    private final TokenService tokenService;

    @GetMapping("/me")
    public ResponseEntity<AccountMeResponse> me(Authentication authentication) {
        return ResponseEntity.ok(accountService.getCurrentUser(authentication));
    }

    @PostMapping("/register")
    public ResponseEntity<Response<RegisterResponse>> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(new Response<>(true, "ACCOUNT REGISTER SUCCESSFULLY", accountService.register(request)));
    }

    @PostMapping("/login")
    public ResponseEntity<Void> login(@Valid @RequestBody LoginRequest request, HttpServletResponse response) {
        accountService.login(request, response);

        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Refresh access token",
            description = """
                Generate a new access token using the
                refresh token stored in an HttpOnly cookie.
                """
    )
    @PostMapping("/refresh")
    public ResponseEntity<Void> refresh(@Parameter(hidden = true) @CookieValue(value = "refresh_token", required = false) String refreshToken, HttpServletResponse response) {
        if (refreshToken == null) {
            throw new RuntimeException("REFRESH TOKEN IS NULL");
        }

        tokenService.refresh(refreshToken, response);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@CookieValue(value = "refresh_token", required = false) String refreshToken) {
        if (refreshToken != null) {
            accountService.logout(refreshToken);
        }

        return  ResponseEntity.noContent().build();
    }
}
