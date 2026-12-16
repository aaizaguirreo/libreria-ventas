package com.libreria.dao.mysql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.libreria.dao.ReporteDAO;
import com.libreria.factory.ConexionFactory;
import com.libreria.model.LibroMasVendidoModel;
import com.libreria.model.VentaModel;

public class MySQLReporteDAO implements ReporteDAO{

	@Override
	public List<VentaModel> ventasPorFechas(LocalDate inicio, LocalDate fin) {

		List<VentaModel> lista = new ArrayList<>();
		String sql = "{CALL sp_reporte_ventas_por_fechas(?, ?)}";
		
		try (Connection con = ConexionFactory.getConnection();
				CallableStatement cs = con.prepareCall(sql)) {
			cs.setDate(1, java.sql.Date.valueOf(inicio));
			cs.setDate(2, java.sql.Date.valueOf(fin));
			
			try (ResultSet rs = cs.executeQuery()) {
				while(rs.next()) {
					VentaModel venta = new VentaModel();
					venta.setIdVenta(rs.getInt("id_venta"));
					venta.setFecha(rs.getTimestamp("fecha"));
					venta.setCliente(rs.getString("cliente"));
					venta.setVendedor(rs.getString("vendedor"));
					venta.setTotal(rs.getDouble("total"));
					lista.add(venta);
				}
			} 
		} catch (Exception e) { e.printStackTrace(); }
		return lista;
	}
	
	@Override
	public List<LibroMasVendidoModel> librosMasVendidos(LocalDate inicio, LocalDate fin, int top) {
	    List<LibroMasVendidoModel> lista = new ArrayList<>();
	    String sql = "{CALL sp_libros_mas_vendidos(?, ?, ?)}";

	    try (Connection con = ConexionFactory.getConnection();
	            CallableStatement cs = con.prepareCall(sql)) {
	        cs.setDate(1, java.sql.Date.valueOf(inicio));
	        cs.setDate(2, java.sql.Date.valueOf(fin));
	        cs.setInt(3, top);

	        try (ResultSet rs = cs.executeQuery()) {
	            while (rs.next()) {
	                LibroMasVendidoModel item = new LibroMasVendidoModel();
	                item.setIdLibro(rs.getInt("id_libro"));
	                item.setTitulo(rs.getString("titulo"));
	                item.setUnidadesVendidas(rs.getInt("unidades_vendidas"));
	                item.setMontoTotal(rs.getDouble("monto_total"));
	                lista.add(item);
	            }
	        }
	    } catch (Exception e) { e.printStackTrace(); }
	    return lista;
	}
	
}
