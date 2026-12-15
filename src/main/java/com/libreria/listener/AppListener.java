package com.libreria.listener;

import java.sql.Connection;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import com.libreria.factory.ConexionFactory;

@WebListener
public class AppListener implements ServletContextListener {

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		try (Connection con = ConexionFactory.getConnection()) {
			if (con != null && !con.isClosed()) { System.out.println("Conexión a la BD correcta"); } 
			else { System.out.println("Error al conectar con la BD"); }
		} catch (Exception e) {
			System.out.println("Error al conectar con la BD: " + e.getMessage());
		}
	}
}