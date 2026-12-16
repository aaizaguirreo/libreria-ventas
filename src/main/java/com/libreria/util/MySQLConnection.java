package com.libreria.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLConnection {
	
	private static final String URL = "jdbc:mysql://localhost:3306/libreria_db"
			+ "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Lima";
	private static final String USR = "libreria";
	private static final String PSW = "libreria123";
	
	public static Connection getConnection() {
		
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(URL, USR, PSW);
		} catch(ClassNotFoundException e) {
			 e.printStackTrace();
		} catch (Exception e) {
			 e.printStackTrace();
		}
		
		return con;
	}

}
