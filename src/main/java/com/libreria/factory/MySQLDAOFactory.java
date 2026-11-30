package com.libreria.factory;

import com.libreria.dao.*;
import com.libreria.dao.mysql.*;

public class MySQLDAOFactory extends DAOFactory{

	@Override
	public CategoriaDAO getCategoriaDAO() {
		return new MySQLCategoriaDAO();
	}
	
	@Override
	public LibroDAO getLibroDAO() {
		return new MySQLLibroDAO();
	}
	
	@Override
	public ClienteDAO getClienteDAO() {
		return new MySQLClienteDAO();
	}
	
	@Override
	public UsuarioDAO getUsuarioDAO() {
		return new MySQLUsuarioDAO();
	}
	
	@Override
	public VentaDAO getVentaDAO() {
		return new MySQLVentaDAO();
	}
	
	@Override
	public ReporteDAO getReporteDAO() {
		return new MySQLReporteDAO();
	}
}
