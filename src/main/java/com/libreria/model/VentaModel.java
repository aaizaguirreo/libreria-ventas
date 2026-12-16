package com.libreria.model;

import java.util.Date;

public class VentaModel{
	
	private int idVenta;
	private Date fecha;
	private String cliente, vendedor;
	private double total;
	
	public int getIdVenta() { return idVenta; }
	public void setIdVenta(int idVenta) { this.idVenta = idVenta; }
	
	public Date getFecha() { return fecha; }
	public void setFecha(Date fecha) { this.fecha = fecha; }
	
	public String getCliente() { return cliente; }
	public void setCliente(String cliente) { this.cliente = cliente; }
	
	public String getVendedor() { return vendedor; }
	public void setVendedor(String vendedor) { this.vendedor = vendedor; }
	
	public double getTotal() { return total; }
	public void setTotal(double total) { this.total = total; }
	
}
