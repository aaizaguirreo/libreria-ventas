package com.libreria.dao.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

import com.libreria.dao.LibroDAO;
import com.libreria.factory.ConexionFactory;
import com.libreria.model.CategoriaModel;
import com.libreria.model.LibroModel;

public class MySQLLibroDAO implements LibroDAO{
	
	private static final String SELECT_BASE =
			"SELECT l.id_libro, l.isbn, l.titulo, l.autor, l.editorial, " +
			"l.id_categoria, c.nombre AS nombre_categoria, " +
			"l.precio, l.stock, l.estado " +
			"FROM libro l " +
			"INNER JOIN categoria c ON c.id_categoria = l.id_categoria ";
	
	@Override
	public int insertar(LibroModel libro) {
		int filas = 0;
		String sql = "INSERT INTO libro(isbn, titulo, autor, editorial, id_categoria, precio, stock) "
				+ "VALUES(?, ?, ?, ?, ?, ?, ?)";

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, libro.getIsbn());
			ps.setString(2, libro.getTitulo());
			ps.setString(3, libro.getAutor());
			ps.setString(4, libro.getEditorial());
			ps.setInt(5, libro.getIdCategoria());
			ps.setDouble(6, libro.getPrecio());
			ps.setInt(7, libro.getStock());

			filas = ps.executeUpdate();

		} catch (SQLIntegrityConstraintViolationException e) {
			// 1062 = Entrada duplicada (ISBN debe ser único)
			if (e.getErrorCode() == 1062) { filas = LibroDAO.DUPLICADO; } 
			else { e.printStackTrace(); }
		} catch (Exception e) { e.printStackTrace(); }

		return filas;
	}
	
	@Override
	public List<LibroModel> listar() {
		List<LibroModel> lista = new ArrayList<>();
		String sql = SELECT_BASE + "WHERE l.estado = 1 ORDER BY l.titulo";

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) { lista.add(mapear(rs)); }
		} catch (Exception e) { e.printStackTrace(); }

		return lista;
	}

	@Override
	public LibroModel buscarPorId(int idLibro) {
		LibroModel libro = null;
		String sql = SELECT_BASE + "WHERE l.id_libro = ? AND l.estado = 1";

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, idLibro);

			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					libro = mapear(rs);
				}
			}
		} catch (Exception e) { e.printStackTrace(); }

		return libro;
	}

	@Override
	public int actualizar(LibroModel libro) {
		int filas = 0;
		String sql = "UPDATE libro SET isbn = ?, titulo = ?, autor = ?, editorial = ?, "
				+ "id_categoria = ?, precio = ?, stock = ? "
				+ "WHERE id_libro = ? AND estado = 1";

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, libro.getIsbn());
			ps.setString(2, libro.getTitulo());
			ps.setString(3, libro.getAutor());
			ps.setString(4, libro.getEditorial());
			ps.setInt(5, libro.getIdCategoria());
			ps.setDouble(6, libro.getPrecio());
			ps.setInt(7, libro.getStock());
			ps.setInt(8, libro.getId());

			filas = ps.executeUpdate();

		} catch (SQLIntegrityConstraintViolationException e) {
			if (e.getErrorCode() == 1062) {
				filas = LibroDAO.DUPLICADO;
			} else {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return filas;
	}

	@Override
	public int eliminar(int idLibro) {
		int filas = 0;
		String sql = "UPDATE libro SET estado = 0 WHERE id_libro = ?";

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, idLibro);
			filas = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return filas;
	}

	@Override
	public List<CategoriaModel> listarCategoriasActivas() {
		List<CategoriaModel> lista = new ArrayList<>();
		String sql = "SELECT id_categoria, nombre FROM categoria WHERE estado = 1 ORDER BY nombre";

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				CategoriaModel categoria = new CategoriaModel();
				categoria.setId(rs.getInt("id_categoria"));
				categoria.setNombre(rs.getString("nombre"));
				categoria.setEstado(1);
				lista.add(categoria);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}

	@Override
	public List<LibroModel> buscar(String texto, int idCategoria, boolean soloConStock) {
		List<LibroModel> lista = new ArrayList<>();
		List<Object> parametros = new ArrayList<>();
		StringBuilder sql = new StringBuilder(SELECT_BASE).append("WHERE l.estado = 1 ");

		if (texto != null && !texto.trim().isEmpty()) {
			String patron = "%" + texto.trim() + "%";
			sql.append("AND (l.titulo LIKE ? OR l.autor LIKE ? OR l.isbn LIKE ?) ");
			parametros.add(patron);
			parametros.add(patron);
			parametros.add(patron);
		}
		if (idCategoria > 0) {
			sql.append("AND l.id_categoria = ? ");
			parametros.add(idCategoria);
		}
		if (soloConStock) {
			sql.append("AND l.stock > 0 ");
		}
		sql.append("ORDER BY l.titulo");

		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql.toString())) {

			for (int i = 0; i < parametros.size(); i++) {
				Object valor = parametros.get(i);
				if (valor instanceof Integer) {
					ps.setInt(i + 1, (Integer) valor);
				} else {
					ps.setString(i + 1, (String) valor);
				}
			}

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					lista.add(mapear(rs));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}

	private LibroModel mapear(ResultSet rs) throws SQLException {
		LibroModel libro = new LibroModel();
		libro.setId(rs.getInt("id_libro"));
		libro.setIsbn(rs.getString("isbn"));
		libro.setTitulo(rs.getString("titulo"));
		libro.setAutor(rs.getString("autor"));
		libro.setEditorial(rs.getString("editorial"));
		libro.setIdCategoria(rs.getInt("id_categoria"));
		libro.setNombreCategoria(rs.getString("nombre_categoria"));
		libro.setPrecio(rs.getDouble("precio"));
		libro.setStock(rs.getInt("stock"));
		libro.setEstado(rs.getInt("estado"));
		return libro;
	}

}
