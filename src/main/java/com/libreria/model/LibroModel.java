package com.libreria.model;

public class LibroModel{

	private int id, idCategoria, stock, estado;
	private String isbn, titulo, autor, editorial, nombreCategoria;
	private double precio;
	
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }
	
	public int getIdCategoria() { return idCategoria; }
	public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }
	
	public int getStock() { return stock; }
	public void setStock(int stock) { this.stock = stock; }
	
	public int getEstado() { return estado; }
	public void setEstado(int estado) { this.estado = estado; }
	
	public String getIsbn() { return isbn; }
	public void setIsbn(String isbn) { this.isbn = isbn; }
	
	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }
	
	public String getAutor() { return autor; }
	public void setAutor(String autor) { this.autor = autor; }
	
	public String getEditorial() { return editorial; }
	public void setEditorial(String editorial) { this.editorial = editorial; }
	
	public String getNombreCategoria() { return nombreCategoria; }
	public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }
	
	public double getPrecio() { return precio; }
	public void setPrecio(double precio) { this.precio = precio; }
	
}
