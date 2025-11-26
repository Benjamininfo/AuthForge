INSERT INTO roles (name) VALUES ('ROLE_ADMIN');
INSERT INTO roles (name) VALUES ('ROLE_USER');

INSERT INTO users (name, last_name, username, passwd, role_id, enabled)
VALUES ('Carlos', 'Valdivia', 'admin', '$2a$12$tFIG3Xewrwt1GYD5UlEnzeiTAzuc1.D8JGN7sYP8LPDILevAGCmAm',
        (SELECT id FROM roles WHERE name = 'ROLE_ADMIN'), true),
        ('Benjamín', 'Fuentes', 'test', '$2a$12$lJ3oc3WbiYInMpfdfZNVre9anN0w/e87Kjj4Sjg40ptRs3pF3tVIu',
                (SELECT id FROM roles WHERE name = 'ROLE_USER'), true);

INSERT INTO projects (name, description, finish, date, user_id)
VALUES (
    'Gestor de Tareas',
    'Aplicación para gestionar tareas diarias y avances.',
    false,
    NOW(),
    (SELECT id FROM users WHERE username = 'test')
);

INSERT INTO projects (name, description, finish, date, user_id)
VALUES (
    'Sistema de Inventario',
    'Proyecto para administrar materiales y stock en tiempo real.',
    false,
    NOW(),
    (SELECT id FROM users WHERE username = 'test')
);

INSERT INTO project_todos (project_id, todo)
VALUES
(1, 'Diseñar interfaz inicial'),
(1, 'Implementar backend'),
(1, 'Conectar API'),
(1, 'Hacer despliegue');

INSERT INTO project_todos (project_id, todo)
VALUES
(2, 'Analizar requerimientos'),
(2, 'Crear base de datos'),
(2, 'Construir endpoints REST'),
(2, 'Documentar con Swagger');