package com.project.taskmanagerdemo.entity;

import com.project.taskmanagerdemo.enums.AuthProvider;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "account_identities",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_account_identities_provider_subject",
                        columnNames = {"provider", "provider_subject"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class AccountIdentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private AuthProvider provider;

    @Column(name = "provider_subject", nullable = false)
    private String providerSubject;
}