package com.libreria.servlet;

import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.libreria.dao.ClienteDAO;
import com.libreria.factory.DAOFactory;
import com.libreria.model.ClienteModel;

@WebServlet("/cliente")
public class ClienteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesar(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        procesar(request, response);
    }

    private void procesar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");
        if (accion == null || accion.trim().isEmpty()) {
            accion = "listar";
        }

        DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);
        ClienteDAO clienteDAO = fabrica.getClienteDAO();

        switch (accion) {
            case "nuevo":
                request.setAttribute("cliente", new ClienteModel());
                request.getRequestDispatcher("/vistas/cliente/formulario.jsp").forward(request, response);
                break;

            case "editar":
                int idEditar = parsearEntero(request.getParameter("id"));
                ClienteModel clienteEditar = clienteDAO.buscarPorId(idEditar);
                if (clienteEditar == null) {
                    ponerMensajeFlash(request, "danger", "El cliente solicitado no existe o está inactivo.");
                    response.sendRedirect(request.getContextPath() + "/cliente?accion=listar");
                    return;
                }
                request.setAttribute("cliente", clienteEditar);
                request.getRequestDispatcher("/vistas/cliente/formulario.jsp").forward(request, response);
                break;

            case "guardar":
                if ("POST".equalsIgnoreCase(request.getMethod())) {
                    guardar(request, response, clienteDAO);
                } else {
                    response.sendRedirect(request.getContextPath() + "/cliente?accion=listar");
                }
                break;

            case "eliminar":
                int idEliminar = parsearEntero(request.getParameter("id"));
                if (clienteDAO.eliminar(idEliminar)) {
                    ponerMensajeFlash(request, "success", "Cliente eliminado correctamente.");
                } else {
                    ponerMensajeFlash(request, "danger", "No se pudo eliminar el cliente.");
                }
                response.sendRedirect(request.getContextPath() + "/cliente?accion=listar");
                break;

            case "listar":
            default:
                List<ClienteModel> lista = clienteDAO.listar();
                request.setAttribute("listaClientes", lista);
                request.getRequestDispatcher("/vistas/cliente/listado.jsp").forward(request, response);
                break;
        }
    }

    private void guardar(HttpServletRequest request, HttpServletResponse response, ClienteDAO clienteDAO)
            throws ServletException, IOException {
        int idCliente = parsearEntero(request.getParameter("idCliente"));
        String documento = limpiar(request.getParameter("documento"));
        String nombres = limpiar(request.getParameter("nombres"));
        String telefono = limpiar(request.getParameter("telefono"));
        String correo = limpiar(request.getParameter("correo"));
        String direccion = limpiar(request.getParameter("direccion"));

        ClienteModel c = new ClienteModel(idCliente, documento, nombres, telefono, correo, direccion, 1);

        String error = validarCliente(c, clienteDAO);
        if (error != null) {
            request.setAttribute("mensaje", error);
            request.setAttribute("tipoMensaje", "danger");
            request.setAttribute("cliente", c);
            request.getRequestDispatcher("/vistas/cliente/formulario.jsp").forward(request, response);
            return;
        }

        boolean ok;
        if (idCliente == 0) {
            ok = clienteDAO.insertar(c);
            if (ok) {
                ponerMensajeFlash(request, "success", "Cliente registrado correctamente.");
            } else {
                ponerMensajeFlash(request, "danger", "Error al registrar el cliente.");
            }
        } else {
            ok = clienteDAO.actualizar(c);
            if (ok) {
                ponerMensajeFlash(request, "success", "Cliente actualizado correctamente.");
            } else {
                ponerMensajeFlash(request, "danger", "Error al actualizar el cliente.");
            }
        }

        response.sendRedirect(request.getContextPath() + "/cliente?accion=listar");
    }

    private String validarCliente(ClienteModel c, ClienteDAO clienteDAO) {
        if (c.getDocumento().isEmpty()) {
            return "El documento (DNI o RUC) es obligatorio.";
        }
        if (!c.getDocumento().matches("^(\\d{8}|\\d{11})$")) {
            return "El documento debe ser numérico y tener 8 dígitos (DNI) u 11 dígitos (RUC).";
        }
        if (clienteDAO.existeDocumento(c.getDocumento(), c.getIdCliente())) {
            return "Ya existe un cliente registrado con el documento " + c.getDocumento() + ".";
        }
        if (c.getNombres().isEmpty()) {
            return "El campo nombres o razón social es obligatorio.";
        }
        if (!c.getCorreo().isEmpty() && !EMAIL_PATTERN.matcher(c.getCorreo()).matches()) {
            return "El formato del correo electrónico no es válido.";
        }
        if (!c.getTelefono().isEmpty() && !c.getTelefono().matches("^\\d{9}$")) {
            return "El teléfono debe contener exactamente 9 dígitos numéricos.";
        }
        return null;
    }

    private void ponerMensajeFlash(HttpServletRequest request, String tipo, String texto) {
        HttpSession session = request.getSession();
        session.setAttribute("mensaje", texto);
        session.setAttribute("tipoMensaje", tipo);
    }

    private int parsearEntero(String val) {
        try {
            return Integer.parseInt(val);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String limpiar(String val) {
        return val == null ? "" : val.trim();
    }
}
