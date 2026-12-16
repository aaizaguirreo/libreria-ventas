package com.libreria.factory;

import com.libreria.dao.*;

public abstract class DAOFactory {
	
	public static final int MYSQL = 1;
	public static final int SQLSERVER = 2;
	public static final int ORACLE = 3; 
	public static final int POSTGRESQL = 4;

	public abstract CategoriaDAO getCategoriaDAO();
	public abstract LibroDAO getLibroDAO();
	public abstract ClienteDAO getClienteDAO();
	public abstract UsuarioDAO getUsuarioDAO();
	public abstract VentaDAO getVentaDAO();
	public abstract ReporteDAO getReporteDAO();
	
	public static DAOFactory getDAOFactory (int tipo) {
		
		switch(tipo){
		case MYSQL: return new MySQLDAOFactory();
		case SQLSERVER: return null; 
		case ORACLE: return null;
		case POSTGRESQL: return null; 
		default: throw new IllegalArgumentException("SGBD desconocido: " + tipo);
		}
	}
}
