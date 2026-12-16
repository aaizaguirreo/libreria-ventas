package com.libreria.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.libreria.dao.LibroDAO;
import com.libreria.factory.DAOFactory;

@WebServlet("/consulta/catalogo")
public class ConsultaCatalogoServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		String accion = request.getParameter("accion");
		if (accion == null || accion.trim().isEmpty()) {
			accion = "ver";
		}

		LibroDAO modelo = DAOFactory.getDAOFactory(DAOFactory.MYSQL).getLibroDAO();

		if ("filtrar".equals(accion)) {
			String texto = request.getParameter("texto");
			int idCategoria = parsearEntero(request.getParameter("categoria"), 0);
			String soloStockParam = request.getParameter("soloStock");
			boolean soloConStock = "true".equalsIgnoreCase(soloStockParam)
					|| "1".equals(soloStockParam)
					|| "on".equalsIgnoreCase(soloStockParam);

			request.setAttribute("data", modelo.buscar(texto, idCategoria, soloConStock));
			request.getRequestDispatcher("/vistas/consulta/fragmentoCatalogo.jsp").forward(request, response);
		} else {
			request.setAttribute("categorias", modelo.listarCategoriasActivas());
			request.setAttribute("data", modelo.buscar("", 0, false));
			request.getRequestDispatcher("/vistas/consulta/catalogo.jsp").forward(request, response);
		}
	}

	private int parsearEntero(String valor, int defecto) {
		if (valor == null || valor.trim().isEmpty()) {
			return defecto;
		}
		try {
			return Integer.parseInt(valor.trim());
		} catch (NumberFormatException e) {
			return defecto;
		}
	}

}
