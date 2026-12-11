package com.libreria.dao;

import java.util.List;
import com.libreria.model.ClienteVentaModel;
import com.libreria.model.LibroVentaModel;
import com.libreria.model.DetalleVentaModel;
public interface VentaDAO {

	ClienteVentaModel buscarClientePorDocumento(String documento);

	List<LibroVentaModel> buscarLibros(String texto);
	int registrarVenta(int idCliente, int idUsuario, List<DetalleVentaModel> items) throws Exception;
	
}
