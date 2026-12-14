-- Propuesta inicial para revisión de Jorge y el equipo.
CREATE DATABASE IF NOT EXISTS gestion_usuarios
    CHARACTER SET utf8mb4;
USE gestion_usuarios;

CREATE TABLE IF NOT EXISTS Persona (
    id INT NOT NULL AUTO_INCREMENT,
    cedula VARCHAR(10) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
