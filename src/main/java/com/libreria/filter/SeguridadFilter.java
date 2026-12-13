package com.libreria.filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.libreria.model.UsuarioModel;

@WebFilter("/*")
public class SeguridadFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		String ruta = req.getRequestURI().substring(req.getContextPath().length());

		HttpSession sesion = req.getSession(false);
		Object valor = (sesion == null) ? null : sesion.getAttribute("usuarioLogueado");
		UsuarioModel usuario = (valor instanceof UsuarioModel) ? (UsuarioModel) valor : null;

		if (ruta.isEmpty() || ruta.equals("/")) {
			resp.sendRedirect(req.getContextPath()
					+ (usuario != null ? "/vistas/inicio.jsp" : "/login"));
			return;
		}

		boolean publica = ruta.equals("/login")
				|| ruta.equals("/logout")
				|| ruta.equals("/vistas/login.jsp")
				|| ruta.startsWith("/css/");

		if (publica) {
			chain.doFilter(request, response);
			return;
		}

		if (usuario == null) {
			resp.sendRedirect(req.getContextPath() + "/login");
			return;
		}

		boolean rutaAdmin = ruta.equals("/categoria")
				|| ruta.equals("/libro")
				|| ruta.startsWith("/reporte/")
				|| ruta.startsWith("/vistas/categoria/")
				|| ruta.startsWith("/vistas/libro/")
				|| ruta.startsWith("/vistas/reporte/");

		if (rutaAdmin && !"ADMIN".equals(usuario.getRol())) {
			resp.sendRedirect(req.getContextPath() + "/vistas/inicio.jsp?error=permiso");
			return;
		}

		chain.doFilter(request, response);
	}
}
