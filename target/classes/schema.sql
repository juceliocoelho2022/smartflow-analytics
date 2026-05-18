
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100),
    email VARCHAR(100),
    senha VARCHAR(255),
    perfil VARCHAR(50)
);

CREATE TABLE projects (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100),
    status VARCHAR(50)
);

CREATE TABLE tickets (
    id SERIAL PRIMARY KEY,
    titulo VARCHAR(255),
    descricao TEXT,
    prioridade VARCHAR(50),
    status VARCHAR(50),
    user_id INTEGER REFERENCES users(id),
    project_id INTEGER REFERENCES projects(id)
);
