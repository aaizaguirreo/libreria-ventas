package com.libreria.dao;

import java.util.List;
import com.libreria.model.ClienteVentaModel;
import com.libreria.model.LibroVentaModel;

public interface VentaDAO {

	ClienteVentaModel buscarClientePorDocumento(String documento);

	List<LibroVentaModel> buscarLibros(String texto);
	
}
