package com.libreria.dao;

import java.time.LocalDate;
import java.util.List;


import com.libreria.model.LibroMasVendidoModel;
import com.libreria.model.VentaModel;

public interface ReporteDAO {

	List<VentaModel> ventasPorFechas(LocalDate inicio, LocalDate fin);
	
	List<LibroMasVendidoModel> librosMasVendidos(LocalDate inicio, LocalDate fin, int top);

}
