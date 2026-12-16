package com.libreria.factory;

import java.sql.Connection;

import com.libreria.util.MySQLConnection;

public class ConexionFactory {

	public static final int MYSQL = 1;
	public static final int SQLSERVER = 2;
	public static final int ORACLE = 3; 
	public static final int POSTGRESQL = 4;
	
	public static Connection getConnection() {
		return getConnection(MYSQL);
	}
	
	public static Connection getConnection(int sgbd) {
		
		switch(sgbd) {
		case MYSQL: return MySQLConnection.getConnection();
		case SQLSERVER: return null; 
		case ORACLE: return null;
		case POSTGRESQL: return null; 
		default: throw new IllegalArgumentException("SGBD desconocido: " + sgbd);
		}
		
	}
	
}
