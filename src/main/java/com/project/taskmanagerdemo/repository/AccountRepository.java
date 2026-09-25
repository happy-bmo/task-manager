package com.project.taskmanagerdemo.repository;

import com.project.taskmanagerdemo.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByEmail(String email);
    boolean existsByEmail(String username);

    @Query("""
        SELECT DISTINCT a
        FROM Account a
        JOIN FETCH a.role r
        LEFT JOIN FETCH r.permission
        WHERE a.email = :email
    """)
    Optional<Account> findByEmailWithPermissions(
            @Param("email") String email
    );
}
