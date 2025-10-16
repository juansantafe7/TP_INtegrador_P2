/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
USE tpi_prog2;

INSERT INTO empleado (eliminado, nombre, apellido, dni, email, fecha_ingreso, area)
VALUES (0,'Ana','Pérez','30111222','ana@empresa.com','2023-03-10','Ventas');

INSERT INTO legajo (eliminado, nro_legajo, categoria, estado, fecha_alta, observaciones, empleado_id)
VALUES (0,'LEG-0001','JR','ACTIVO','2023-03-11','Ingreso inicial', 1);