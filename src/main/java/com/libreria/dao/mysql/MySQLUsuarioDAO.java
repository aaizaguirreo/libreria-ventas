package com.libreria.dao.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.libreria.dao.UsuarioDAO;
import com.libreria.factory.ConexionFactory;
import com.libreria.model.UsuarioModel;

public class MySQLUsuarioDAO implements UsuarioDAO{

	@Override
	public UsuarioModel validar(String username, String password) {
		UsuarioModel usuario = null; 
		String sql = "SELECT u.id_usuario AS id, u.username, u.nombres, r.nombre AS rol FROM usuario u "
				+ "INNER JOIN rol r ON r.id_rol = u.id_rol "
				+ "WHERE u.username = ? AND u.password = SHA2(?, 256) AND u.estado = 1";
		
		try(Connection con = ConexionFactory.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, username);
			ps.setString(2, password);
			
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					usuario = new UsuarioModel();
					usuario.setId(rs.getInt("id"));
					usuario.setUsername(rs.getString("username"));
					usuario.setNombres(rs.getString("nombres"));
					usuario.setRol(rs.getString("rol"));
				}
			}
		} catch (Exception e) {e.printStackTrace(); }
		
		return usuario;
	}
	
	
}
