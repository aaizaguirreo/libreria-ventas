package com.libreria.dao;

import java.util.List;

import com.libreria.model.CategoriaModel;
import com.libreria.model.LibroModel;

public interface LibroDAO {
	
	// Devuelve "-1" cuando el nombre es duplicado
	int DUPLICADO = -1;

	int insertar(LibroModel libro);
	
	List<LibroModel> listar();
	
	LibroModel buscarPorId(int idLibro);
	
	int actualizar(LibroModel libro);
	
	int eliminar(int idLibro);
	
	// Buscar en categoría para el "select"
	List<CategoriaModel> listarCategoriasActivas();
	
}
