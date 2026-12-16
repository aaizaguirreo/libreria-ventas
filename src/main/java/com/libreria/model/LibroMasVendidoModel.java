package com.libreria.model;

public class LibroMasVendidoModel {
	
    private int idLibro, unidadesVendidas;
    private String titulo;
    private double montoTotal;
    
	public int getIdLibro() { return idLibro; }
	public void setIdLibro(int idLibro) { this.idLibro = idLibro; }
	
	public int getUnidadesVendidas() { return unidadesVendidas; }
	public void setUnidadesVendidas(int unidadesVendidas) { this.unidadesVendidas = unidadesVendidas; }
	
	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }
	
	public double getMontoTotal() { return montoTotal; }
	public void setMontoTotal(double montoTotal) { this.montoTotal = montoTotal; }

}
