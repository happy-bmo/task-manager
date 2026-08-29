CREATE TABLE user_info
(
    id         BIGINT IDENTITY(1,1) PRIMARY KEY,

    first_name VARCHAR(255),

    last_name  VARCHAR(255),

    dob        DATE,

    bio        VARCHAR(255),

    account_id BIGINT NOT NULL,

    CONSTRAINT uk_user_info_account_id UNIQUE (account_id),

    CONSTRAINT fk_user_info_account
        FOREIGN KEY (account_id)
            REFERENCES accounts (id)
);