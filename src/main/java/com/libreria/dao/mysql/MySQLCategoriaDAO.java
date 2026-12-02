package com.libreria.dao.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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
			
		} catch (Exception e) { e.printStackTrace(); }				
		return filas; 
	}
	
	@Override
	public List<CategoriaModel> listar(){
		List<CategoriaModel> lista = new ArrayList<>();
		String sql = "SELECT id_categoria AS id, nombre, estado FROM categoria ORDER BY nombre";
		
		try(Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			
			while(rs.next()) {
				
				 CategoriaModel categoria = new CategoriaModel();
				 categoria.setId(rs.getInt("id"));
				 categoria.setNombre(rs.getString("nombre"));
				 categoria.setEstado(rs.getInt("estado"));
				 lista.add(categoria);
			}
		} catch (Exception e) { e.printStackTrace(); }	
		return lista;
	}

}
