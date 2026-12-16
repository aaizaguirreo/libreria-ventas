package com.libreria.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.libreria.dao.VentaDAO;
import com.libreria.factory.DAOFactory;
import com.libreria.model.ClienteVentaModel;
import com.libreria.model.DetalleVentaModel;
import com.libreria.model.LibroVentaModel;
import com.libreria.model.UsuarioModel;

@WebServlet("/venta")
public class VentaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String ATTR_REGISTRANDO = "registrandoVentaEnProceso";

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);
		VentaDAO modelo = fabrica.getVentaDAO();

		String accion = request.getParameter("accion");
		if (accion == null) {
			accion = "nueva";
		}

		switch (accion) {
		case "buscarCliente":
			buscarCliente(request, response, modelo);
			break;
		case "buscarLibro":
			buscarLibro(request, response, modelo);
			break;
		case "agregarItem":
			if (esPost(request)) {
				agregarItem(request, response, modelo);
			} else {
				volverANueva(request, response);
			}
			break;
		case "quitarItem":
			if (esPost(request)) {
				quitarItem(request, response);
			} else {
				volverANueva(request, response);
			}
			break;
		case "vaciar":
			if (esPost(request)) {
				vaciar(request, response);
			} else {
				volverANueva(request, response);
			}
			break;
		case "registrar":
			if (esPost(request)) {
				registrar(request, response, modelo);
			} else {
				volverANueva(request, response);
			}
			break;
		case "nueva":
		default:
			nueva(request, response);
			break;
		}
	}

	private void nueva(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		obtenerCarrito(request);
		request.getRequestDispatcher("/vistas/venta/nueva.jsp").forward(request, response);
	}

	private void buscarCliente(HttpServletRequest request, HttpServletResponse response, VentaDAO modelo)
			throws ServletException, IOException {

		String documento = limpiar(request.getParameter("documento"));
		ClienteVentaModel cliente = modelo.buscarClientePorDocumento(documento);

		HttpSession sesion = request.getSession();
		if (cliente != null) {
			sesion.setAttribute("clienteVenta", cliente);
		} else {
			sesion.removeAttribute("clienteVenta");
		}

		request.setAttribute("documentoBuscado", documento);
		request.setAttribute("clienteBuscado", cliente);
		request.getRequestDispatcher("/vistas/venta/fragmentoCliente.jsp").forward(request, response);
	}

	private void buscarLibro(HttpServletRequest request, HttpServletResponse response, VentaDAO modelo)
			throws ServletException, IOException {

		String texto = limpiar(request.getParameter("texto"));

		request.setAttribute("textoBuscado", texto);
		request.setAttribute("librosEncontrados", modelo.buscarLibros(texto));
		request.getRequestDispatcher("/vistas/venta/fragmentoLibro.jsp").forward(request, response);
	}

	private void agregarItem(HttpServletRequest request, HttpServletResponse response, VentaDAO modelo)
			throws IOException {

		List<DetalleVentaModel> carrito = obtenerCarrito(request);
		String isbn = limpiar(request.getParameter("isbn"));
		int cantidad = numero(request.getParameter("cantidad"), 0);

		LibroVentaModel libro = buscarLibroPorIsbn(modelo, isbn);

		if (libro == null) {
			redirigir(request, response, "error=libro");
			return;
		}

		if (cantidad < 1) {
			redirigir(request, response, "error=cantidad");
			return;
		}

		DetalleVentaModel detalle = buscarDetalle(carrito, libro.getId());
		int cantidadActual = (detalle == null) ? 0 : detalle.getCantidad();

		if (cantidadActual + cantidad > libro.getStock()) {
			redirigir(request, response, "error=stock");
			return;
		}

		if (detalle == null) {
			detalle = new DetalleVentaModel();
			detalle.setLibro(libro);
			detalle.setCantidad(cantidad);
			carrito.add(detalle);
		} else {
			detalle.setLibro(libro);
			detalle.setCantidad(cantidadActual + cantidad);
		}

		redirigir(request, response, "exito=agregado");
	}

	private void quitarItem(HttpServletRequest request, HttpServletResponse response) throws IOException {
		List<DetalleVentaModel> carrito = obtenerCarrito(request);
		int idLibro = numero(request.getParameter("idLibro"), 0);

		DetalleVentaModel detalle = buscarDetalle(carrito, idLibro);
		if (detalle != null) {
			carrito.remove(detalle);
		}

		redirigir(request, response, "exito=eliminado");
	}

	private void vaciar(HttpServletRequest request, HttpServletResponse response) throws IOException {
		obtenerCarrito(request).clear();
		redirigir(request, response, "exito=vaciado");
	}

	private void registrar(HttpServletRequest request, HttpServletResponse response, VentaDAO modelo)
			throws ServletException, IOException {

		HttpSession sesion = request.getSession(false);
		ClienteVentaModel cliente = (sesion != null)
				? (ClienteVentaModel) sesion.getAttribute("clienteVenta")
				: null;
		List<DetalleVentaModel> carrito = obtenerCarrito(request);

		if (cliente == null) {
			request.setAttribute("errorVenta", "Debe seleccionar un cliente antes de registrar la venta.");
			request.getRequestDispatcher("/vistas/venta/nueva.jsp").forward(request, response);
			return;
		}

		if (carrito.isEmpty()) {
			request.setAttribute("errorVenta", "El carrito está vacío. Agregue al menos un libro.");
			request.getRequestDispatcher("/vistas/venta/nueva.jsp").forward(request, response);
			return;
		}

		UsuarioModel usuario = (sesion != null)
				? (UsuarioModel) sesion.getAttribute("usuarioLogueado")
				: null;

		if (usuario == null) {
			request.setAttribute("errorVenta", "No se encontró un vendedor en sesión.");
			request.getRequestDispatcher("/vistas/venta/nueva.jsp").forward(request, response);
			return;
		}

		Boolean enProceso = (Boolean) sesion.getAttribute(ATTR_REGISTRANDO);
		if (Boolean.TRUE.equals(enProceso)) {
			request.setAttribute("errorVenta", "Ya se está procesando la venta. Espere un momento.");
			request.getRequestDispatcher("/vistas/venta/nueva.jsp").forward(request, response);
			return;
		}

		sesion.setAttribute(ATTR_REGISTRANDO, Boolean.TRUE);
		try {
			int idVenta = modelo.registrarVenta(cliente.getId(), usuario.getId(), carrito);

			sesion.removeAttribute("carrito");
			sesion.removeAttribute("clienteVenta");

			request.setAttribute("exitoVenta", "Venta registrada correctamente. N° de venta: " + idVenta);
			request.setAttribute("idVentaRegistrada", idVenta);
			request.getRequestDispatcher("/vistas/venta/nueva.jsp").forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("errorVenta",
					"No se pudo registrar la venta. Verifique el stock disponible o vuelva a intentarlo.");
			request.getRequestDispatcher("/vistas/venta/nueva.jsp").forward(request, response);
		} finally {
			sesion.removeAttribute(ATTR_REGISTRANDO);
		}
	}

	private LibroVentaModel buscarLibroPorIsbn(VentaDAO modelo, String isbn) {
		if (isbn.isEmpty()) {
			return null;
		}

		for (LibroVentaModel libro : modelo.buscarLibros(isbn)) {
			if (isbn.equals(libro.getIsbn())) {
				return libro;
			}
		}

		return null;
	}

	private DetalleVentaModel buscarDetalle(List<DetalleVentaModel> carrito, int idLibro) {
		for (DetalleVentaModel detalle : carrito) {
			if (detalle.getLibro() != null && detalle.getLibro().getId() == idLibro) {
				return detalle;
			}
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private List<DetalleVentaModel> obtenerCarrito(HttpServletRequest request) {
		HttpSession sesion = request.getSession();
		List<DetalleVentaModel> carrito = (List<DetalleVentaModel>) sesion.getAttribute("carrito");

		if (carrito == null) {
			carrito = new ArrayList<>();
			sesion.setAttribute("carrito", carrito);
		}

		return carrito;
	}

	private boolean esPost(HttpServletRequest request) {
		return "POST".equalsIgnoreCase(request.getMethod());
	}

	private void volverANueva(HttpServletRequest request, HttpServletResponse response) throws IOException {
		response.sendRedirect(request.getContextPath() + "/venta?accion=nueva");
	}

	private void redirigir(HttpServletRequest request, HttpServletResponse response, String parametro)
			throws IOException {
		response.sendRedirect(request.getContextPath() + "/venta?accion=nueva&" + parametro);
	}

	private String limpiar(String valor) {
		return (valor == null) ? "" : valor.trim();
	}

	private int numero(String valor, int porDefecto) {
		try {
			return Integer.parseInt(limpiar(valor));
		} catch (NumberFormatException e) {
			return porDefecto;
		}
	}
}