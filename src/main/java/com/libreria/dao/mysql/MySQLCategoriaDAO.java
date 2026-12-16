package com.libreria.dao.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import com.libreria.dao.CategoriaDAO;
import com.libreria.factory.ConexionFactory;
import com.libreria.model.CategoriaModel;

public class MySQLCategoriaDAO implements CategoriaDAO{
	
	@Override
	public int insertar(CategoriaModel categoria) {
		int filas = 0;
		String sql = "INSERT INTO categoria(nombre) VALUES(?)";
		
		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			
			ps.setString(1, categoria.getNombre());
			filas = ps.executeUpdate();
			
		} catch (SQLIntegrityConstraintViolationException e) {
			CategoriaModel existente = buscarPorNombre(categoria.getNombre());
			
			if (existente != null && existente.getEstado() == 0) {
		        String sqlActivar = "UPDATE categoria SET estado = 1 WHERE id_categoria = ?";
		        try (Connection con = ConexionFactory.getConnection();
		             PreparedStatement ps = con.prepareStatement(sqlActivar)) {
		            ps.setInt(1, existente.getId());
		            filas = ps.executeUpdate();
		        } catch (Exception e2) { e2.printStackTrace(); }
		        
		        return filas > 0 ? CategoriaDAO.REACTIVADO : 0;
		    }

		    filas = CategoriaDAO.DUPLICADO;
		} catch (Exception e) { e.printStackTrace(); }	
		
		return filas; 
	}
	
	@Override
	public List<CategoriaModel> listar(){
		List<CategoriaModel> lista = new ArrayList<>();
		String sql = "SELECT id_categoria AS id, nombre, estado FROM categoria WHERE estado = 1 ORDER BY nombre";
		
		try(Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			
			while(rs.next()) { lista.add(mapear(rs)); }
		} catch (Exception e) { e.printStackTrace(); }	
		
		return lista;
	}
	
	@Override
	public CategoriaModel buscarPorId(int idCategoria) {
		CategoriaModel categoria = null; 
		String sql = "SELECT id_categoria AS id, nombre, estado FROM categoria WHERE id_categoria = ? AND estado = 1";
		
		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idCategoria);
			
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					categoria = mapear(rs);
				}
			}
		} catch (Exception e) { e.printStackTrace(); }
		
		return categoria;
	}
	
	@Override
	public int actualizar(CategoriaModel categoria) {
		int filas = 0; 
		String sql = "UPDATE categoria SET nombre = ? WHERE id_categoria = ?";
		
		try(Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, categoria.getNombre());
			ps.setInt(2, categoria.getId());
			filas = ps.executeUpdate();
		} catch (SQLIntegrityConstraintViolationException e) {
			filas = CategoriaDAO.DUPLICADO;
		} catch (Exception e) { e.printStackTrace(); }	
		
		return filas; 
	}
	
	@Override
	public int eliminar(int idCategoria) {
		int filas = 0;
		String sql = "UPDATE categoria SET estado = 0 WHERE id_categoria = ?";
		
		try (Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, idCategoria);
			filas = ps.executeUpdate();
		} catch (Exception e) { e.printStackTrace(); }
		
		return filas;
	}
	
	@Override
	public CategoriaModel buscarPorNombre(String nombre) {
	    CategoriaModel categoria = null;
	    String sql = "SELECT id_categoria AS id, nombre, estado FROM categoria WHERE nombre = ?";

	    try (Connection con = ConexionFactory.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, nombre);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                categoria = mapear(rs);
	            }
	        }
	    } catch (Exception e) { e.printStackTrace(); }
	    return categoria;
	}
	
	private CategoriaModel mapear(ResultSet rs) throws SQLException {
		CategoriaModel categoria = new CategoriaModel();
		categoria.setId(rs.getInt("id"));
		categoria.setNombre(rs.getString("nombre"));
		categoria.setEstado(rs.getInt("estado"));
		
		return categoria;
	} 

}
