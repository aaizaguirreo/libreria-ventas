package com.libreria.dao;

import com.libreria.model.UsuarioModel;

public interface UsuarioDAO {

	// Valida las credenciales de un usuario
	UsuarioModel validar(String username, String password);
	
}
