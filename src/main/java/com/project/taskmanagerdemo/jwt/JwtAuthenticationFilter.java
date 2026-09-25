package com.project.taskmanagerdemo.jwt;

import com.project.taskmanagerdemo.security.CustomUserDetails;
import com.project.taskmanagerdemo.security.CustomUserDetailsService;
import com.project.taskmanagerdemo.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       String token = extractAccessToken(request);

       if (token == null) {
           filterChain.doFilter(request, response);
           return;
       }

       String username;

       try {
           username = jwtService.extractUsername(token);
       } catch (Exception e) {
           filterChain.doFilter(request, response);
           return;
       }

       if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
           CustomUserDetails userDetails = (CustomUserDetails) userDetailsService.loadUserByUsername(username);

           if (jwtService.isTokenValid(userDetails, token)) {
               UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                       username,
                       null,
                       userDetails.getAuthorities()
               );

               authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

               SecurityContextHolder.getContext().setAuthentication(authentication);
           }
       }

        filterChain.doFilter(request, response);
    }

    private String extractAccessToken(HttpServletRequest request) {
        if (request.getCookies() == null) {
            return null;
        }

        for (Cookie cookie : request.getCookies()) {
            if ("access_token".equals(cookie.getName())) {
                return cookie.getValue();
            }
        }

        return null;
    }
}
