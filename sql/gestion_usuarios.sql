-- Script de creación de base de datos y tabla Persona (Laboratorio 4 - JDBC)
CREATE DATABASE IF NOT EXISTS gestion_usuarios
    CHARACTER SET utf8mb4;
USE gestion_usuarios;

CREATE TABLE IF NOT EXISTS Persona (
    id INT NOT NULL AUTO_INCREMENT,
    cedula VARCHAR(10) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
