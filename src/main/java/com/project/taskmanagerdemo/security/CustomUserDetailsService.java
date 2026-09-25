package com.project.taskmanagerdemo.security;

import com.project.taskmanagerdemo.entity.Account;
import com.project.taskmanagerdemo.exception.EmailNotFound;
import com.project.taskmanagerdemo.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {
        Account account = accountRepository.findByEmailWithPermissions(email).orElseThrow(() -> new EmailNotFound(email));
        return new CustomUserDetails(account);
    }
}
