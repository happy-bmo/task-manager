INSERT INTO roles (name, created_at)
VALUES
    ('USER', SYSUTCDATETIME()),
    ('ADMIN', SYSUTCDATETIME());

INSERT INTO permissions (name, created_at)
VALUES
    ('TASK_CREATE', SYSUTCDATETIME()),
    ('TASK_READ', SYSUTCDATETIME()),
    ('TASK_UPDATE', SYSUTCDATETIME()),
    ('TASK_DELETE', SYSUTCDATETIME()),
    ('USER_MANAGE', SYSUTCDATETIME());

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
         CROSS JOIN permissions p
WHERE r.name = 'USER'
  AND p.name IN (
                 'TASK_CREATE',
                 'TASK_READ',
                 'TASK_UPDATE'
    );

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r
         CROSS JOIN permissions p
WHERE r.name = 'ADMIN';