package com.libreria.dao.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.libreria.dao.VentaDAO;
import com.libreria.factory.ConexionFactory;
import com.libreria.model.ClienteVentaModel;
import com.libreria.model.LibroVentaModel;

public class MySQLVentaDAO implements VentaDAO{
	
	@Override
	public ClienteVentaModel buscarClientePorDocumento(String documento) {
		if (documento == null || documento.trim().isEmpty()) { return null; }

		String sql = "SELECT id_cliente, documento, nombres FROM cliente WHERE documento = ? AND estado = 1";

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, documento.trim());

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					ClienteVentaModel cliente = new ClienteVentaModel();
					cliente.setId(rs.getInt("id_cliente"));
					cliente.setDocumento(rs.getString("documento"));
					cliente.setNombres(rs.getString("nombres"));
					return cliente;
				}
			}
		} catch (Exception e) { e.printStackTrace(); }
		return null;
	}

	@Override
	public List<LibroVentaModel> buscarLibros(String texto) {
		List<LibroVentaModel> lista = new ArrayList<>();

		if (texto == null || texto.trim().isEmpty()) { return lista; }

		String sql = "SELECT id_libro, isbn, titulo, precio, stock FROM libro "
				+ "WHERE estado = 1 AND stock > 0 AND (isbn LIKE ? OR titulo LIKE ?) "
				+ "ORDER BY titulo";
		String patron = "%" + texto.trim() + "%";

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, patron);
			ps.setString(2, patron);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					LibroVentaModel libro = new LibroVentaModel();
					libro.setId(rs.getInt("id_libro"));
					libro.setIsbn(rs.getString("isbn"));
					libro.setTitulo(rs.getString("titulo"));
					libro.setPrecio(rs.getDouble("precio"));
					libro.setStock(rs.getInt("stock"));
					lista.add(libro);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}

}
