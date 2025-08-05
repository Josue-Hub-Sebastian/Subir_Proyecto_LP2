drop DATABASE AplicacionWeb;
CREATE DATABASE IF NOT EXISTS AplicacionWeb;
USE AplicacionWeb;

-- Tabla de roles
CREATE TABLE IF NOT EXISTS roles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);
-- Tabla de usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    dni VARCHAR(20) NOT NULL,
    correo VARCHAR(100) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);
-- ALTER TABLE usuarios DROP COLUMN edad;
-- Tabla intermedia usuario_roles
CREATE TABLE IF NOT EXISTS usuario_roles (
    usuario_id BIGINT NOT NULL,
    rol_id BIGINT NOT NULL,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id),
    FOREIGN KEY (rol_id) REFERENCES roles(id),
    PRIMARY KEY (usuario_id, rol_id)
);

-- Insertar roles
INSERT INTO roles(nombre) VALUES ('ROLE_ADMIN'), ('ROLE_CLIENTE');

-- Usuario ADMIN
INSERT INTO usuarios(nombre, apellidos, dni, correo, telefono, username, password)
VALUES ('Brigite', 'Diaz', '12345678', 'bri.admin@example.com', '987654321', 'admin', 'admin123');

-- Usuario CLIENTE
INSERT INTO usuarios(nombre, apellidos, dni, correo, telefono, username, password)
VALUES ('Brigitte', 'Olortegui', '87654321', 'brigitte.cliente@example.com', '912345678', 'cliente', 'cliente123');

/*-- Insertar usuarios con contraseñas SIN ENCRIPTAR
INSERT INTO usuarios(username, password) VALUES 
('admin', 'admin123'),
('cliente', 'cliente123');*/

-- Asignar roles
INSERT INTO usuario_roles(usuario_id, rol_id) VALUES 
(1, 1), -- admin -> ROLE_ADMIN
(2, 2); -- cliente -> ROLE_CLIENTE

select * from usuario_roles