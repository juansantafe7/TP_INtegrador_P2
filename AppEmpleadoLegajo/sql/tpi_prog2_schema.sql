/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
CREATE DATABASE IF NOT EXISTS tpi_prog2 CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE tpi_prog2;

DROP TABLE IF EXISTS legajo;
DROP TABLE IF EXISTS empleado;

CREATE TABLE empleado (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  eliminado TINYINT(1) NOT NULL DEFAULT 0,
  nombre VARCHAR(80) NOT NULL,
  apellido VARCHAR(80) NOT NULL,
  dni VARCHAR(15) NOT NULL UNIQUE,
  email VARCHAR(120),
  fecha_ingreso DATE,
  area VARCHAR(50)
);

-- Relación 1→1 recomendada: FK única en B (legajo) apuntando a A (empleado)
CREATE TABLE legajo (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  eliminado TINYINT(1) NOT NULL DEFAULT 0,
  nro_legajo VARCHAR(20) NOT NULL UNIQUE,
  categoria VARCHAR(30),
  estado ENUM('ACTIVO','INACTIVO') NOT NULL,
  fecha_alta DATE,
  observaciones VARCHAR(255),
  empleado_id BIGINT UNIQUE, -- garantiza 1 legajo por empleado
  CONSTRAINT fk_legajo_empleado
    FOREIGN KEY (empleado_id) REFERENCES empleado(id)
    ON DELETE CASCADE
);