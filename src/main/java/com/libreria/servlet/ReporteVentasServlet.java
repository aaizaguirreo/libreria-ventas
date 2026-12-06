package com.libreria.servlet;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.libreria.dao.ReporteDAO;
import com.libreria.factory.DAOFactory;
import com.libreria.model.VentaModel;

@WebServlet("/reporte/ventas-fechas")
public class ReporteVentasServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String inicioTxt = request.getParameter("inicio");
		String finTxt = request.getParameter("fin");
		LocalDate hoy = LocalDate.now();
		// Para el cálculo de venta de los últimos 30 días
		LocalDate inicio = hoy.minusDays(29);
		LocalDate fin = hoy;
		
		boolean consultar = (inicioTxt != null || finTxt != null);
		
		if(consultar) {
			if (inicioTxt == null || inicioTxt.trim().isEmpty() || finTxt == null || finTxt.trim().isEmpty()) {
				request.setAttribute("mensaje", "Debe indicar la fecha inicial y la fecha final.");
				request.setAttribute("inicio", inicioTxt);
				request.setAttribute("fin", finTxt);
				mostrar(request, response);
				return;
			}

			try {
				inicio = LocalDate.parse(inicioTxt.trim());
				fin = LocalDate.parse(finTxt.trim());
			} catch (DateTimeParseException e) {
				request.setAttribute("mensaje", "Las fechas no tienen un formato válido.");
				request.setAttribute("inicio", inicioTxt);
				request.setAttribute("fin", finTxt);
				mostrar(request, response);
				return;
			}

			if (inicio.isAfter(fin)) {
				request.setAttribute("mensaje", "La fecha inicial no puede ser posterior a la fecha final.");
				request.setAttribute("inicio", inicio.toString());
				request.setAttribute("fin", fin.toString());
				mostrar(request, response);
				return;
			}
		}
		
		ReporteDAO modelo = DAOFactory.getDAOFactory(DAOFactory.MYSQL).getReporteDAO();
		List<VentaModel> data = modelo.ventasPorFechas(inicio, fin);

		double montoTotal = 0;
		for (VentaModel venta : data) { montoTotal += venta.getTotal(); }

		request.setAttribute("data", data);
		request.setAttribute("cantidadVentas", data.size());
		request.setAttribute("montoTotal", montoTotal);
		request.setAttribute("inicio", inicio.toString());
		request.setAttribute("fin", fin.toString());

		mostrar(request, response);
	}     
	
	private void mostrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/vistas/reporte/ventasFechas.jsp").forward(request, response);
	}

}
