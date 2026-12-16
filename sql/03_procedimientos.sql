USE libreria_db;

----------------------------------------------
--------- REPORTE VENTAS POR FECHAS ----------
----------------------------------------------
DROP PROCEDURE IF EXISTS sp_reporte_ventas_por_fechas;
DELIMITER $$
CREATE PROCEDURE sp_reporte_ventas_por_fechas(IN p_inicio DATE, IN p_fin DATE)
BEGIN
	SELECT 	v.id_venta 	AS 	id_venta, 
			v.fecha		AS 	fecha,
			c.nombres	AS 	cliente,
			u.nombres	AS 	vendedor, 
			v.total		AS total
	FROM venta v
	INNER JOIN cliente c ON v.id_cliente = c.id_cliente
	INNER JOIN usuario u ON v.id_usuario = u.id_usuario
	WHERE 	v.fecha >=	p_inicio AND
			v.fecha <	DATE_ADD(p_fin, INTERVAL 1 DAY) 
	ORDER BY v.fecha ASC, v.id_venta ASC;
END$$
DELIMITER ;

----------------------------------------------
-------- REPORTE LIBROS MÁS VENDIDOS ---------
----------------------------------------------
DROP PROCEDURE IF EXISTS sp_libros_mas_vendidos;
DELIMITER $$
CREATE PROCEDURE sp_libros_mas_vendidos(
	IN p_inicio DATE,
	IN p_fin DATE,
	IN p_top INT
)
BEGIN
	SELECT
		l.id_libro            AS id_libro,
		l.titulo              AS titulo,
		SUM(dv.cantidad)      AS unidades_vendidas,
		SUM(dv.subtotal)      AS monto_total
	FROM detalle_venta dv
	INNER JOIN venta v  ON v.id_venta  = dv.id_venta
	INNER JOIN libro l  ON l.id_libro = dv.id_libro
	WHERE v.fecha >= p_inicio
	  AND v.fecha <  DATE_ADD(p_fin, INTERVAL 1 DAY)
	GROUP BY l.id_libro, l.titulo
	ORDER BY unidades_vendidas DESC, monto_total DESC, l.titulo ASC
	LIMIT p_top;
END$$
DELIMITER ;