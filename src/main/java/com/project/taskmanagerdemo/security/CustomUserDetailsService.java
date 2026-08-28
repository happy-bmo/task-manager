package com.project.taskmanagerdemo.security;

import com.project.taskmanagerdemo.entity.Account;
import com.project.taskmanagerdemo.exception.UsernameNotFound;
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
    private final AccountRepository _accountRepository;

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        Account account = _accountRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFound("USER NOT FOUND"));
        return new CustomUserDetails(account);
    }
}
