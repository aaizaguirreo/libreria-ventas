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
import com.libreria.model.LibroMasVendidoModel;

@WebServlet("/reporte/libros-vendidos")
public class ReporteLibrosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String inicioTxt = request.getParameter("inicio");
		String finTxt = request.getParameter("fin");
		String topTxt = request.getParameter("top");

		LocalDate hoy = LocalDate.now();
		LocalDate inicio = hoy.minusDays(29);
		LocalDate fin = hoy;
		int top = 10;

		if (topTxt != null && !topTxt.trim().isEmpty()) {
			try {
				int t = Integer.parseInt(topTxt.trim());
				if (t == 5 || t == 10 || t == 20) {
					top = t;
				}
			} catch (NumberFormatException ignored) {
				top = 10;
			}
		}

		boolean consultar = (inicioTxt != null || finTxt != null);

		if (consultar) {
			if (inicioTxt == null || inicioTxt.trim().isEmpty() || finTxt == null || finTxt.trim().isEmpty()) {
				request.setAttribute("mensaje", "Debe indicar la fecha inicial y la fecha final.");
				request.setAttribute("inicio", inicioTxt);
				request.setAttribute("fin", finTxt);
				request.setAttribute("top", top);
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
				request.setAttribute("top", top);
				mostrar(request, response);
				return;
			}

			if (inicio.isAfter(fin)) {
				request.setAttribute("mensaje", "La fecha inicial no puede ser posterior a la fecha final.");
				request.setAttribute("inicio", inicio.toString());
				request.setAttribute("fin", fin.toString());
				request.setAttribute("top", top);
				mostrar(request, response);
				return;
			}
		}

		ReporteDAO modelo = DAOFactory.getDAOFactory(DAOFactory.MYSQL).getReporteDAO();
		List<LibroMasVendidoModel> data = modelo.librosMasVendidos(inicio, fin, top);

		int totalUnidades = 0;
		double totalMonto = 0;
		for (LibroMasVendidoModel item : data) {
			totalUnidades += item.getUnidadesVendidas();
			totalMonto += item.getMontoTotal();
		}

		request.setAttribute("data", data);
		request.setAttribute("totalUnidades", totalUnidades);
		request.setAttribute("totalMonto", totalMonto);
		request.setAttribute("inicio", inicio.toString());
		request.setAttribute("fin", fin.toString());
		request.setAttribute("top", top);

		mostrar(request, response);
	}

	private void mostrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/vistas/reporte/librosVendidos.jsp").forward(request, response);
	}
}