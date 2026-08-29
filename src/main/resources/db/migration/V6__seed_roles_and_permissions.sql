INSERT INTO roles (name)
VALUES ('USER'),
       ('ADMIN');

INSERT INTO permissions (name)
VALUES ('TASK_CREATE'),
       ('TASK_READ'),
       ('TASK_UPDATE'),
       ('TASK_DELETE'),
       ('USER_MANAGE');

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
         CROSS JOIN permissions p
WHERE r.name = 'USER'
  AND p.name IN (
                 'TASK_CREATE',
                 'TASK_READ'
    );

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
         CROSS JOIN permissions p
WHERE r.name = 'ADMIN';