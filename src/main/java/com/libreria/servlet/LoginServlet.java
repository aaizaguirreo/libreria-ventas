package com.libreria.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.libreria.dao.UsuarioDAO;
import com.libreria.factory.DAOFactory;
import com.libreria.model.UsuarioModel;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.getRequestDispatcher("/vistas/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.setCharacterEncoding("UTF-8");
    	
    	String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		if (username != null) { username = username.trim(); }
		if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
			request.setAttribute("mensaje", "Usuario y contraseña son obligatorios.");
			request.setAttribute("username", username);
			request.getRequestDispatcher("/vistas/login.jsp").forward(request, response);
			return;
		}
		
		DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);
		UsuarioDAO modelo = fabrica.getUsuarioDAO();
		UsuarioModel usuario = modelo.validar(username, password);
		
		if (usuario != null) {
			HttpSession sesion = request.getSession();
			sesion.setAttribute("usuarioLogueado", usuario);
			response.sendRedirect(request.getContextPath() + "/vistas/inicio.jsp");
		} else {
			request.setAttribute("mensaje", "Usuario o contraseña incorrectos.");
			request.setAttribute("username", username);
			request.getRequestDispatcher("/vistas/login.jsp").forward(request, response);
		}

    }
}
