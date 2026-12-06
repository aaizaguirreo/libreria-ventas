package com.libreria.dao;

import java.time.LocalDate;
import java.util.List;
import com.libreria.model.VentaModel;

public interface ReporteDAO {

	List<VentaModel> ventasPorFechas(LocalDate inicio, LocalDate fin);
	
}
