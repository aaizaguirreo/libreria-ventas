----------------------------------------------
--- CREACION DE BASE DE DATOS 'libreria_db'---
----------------------------------------------
DROP DATABASE IF EXISTS libreria_db;
CREATE DATABASE libreria_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE libreria_db;
----------------------------------------------
---------- CREACION DE USUARIO COMÚN ---------
----------------------------------------------
CREATE USER IF NOT EXISTS 'libreria'@'localhost' IDENTIFIED BY 'libreria123';
GRANT ALL PRIVILEGES ON libreria_db.* TO 'libreria'@'localhost'; 
FLUSH PRIVILEGES;
----------------------------------------------
------------- CREACIÓN DE TABLAS -------------
----------------------------------------------
CREATE TABLE rol (
	id_rol 	INT 			AUTO_INCREMENT		PRIMARY KEY,
	nombre	VARCHAR(20)		NOT NULL			UNIQUE,
	CONSTRAINT chk_rol_nombre CHECK (
		nombre IN ('ADMIN', 'VENDEDOR')
	)
);

CREATE TABLE usuario(
	id_usuario	INT				AUTO_INCREMENT		PRIMARY KEY,
	username	VARCHAR(50)		NOT NULL			UNIQUE,
	password	VARCHAR(255)	NOT NULL,
	nombres		VARCHAR(250)	NOT NULL,
	id_rol		INT				NOT NULL,
	estado		INT				NOT NULL			DEFAULT 1,
	CONSTRAINT chk_usuario_estado CHECK (
		estado IN(0, 1)
	),
	CONSTRAINT fk_usuario_rol FOREIGN KEY 
		(id_rol) REFERENCES rol(id_rol)
);

CREATE TABLE categoria(
	id_categoria	INT				AUTO_INCREMENT	PRIMARY KEY,
	nombre			VARCHAR(50)		NOT NULL		UNIQUE,
	estado			INT				NOT NULL		DEFAULT 1,
	CONSTRAINT chk_categoria_estado CHECK (
		estado IN(0, 1)
	)
);

CREATE TABLE libro(
	id_libro		INT				AUTO_INCREMENT	PRIMARY KEY, 
	isbn			VARCHAR(13)		NOT NULL		UNIQUE,
	titulo			VARCHAR(250)	NOT NULL,
	autor			VARCHAR(250)	NOT NULL,
	editorial		VARCHAR(250),
	id_categoria	INT				NOT NULL,
	precio			DECIMAL(8,2)	NOT NULL,
	stock			INT				NOT NULL		DEFAULT 0,
	estado			INT				NOT NULL		DEFAULT 1,
	CONSTRAINT chk_libro_isbn CHECK (
		isbn REGEXP '^[0-9]{13}$'
	),
	CONSTRAINT chk_libro_stock 	CHECK (
		stock >= 0
	),
	CONSTRAINT chk_libro_precio CHECK (
		precio > 0
	),
	CONSTRAINT chk_libro_estado CHECK (
		estado IN (0, 1)
	),
	CONSTRAINT fk_libro_categoria FOREIGN KEY
		(id_categoria) REFERENCES categoria(id_categoria)
);

CREATE TABLE cliente(
	id_cliente			INT				AUTO_INCREMENT	PRIMARY KEY,
	documento			VARCHAR(11)		NOT NULL		UNIQUE,
	nombres				VARCHAR(250)	NOT NULL,
	telefono			CHAR(9),
	correo				VARCHAR(250),
	direccion			VARCHAR(250),
	estado				INT				NOT NULL		DEFAULT 1,
	CONSTRAINT chk_cliente_documento	CHECK (
		documento REGEXP '^([0-9]{8}|[0-9]{11})$'
	),
	CONSTRAINT chk_cliente_telefono		CHECK (
		telefono IS NULL OR telefono REGEXP '^[0-9]{9}$'
	),
	CONSTRAINT chk_cliente_estado 		CHECK (
		estado IN (0,1)
	)
);

CREATE TABLE venta(
	id_venta			INT				AUTO_INCREMENT	PRIMARY KEY,
	fecha				DATETIME		NOT NULL		DEFAULT CURRENT_TIMESTAMP,
	id_cliente			INT				NOT NULL,
	id_usuario			INT				NOT NULL,
	total				DECIMAL(10,2)	NOT NULL		DEFAULT 0,
	CONSTRAINT chk_venta_total	CHECK (
		total >= 0
	),
	CONSTRAINT fk_venta_cliente FOREIGN KEY 
		(id_cliente) REFERENCES cliente(id_cliente),
	CONSTRAINT fk_venta_usuario FOREIGN KEY 
		(id_usuario) REFERENCES usuario(id_usuario)
);

CREATE TABLE detalle_venta(
	id_detalle			INT				AUTO_INCREMENT	PRIMARY KEY, 
	id_venta			INT				NOT NULL,
	id_libro			INT				NOT NULL,
	cantidad			INT				NOT NULL, 
	precio_unitario		DECIMAL(8,2)	NOT NULL,
	subtotal			DECIMAL(10,2)	NOT NULL,
	CONSTRAINT chk_detalle_cantidad CHECK (
		cantidad > 0
	),
	CONSTRAINT uq_detalle_venta_libro UNIQUE (
		id_venta, id_libro
	),
	CONSTRAINT fk_detalle_venta FOREIGN KEY 
		(id_venta) REFERENCES venta(id_venta),
	CONSTRAINT fk_detalle_libro FOREIGN KEY
		(id_libro) REFERENCES libro(id_libro)
);
