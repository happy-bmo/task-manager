package com.project.taskmanagerdemo.repository;

import com.project.taskmanagerdemo.entity.AccountIdentity;
import com.project.taskmanagerdemo.enums.AuthProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountIdentityRepository extends JpaRepository<AccountIdentity, Long> {
    Optional<AccountIdentity> findByProviderAndProviderSubject(
            AuthProvider provider,
            String providerSubject
    );
}