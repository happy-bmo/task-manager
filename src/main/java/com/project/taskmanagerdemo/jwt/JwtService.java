package com.project.taskmanagerdemo.jwt;

import com.project.taskmanagerdemo.security.CustomUserDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey secret;
    private final long exp;

    public JwtService(@Value("${jwt.secret}") String secret,
                      @Value("${jwt.access-token-expiration}") long exp) {
        this.secret = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
        this.exp = exp;
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser().verifyWith(secret).build().parseSignedClaims(token).getPayload();
    }

    private boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    public String generateToken(UserDetails userDetails) {
        Date now = new Date();

        CustomUserDetails customUserDetails = (CustomUserDetails) userDetails;

        String role = customUserDetails.getAuthorities().iterator().next().getAuthority();

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claim("role", role)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + exp))
                .signWith(secret)
                .compact();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenValid(UserDetails userDetails, String token) {
        String username = extractAllClaims(token).getSubject();

        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}
