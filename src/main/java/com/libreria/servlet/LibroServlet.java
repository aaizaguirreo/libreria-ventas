package com.libreria.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.libreria.dao.LibroDAO;
import com.libreria.factory.DAOFactory;
import com.libreria.model.LibroModel;


@WebServlet("/libro")
public class LibroServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);
		LibroDAO modelo = fabrica.getLibroDAO();

		String accion = request.getParameter("accion");
		if (accion == null) { accion = "listar"; }

		switch (accion) {
		case "listar":
			listarLibros(request, response, modelo);
			break;
		case "nuevo":
			mostrarFormularioNuevo(request, response, modelo);
			break;
		case "editar":
			editarLibro(request, response, modelo);
			break;
		case "guardar":
			if ("POST".equalsIgnoreCase(request.getMethod())) {
				guardarLibro(request, response, modelo);
			} else { mostrarFormularioNuevo(request, response, modelo); }
			break;
		case "eliminar":
			eliminarLibro(request, response, modelo);
			break;
		default:
			request.setAttribute("mensaje", "Acción no válida: " + accion);
			listarLibros(request, response, modelo);
		}
	}

	private void listarLibros(HttpServletRequest request, HttpServletResponse response, LibroDAO modelo) throws ServletException, IOException {
		request.setAttribute("data", modelo.listar());
		request.getRequestDispatcher("/vistas/libro/listado.jsp").forward(request, response);
	}

	private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response, LibroDAO modelo) throws ServletException, IOException {
		request.setAttribute("categorias", modelo.listarCategoriasActivas());
		request.getRequestDispatcher("/vistas/libro/formulario.jsp").forward(request, response);
	}

	private void editarLibro(HttpServletRequest request, HttpServletResponse response, LibroDAO modelo) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		LibroModel libro = modelo.buscarPorId(id);

		if (libro == null) {
			request.setAttribute("mensaje", "No se encontró el libro.");
			listarLibros(request, response, modelo);
			return;
		}

		request.setAttribute("libro", libro);
		request.setAttribute("categorias", modelo.listarCategoriasActivas());
		request.getRequestDispatcher("/vistas/libro/formulario.jsp").forward(request, response);
	}

	private void guardarLibro(HttpServletRequest request, HttpServletResponse response, LibroDAO modelo) throws ServletException, IOException {

		int id = Integer.parseInt(request.getParameter("id"));
		String isbn = limpiar(request.getParameter("isbn"));
		String titulo = limpiar(request.getParameter("titulo"));
		String autor = limpiar(request.getParameter("autor"));
		String editorial = limpiar(request.getParameter("editorial"));
		String idCategoriaTxt = request.getParameter("idCategoria");
		String precioTxt = limpiar(request.getParameter("precio"));
		String stockTxt = limpiar(request.getParameter("stock"));

		LibroModel libro = new LibroModel();
		libro.setId(id);
		libro.setIsbn(isbn);
		libro.setTitulo(titulo);
		libro.setAutor(autor);
		libro.setEditorial(editorial);

		String error = validar(isbn, titulo, autor, editorial, idCategoriaTxt, precioTxt, stockTxt, libro);

		if (error != null) {
			request.setAttribute("mensaje", error);
			request.setAttribute("libro", libro);
			request.setAttribute("categorias", modelo.listarCategoriasActivas());
			request.getRequestDispatcher("/vistas/libro/formulario.jsp").forward(request, response);
			return;
		}

		int filas;
		if (id == 0) { filas = modelo.insertar(libro); } 
		else { filas = modelo.actualizar(libro); }

		if (filas > 0) {
			String exito = (id == 0) ? "1" : "2";
			response.sendRedirect(request.getContextPath() + "/libro?accion=listar&exito=" + exito);
		} else if (filas == LibroDAO.DUPLICADO) {
			request.setAttribute("mensaje", "El ISBN ya existe.");
			request.setAttribute("libro", libro);
			request.setAttribute("categorias", modelo.listarCategoriasActivas());
			request.getRequestDispatcher("/vistas/libro/formulario.jsp").forward(request, response);
		} else {
			request.setAttribute("mensaje", "No se pudo guardar el libro.");
			request.setAttribute("libro", libro);
			request.setAttribute("categorias", modelo.listarCategoriasActivas());
			request.getRequestDispatcher("/vistas/libro/formulario.jsp").forward(request, response);
		}
	}

	private String validar(String isbn, String titulo, String autor, String editorial, String idCategoriaTxt, String precioTxt, String stockTxt, LibroModel libro) {

		if (isbn.isEmpty()) { return "El ISBN es obligatorio."; }
		if (!isbn.matches("\\d{13}")) { return "El ISBN debe tener exactamente 13 dígitos."; }

		if (titulo.isEmpty()) { return "El título es obligatorio."; }
		if (titulo.length() > 250) { return "El título no puede superar los 250 caracteres."; }

		if (autor.isEmpty()) { return "El autor es obligatorio."; }
		if (autor.length() > 250) { return "El autor no puede superar los 250 caracteres."; }

		if (editorial.length() > 250) { return "La editorial no puede superar los 250 caracteres."; }

		int idCategoria;
		try {
			idCategoria = Integer.parseInt(idCategoriaTxt);
		} catch (Exception e) {
			return "Debe seleccionar una categoría.";
		}
		if (idCategoria <= 0) { return "Debe seleccionar una categoría."; }
		libro.setIdCategoria(idCategoria);

		double precio;
		try {
			precio = Double.parseDouble(precioTxt);
		} catch (Exception e) {
			return "El precio es obligatorio y debe ser numérico.";
		}
		if (precio <= 0) { return "El precio debe ser mayor que 0."; }
		libro.setPrecio(precio);     

		int stock;
		try {
			stock = Integer.parseInt(stockTxt);
		} catch (Exception e) {
			return "El stock es obligatorio y debe ser un número entero.";
		}
		if (stock < 0) { return "El stock no puede ser negativo."; }
		libro.setStock(stock);

		return null;
	}

	private String limpiar(String valor) {
		return (valor == null) ? "" : valor.trim();
	}

	private void eliminarLibro(HttpServletRequest request, HttpServletResponse response, LibroDAO modelo) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));

		if (id <= 0) {
			request.setAttribute("mensaje", "No se indicó el libro a eliminar.");
			listarLibros(request, response, modelo);
			return;
		}

		int filas = modelo.eliminar(id);

		if (filas > 0) {
			response.sendRedirect(request.getContextPath() + "/libro?accion=listar&exito=3");
		} else {
			request.setAttribute("mensaje", "No se pudo eliminar el libro.");
			listarLibros(request, response, modelo);
		}
	}
}
