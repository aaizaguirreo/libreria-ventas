package com.libreria.dao;

import java.util.List;
import com.libreria.model.CategoriaModel;

public interface CategoriaDAO {
	
	int insertar(CategoriaModel categoria);
	
	List<CategoriaModel> listar();

}
