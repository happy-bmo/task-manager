ALTER TABLE accounts
    ADD role_id BIGINT;

ALTER TABLE accounts
    ADD CONSTRAINT fk_accounts_role
        FOREIGN KEY (role_id)
            REFERENCES roles(id);