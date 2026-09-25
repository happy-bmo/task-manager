CREATE TABLE accounts
(
    id              BIGINT IDENTITY(1,1) PRIMARY KEY,
    email           VARCHAR(255) NOT NULL,
    password_hash   VARCHAR(255) NULL,
    email_verified  BIT NOT NULL DEFAULT 0,
    role_id         BIGINT       NOT NULL,
    status          VARCHAR(255) NOT NULL,
    created_at      DATETIME2    NOT NULL,

    CONSTRAINT uk_accounts_email UNIQUE (email),

    CONSTRAINT fk_accounts_role
        FOREIGN KEY (role_id)
            REFERENCES roles (id)
);