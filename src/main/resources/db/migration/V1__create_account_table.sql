CREATE TABLE accounts
(
    id            BIGINT IDENTITY(1,1) PRIMARY KEY,

    username      VARCHAR(255) NOT NULL,

    password_hash VARCHAR(255) NOT NULL,

    role          VARCHAR(50)  NOT NULL,

    status        VARCHAR(255) NOT NULL,

    CONSTRAINT uk_accounts_username UNIQUE (username)
);