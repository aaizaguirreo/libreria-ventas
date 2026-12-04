----------------------------------------------
--------------- DATOS DE PRUEBA --------------
----------------------------------------------
USE libreria_db;
SET NAMES utf8mb4;

----------------------------------------------
------ LIMPIA TABLAS ANTES DE EJECUTAR -------
----------------------------------------------
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE detalle_venta;
TRUNCATE TABLE venta;
TRUNCATE TABLE libro;
TRUNCATE TABLE cliente;
TRUNCATE TABLE usuario;
TRUNCATE TABLE categoria;
TRUNCATE TABLE rol;
SET FOREIGN_KEY_CHECKS = 1;

----------------------------------------------
----------------- ROLES ----------------------
----------------------------------------------
INSERT INTO rol(id_rol, nombre) VALUES 
(1, 'ADMIN'), (2, 'VENDEDOR');

----------------------------------------------
-------------- USUARIOS  ---------------------
----------------------------------------------
INSERT INTO usuario(id_usuario, username, password, nombres, id_rol, estado) VALUES 
(1, 'admin',    SHA2('admin123', 256),    'Administrador del Sistema', 1, 1),
(2, 'vendedor', SHA2('vendedor123', 256), 'Vendedor',     			   2, 1);

----------------------------------------------
------------- CATEGORÍAS  --------------------
----------------------------------------------
INSERT INTO categoria(id_categoria, nombre, estado) VALUES 
(1, 'Novela',          1),
(2, 'Ciencia Ficción', 1),
(3, 'Historia',        1),
(4, 'Infantil',        1),
(5, 'Tecnología',      1);

----------------------------------------------
---------------- LIBROS  ---------------------
----------------------------------------------
INSERT INTO libro(id_libro, isbn, titulo, autor, editorial, id_categoria, precio, stock, estado) VALUES 
(1,  '9786120000014', 'Cien años de soledad', 'Gabriel García Márquez', 'Sudamericana',									1, 89.90, 	25,	1),
(2,  '9786120000021', 'La ciudad y los perros', 'Mario Vargas Llosa', 'Alfaguara', 										1, 59.90, 	18,	1),
(3,  '9786120000038', 'El amor en los tiempos del cólera', 'Gabriel García Márquez', 'Oveja Negra', 					1, 75.50, 	12,	1),
(4,  '9786120000045', 'Travesuras de la niña mala', 'Mario Vargas Llosa', 'Alfaguara', 									1, 64.00, 	20, 1),
(5,  '9786120000052', 'Dune', 'Frank Herbert', 'Debolsillo', 															2, 95.00, 	15, 1),
(6,  '9786120000069', 'Fundación', 'Isaac Asimov', 'Debolsillo', 														2, 82.00, 	10, 1),
(7,  '9786120000076', 'Neuromante', 'William Gibson', 'Minotauro', 														2, 78.90, 	8,  1),
(8,  '9786120000083', 'El problema de los tres cuerpos', 'Liu Cixin', 'Nova', 											2, 99.90, 	14, 1),
(9,  '9786120000090', 'Sapiens: De animales a dioses', 'Yuval Noah Harari', 'Debate', 									3, 110.00, 	22, 1),
(10, '9786120000106', 'Historia del Perú contemporáneo', 'Carlos Contreras', 'IEP', 									3, 85.00, 	9,  1),
(11, '9786120000113', 'Los incas', 'Terence D''Altroy', 'Crítica', 														3, 72.50, 	11, 1),
(12, '9786120000120', '1491: Una nueva historia de las Américas antes de Colón', 'Charles C. Mann', 'Siete Cuentos',	3, 105.00, 	6,  1),
(13, '9786120000137', 'El principito', 'Antoine de Saint-Exupéry', 'Salamandra', 										4, 35.00, 	40, 1),
(14, '9786120000144', 'Harry Potter y la piedra filosofal', 'J. K. Rowling', 'Salamandra', 								4, 69.90, 	30, 1),
(15, '9786120000151', 'Charlie y la fábrica de chocolate', 'Roald Dahl', 'Loqueleo', 									4, 42.00, 	26, 1),
(16, '9786120000168', 'La telaraña de Carlota', 'E. B. White', 'HarperCollins', 										4, 15.00, 	19, 1),
(17, '9786120000175', 'Clean Code', 'Robert C. Martin', 'Prentice Hall', 												5, 120.00, 	7,  1),
(18, '9786120000182', 'Effective Java', 'Joshua Bloch', 'Addison-Wesley', 												5, 115.00, 	5,  1),
(19, '9786120000199', 'Head First Java', 'Kathy Sierra', 'O''Reilly', 													5, 98.00, 	13, 1),
(20, '9786120000205', 'Spring in Action', 'Craig Walls', 'Manning', 													5, 108.00, 	3,  1);

----------------------------------------------
--------------- CLIENTES  --------------------
----------------------------------------------
INSERT INTO cliente(id_cliente, documento, nombres, telefono, correo, direccion, estado) VALUES
(1,  '12345678', 'Ana Torres Quispe',      '987654321', 'ana.torres@gmail.com',      'Av. Los Álamos 123, Lima',	1),
(2,  '23456789', 'Luis Ramírez Soto',      '912345678', 'luis.ramirez@gmail.com',    'Jr. Puno 456, Arequipa',		1),
(3,  '34567890', 'María Fernández Rojas',  '998877665', 'maria.fernandez@gmail.com', 'Calle San Martín 789, Cusco', 1),
(4,  '45678901', 'Jorge Salazar Vega',     '955443322', 'jorge.salazar@gmail.com',   'Av. Perú 321, Trujillo', 		1),
(5,  '56789012', 'Carla Mendoza Díaz',     '933221144', 'carla.mendoza@gmail.com',   'Jr. Amazonas 654, Piura', 	1),
(6,  '67890123', 'Pedro Gutiérrez León',   '977665544', 'pedro.gutierrez@gmail.com', 'Av. Arequipa 987, Lima', 		1),
(7,  '78901234', 'Rosa Herrera Campos',    '944556677', 'rosa.herrera@gmail.com',    'Calle Real 147, Huancayo', 	1),
(8,  '89012345', 'Miguel Castro Ríos',     '966778899', 'miguel.castro@gmail.com',   'Av. Grau 258, Chiclayo', 		1),
(9,  '90123456', 'Lucía Vargas Paredes',   '911223344', 'lucia.vargas@gmail.com',    'Jr. Cusco 369, Puno', 		1),
(10, '11223344', 'Diego Flores Medina',    '988776655', 'diego.flores@gmail.com',    'Av. Bolognesi 741, Tacna', 	1);

----------------------------------------------
---------------- VENTAS  ---------------------
----------------------------------------------
INSERT INTO venta (id_venta, fecha, id_cliente, id_usuario, total) VALUES
(1, '2026-11-03 10:15:00', 1, 2, 159.90),
(2, '2026-11-05 11:40:00', 2, 2,  95.00),
(3, '2026-11-08 09:05:00', 3, 1, 431.00),
(4, '2026-11-12 16:25:00', 4, 2, 195.00),
(5, '2026-11-16 12:10:00', 5, 1, 315.70),
(6, '2026-11-20 17:50:00', 6, 2,  82.00),
(7, '2026-11-24 14:30:00', 7, 2, 254.30),
(8, '2026-11-27 18:05:00', 8, 1, 236.00);

----------------------------------------------
------------- DETALLE_VENTAS  ----------------
----------------------------------------------
INSERT INTO detalle_venta (id_detalle, id_venta, id_libro, cantidad, precio_unitario, subtotal) VALUES
(1,  1,  	1, 	1,  	89.90,		89.90),
(2,  1, 	13, 2,  	35.00,  	70.00),
(3,  2,  	5, 	1,  	95.00,  	95.00),
(4,  3, 	17, 1, 		120.00, 	120.00),
(5,  3, 	18, 1, 		115.00, 	115.00),
(6,  3, 	19, 2,  	98.00, 		196.00),
(7,  4,  	9, 	1, 		110.00, 	110.00),
(8,  4, 	10, 1,  	85.00,  	85.00),
(9,  5,  	2, 	2,  	59.90, 		119.80),
(10, 5, 	14, 1,  	69.90,  	69.90),
(11, 5, 	15, 3,  	42.00, 		126.00),
(12, 6, 	6, 	1,  	82.00,  	82.00),
(13, 7,  	3, 	1,  	75.50,  	75.50),
(14, 7,  	7, 	1,  	78.90,  	78.90),
(15, 7,  	8, 	1,  	99.90,  	99.90),
(16, 8,  	4, 	2,  	64.00, 		128.00),
(17, 8, 	20, 1, 		108.00, 	108.00);

----------------------------------------------
-------------- VERIFICACIÓN  -----------------
----------------------------------------------
-- Debe devolver 8 filas con control = 'OK'.
SELECT
    v.id_venta,
    DATE_FORMAT(v.fecha, '%d/%m/%Y %H:%i') AS fecha,
    c.nombres AS cliente,
    COUNT(d.id_detalle) AS lineas,
    GROUP_CONCAT(CONCAT(l.titulo, ' x', d.cantidad)
                 ORDER BY d.id_detalle SEPARATOR ' | ') AS detalle,
    SUM(d.subtotal) AS suma_subtotales,
    v.total AS total_venta,
    CASE WHEN SUM(d.subtotal) = v.total THEN 'OK' ELSE 'DIFERENCIA' END AS control
FROM venta v
INNER JOIN cliente c       ON c.id_cliente = v.id_cliente
INNER JOIN detalle_venta d ON d.id_venta = v.id_venta
INNER JOIN libro l         ON l.id_libro = d.id_libro
GROUP BY v.id_venta, v.fecha, c.nombres, v.total
ORDER BY v.id_venta;

-- Debe devolver 0.
SELECT COUNT(*) AS ventas_descuadradas
FROM (
    SELECT v.id_venta
    FROM venta v
    INNER JOIN detalle_venta d ON d.id_venta = v.id_venta
    GROUP BY v.id_venta, v.total
    HAVING SUM(d.subtotal) <> v.total
) AS descuadre;