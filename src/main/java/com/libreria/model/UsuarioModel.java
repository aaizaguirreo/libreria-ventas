package com.libreria.model;

public class UsuarioModel{

	private int id;
	private String username, nombres, rol;
	
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }
	
	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }
	
	public String getNombres() { return nombres; }
	public void setNombres(String nombres) { this.nombres = nombres; }
	
	public String getRol() { return rol; }
	public void setRol(String rol) { this.rol = rol; }
	
}
