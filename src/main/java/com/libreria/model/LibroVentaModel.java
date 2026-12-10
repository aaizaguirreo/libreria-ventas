package com.libreria.model;

public class LibroVentaModel {
	
	private int id, stock;
	private String isbn, titulo;
	private double precio;

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getIsbn() { return isbn; }
	public void setIsbn(String isbn) { this.isbn = isbn; }

	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }

	public double getPrecio() { return precio; }
	public void setPrecio(double precio) { this.precio = precio; }

	public int getStock() { return stock; }
	public void setStock(int stock) { this.stock = stock; }

}
