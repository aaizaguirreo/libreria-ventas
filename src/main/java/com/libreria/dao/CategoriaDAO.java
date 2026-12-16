package com.libreria.dao;

import java.util.List;
import com.libreria.model.CategoriaModel;

public interface CategoriaDAO {
	
	// Devuelve "-1" cuando el nombre es duplicado
	int DUPLICADO = -1;
	
	// Devuelve "-2" cuando el nombre estaba inactivo y se reactivó
	int REACTIVADO = -2;
	
	int insertar(CategoriaModel categoria);
	
	List<CategoriaModel> listar();
	
	CategoriaModel buscarPorId(int idCategoria);
	
	int actualizar(CategoriaModel categoria);
	
	int eliminar(int idCategoria);
	
	CategoriaModel buscarPorNombre(String nombre);

}
