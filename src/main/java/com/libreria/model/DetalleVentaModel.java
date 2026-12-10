package com.libreria.model;

public class DetalleVentaModel {

	private LibroVentaModel libro;
	private int cantidad;

	public LibroVentaModel getLibro() { return libro; }
	public void setLibro(LibroVentaModel libro) { this.libro = libro; }

	public int getCantidad() { return cantidad; }
	public void setCantidad(int cantidad) { this.cantidad = cantidad; }

	public double getPrecioUnitario() {
		if (libro == null) { return 0; }
		return libro.getPrecio();
	}

	public double getSubtotal() { return getPrecioUnitario() * cantidad; }
	
}
