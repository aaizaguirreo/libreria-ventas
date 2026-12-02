package com.libreria.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.libreria.dao.CategoriaDAO;
import com.libreria.factory.DAOFactory;
import com.libreria.model.CategoriaModel;

@WebServlet("/categoria")
public class CategoriaServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;   
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);
		CategoriaDAO modelo = fabrica.getCategoriaDAO();
	
		String accion = request.getParameter("accion");
		
		if(accion == null) { accion = "listar"; }
		
		switch(accion) {
		case "listar" : listarCategorias(request, response, modelo); break;
		case "guardar" : 
			if("POST".equalsIgnoreCase(request.getMethod())) {
				guardarCategoria(request, response, modelo);
			} else { mostrarFormulario(request, response); }
			break;
		default:
			request.setAttribute("mensaje", "Acción no válida: " + accion);
			listarCategorias(request, response, modelo);
		}
	}
	
	private void listarCategorias(HttpServletRequest request, HttpServletResponse response, CategoriaDAO modelo) throws ServletException, IOException {
		request.setAttribute("data", modelo.listar());
		request.getRequestDispatcher("/vistas/categoria/listado.jsp").forward(request, response);
	}
	
	private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.getRequestDispatcher("/vistas/categoria/formulario.jsp").forward(request, response);
	}
	
	private void guardarCategoria(HttpServletRequest request, HttpServletResponse response, CategoriaDAO modelo) throws ServletException, IOException {
		
		String nombre = request.getParameter("nombre");
		
		if (nombre == null || nombre.trim().isEmpty()) {
	        request.setAttribute("mensaje", "El nombre de la categoría es obligatorio.");
	        mostrarFormulario(request, response);
	        return;
	    }
		
		CategoriaModel categoria = new CategoriaModel();
	    categoria.setNombre(nombre.trim());
	    
	    int filas = modelo.insertar(categoria);
	    
	    if (filas > 0) {
	        response.sendRedirect(request.getContextPath() + "/categoria?accion=listar&exito=1");
	    } else {
	        request.setAttribute("mensaje", "No se pudo registrar. Verifica que el nombre no esté repetido.");
	        mostrarFormulario(request, response);
	    }
	}

}
