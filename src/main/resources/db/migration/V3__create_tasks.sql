CREATE TABLE tasks
(
    id          BIGINT IDENTITY(1,1) PRIMARY KEY,

    title       VARCHAR(255),

    description VARCHAR(255),

    created_by  VARCHAR(255),

    created_at  DATETIME2 NOT NULL,

    update_by   VARCHAR(255),

    updated_at  DATETIME2
);