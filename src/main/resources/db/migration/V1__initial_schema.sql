CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    username VARCHAR(100) NOT NULL UNIQUE,
    passwd VARCHAR(200) NOT NULL,
    role_id BIGINT,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_role FOREIGN KEY (role_id)
        REFERENCES roles(id)
);

CREATE TABLE projects (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    finish BOOLEAN NOT NULL DEFAULT FALSE,
    date TIMESTAMP,
    user_id BIGINT,
    CONSTRAINT fk_project_user FOREIGN KEY (user_id)
        REFERENCES users(id)
);

CREATE TABLE project_todos (
    project_id BIGINT NOT NULL,
    todo TEXT NOT NULL,
    CONSTRAINT fk_project_todos FOREIGN KEY (project_id)
        REFERENCES projects(id)
);