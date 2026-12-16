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
		case "editar" : editarCategoria(request, response, modelo); break;
		case "eliminar" : eliminarCategoria(request, response, modelo); break; 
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
	
	private void editarCategoria(HttpServletRequest request, HttpServletResponse response, CategoriaDAO modelo) throws ServletException, IOException {
		int id = Integer.parseInt((request.getParameter("id")));
		CategoriaModel categoria = modelo.buscarPorId(id);
		
		if (categoria == null) {
			request.setAttribute("mensaje", "No se encontró la categoría.");
		    listarCategorias(request, response, modelo);
		    return;
		}
		
		request.setAttribute("categoria", categoria);
		mostrarFormulario(request, response);
	}
	
	private void guardarCategoria(HttpServletRequest request, HttpServletResponse response, CategoriaDAO modelo) throws ServletException, IOException {
		String nombre = request.getParameter("nombre");
		int id = Integer.parseInt((request.getParameter("id")));
	
		if (nombre == null || nombre.trim().isEmpty()) {
	        request.setAttribute("mensaje", "El nombre de la categoría es obligatorio.");
	        request.setAttribute("categoria", new CategoriaModel());
	        mostrarFormulario(request, response);
	        return;
	    }

	    if (nombre.trim().length() > 50) {
	        CategoriaModel cat = new CategoriaModel();
	        cat.setId(id);
	        cat.setNombre(nombre.trim());
	        request.setAttribute("mensaje", "El nombre no puede superar los 50 caracteres.");
	        request.setAttribute("categoria", cat);
	        mostrarFormulario(request, response);
	        return;
	    }

	    CategoriaModel categoria = new CategoriaModel();
	    categoria.setId(id);
	    categoria.setNombre(nombre.trim());

	    int filas;
	    if (id == 0) {
	        filas = modelo.insertar(categoria);
	    } else {
	        filas = modelo.actualizar(categoria);
	    }

	    if (filas > 0) {
	        String exito = (id == 0) ? "1" : "2";
	        response.sendRedirect(request.getContextPath()
	                + "/categoria?accion=listar&exito=" + exito);
	    } else if (filas == CategoriaDAO.REACTIVADO) {
	        response.sendRedirect(request.getContextPath()
	                + "/categoria?accion=listar&exito=4");
	    } else if (filas == CategoriaDAO.DUPLICADO) {
	        request.setAttribute("mensaje", "La categoría ya existe.");
	        request.setAttribute("categoria", categoria);
	        mostrarFormulario(request, response);
	    } else {
	        request.setAttribute("mensaje", "No se pudo guardar la categoría.");
	        request.setAttribute("categoria", categoria);
	        mostrarFormulario(request, response);
	    }
	}
	
	private void eliminarCategoria(HttpServletRequest request, HttpServletResponse response, CategoriaDAO modelo) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		
		if (id <= 0) {
			request.setAttribute("mensaje", "No se indicó la categoría a eliminar.");
			listarCategorias(request, response, modelo);
			return;
		}
		
		int filas = modelo.eliminar(id);
		
		if (filas > 0) {
			response.sendRedirect(request.getContextPath() + "/categoria?accion=listar&exito=3");
        } else {
            request.setAttribute("mensaje", "No se pudo eliminar la categoría.");
            listarCategorias(request, response, modelo);
        }
	}

}
