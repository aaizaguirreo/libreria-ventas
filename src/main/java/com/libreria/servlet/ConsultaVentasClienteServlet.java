package com.libreria.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.libreria.dao.ClienteDAO;
import com.libreria.factory.DAOFactory;
import com.libreria.model.ClienteModel;
import com.libreria.model.DetalleResumenModel;
import com.libreria.model.VentaResumenModel;

@WebServlet("/consulta/ventas-cliente")
public class ConsultaVentasClienteServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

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
        DAOFactory fabrica = DAOFactory.getDAOFactory(DAOFactory.MYSQL);
        ClienteDAO clienteDAO = fabrica.getClienteDAO();

        if ("detalle".equals(accion)) {
            int idVenta = parsearEntero(request.getParameter("idVenta"));
            List<DetalleResumenModel> detalles = clienteDAO.listarDetalleVenta(idVenta);

            BigDecimal sumaDetalle = BigDecimal.ZERO;
            for (DetalleResumenModel d : detalles) {
                if (d.getSubtotal() != null) {
                    sumaDetalle = sumaDetalle.add(d.getSubtotal());
                }
            }

            request.setAttribute("idVentaSeleccionada", idVenta);
            request.setAttribute("listaDetalle", detalles);
            request.setAttribute("sumaDetalle", sumaDetalle);
            request.getRequestDispatcher("/vistas/consulta/detalleVentaFragment.jsp").forward(request, response);
            return;
        }

        List<ClienteModel> clientes = clienteDAO.listar();
        request.setAttribute("listaClientes", clientes);

        int idCliente = parsearEntero(request.getParameter("idCliente"));
        if (idCliente > 0) {
            List<VentaResumenModel> ventas = clienteDAO.listarVentas(idCliente);
            request.setAttribute("idClienteSeleccionado", idCliente);
            request.setAttribute("listaVentas", ventas);
            if (ventas.isEmpty()) {
                request.setAttribute("mensaje", "El cliente seleccionado no tiene ventas registradas.");
            }
        }

        request.getRequestDispatcher("/vistas/consulta/ventasCliente.jsp").forward(request, response);
    }

    private int parsearEntero(String valor) {
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
