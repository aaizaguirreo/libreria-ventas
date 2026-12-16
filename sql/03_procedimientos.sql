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