package com.libreria.dao.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.libreria.dao.VentaDAO;
import com.libreria.factory.ConexionFactory;
import com.libreria.model.ClienteVentaModel;
import com.libreria.model.DetalleVentaModel;
import com.libreria.model.LibroVentaModel;

public class MySQLVentaDAO implements VentaDAO {

	@Override
	public ClienteVentaModel buscarClientePorDocumento(String documento) {
		if (documento == null || documento.trim().isEmpty()) {
			return null;
		}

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
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<LibroVentaModel> buscarLibros(String texto) {
		List<LibroVentaModel> lista = new ArrayList<>();

		if (texto == null || texto.trim().isEmpty()) {
			return lista;
		}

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

	@Override
	public int registrarVenta(int idCliente, int idUsuario, List<DetalleVentaModel> items) throws Exception {
		if (items == null || items.isEmpty()) {
			throw new IllegalArgumentException("El carrito está vacío.");
		}

		String sqlInsertVenta = "INSERT INTO venta (id_cliente, id_usuario, total) VALUES (?, ?, 0)";
		String sqlDescontarStock = "UPDATE libro SET stock = stock - ? WHERE id_libro = ? AND stock >= ?";
		String sqlInsertDetalle = "INSERT INTO detalle_venta (id_venta, id_libro, cantidad, precio_unitario, subtotal) VALUES (?, ?, ?, ?, ?)";
		String sqlActualizarTotal = "UPDATE venta SET total = ? WHERE id_venta = ?";

		Connection con = null;
		PreparedStatement psVenta = null;
		PreparedStatement psStock = null;
		PreparedStatement psDetalle = null;
		PreparedStatement psTotal = null;
		ResultSet rsKeys = null;

		try {
			con = ConexionFactory.getConnection();
			con.setAutoCommit(false);

			psVenta = con.prepareStatement(sqlInsertVenta, Statement.RETURN_GENERATED_KEYS);
			psVenta.setInt(1, idCliente);
			psVenta.setInt(2, idUsuario);

			int filasVenta = psVenta.executeUpdate();
			if (filasVenta == 0) {
				throw new SQLException("No se pudo registrar la cabecera de la venta.");
			}

			rsKeys = psVenta.getGeneratedKeys();
			int idVenta;
			if (rsKeys.next()) {
				idVenta = rsKeys.getInt(1);
			} else {
				throw new SQLException("No se pudo obtener el ID de la venta generada.");
			}

			psStock = con.prepareStatement(sqlDescontarStock);
			psDetalle = con.prepareStatement(sqlInsertDetalle);
			double totalVenta = 0.0;

			for (DetalleVentaModel item : items) {
				if (item.getLibro() == null || item.getCantidad() <= 0) {
					throw new IllegalArgumentException("Ítem inválido en el carrito.");
				}

				int idLibro = item.getLibro().getId();
				int cantidad = item.getCantidad();
				double precioUnitario = item.getPrecioUnitario();
				double subtotal = item.getSubtotal();

				psStock.setInt(1, cantidad);
				psStock.setInt(2, idLibro);
				psStock.setInt(3, cantidad);

				int filasStock = psStock.executeUpdate();
				if (filasStock == 0) {
					throw new IllegalStateException("Stock insuficiente para el libro: " + item.getLibro().getTitulo());
				}

				psDetalle.setInt(1, idVenta);
				psDetalle.setInt(2, idLibro);
				psDetalle.setInt(3, cantidad);
				psDetalle.setDouble(4, precioUnitario);
				psDetalle.setDouble(5, subtotal);
				psDetalle.executeUpdate();

				totalVenta += subtotal;
			}

			psTotal = con.prepareStatement(sqlActualizarTotal);
			psTotal.setDouble(1, totalVenta);
			psTotal.setInt(2, idVenta);
			psTotal.executeUpdate();

			con.commit();
			return idVenta;

		} catch (Exception e) {
			if (con != null) {
				try {
					con.rollback();
				} catch (SQLException ex) {
					ex.printStackTrace();
				}
			}
			throw e;
		} finally {
			if (rsKeys != null) {
				try { rsKeys.close(); } catch (SQLException ignored) {}
			}
			if (psVenta != null) {
				try { psVenta.close(); } catch (SQLException ignored) {}
			}
			if (psStock != null) {
				try { psStock.close(); } catch (SQLException ignored) {}
			}
			if (psDetalle != null) {
				try { psDetalle.close(); } catch (SQLException ignored) {}
			}
			if (psTotal != null) {
				try { psTotal.close(); } catch (SQLException ignored) {}
			}
			if (con != null) {
				try {
					con.setAutoCommit(true);
					con.close();
				} catch (SQLException ignored) {}
			}
		}
	}

}