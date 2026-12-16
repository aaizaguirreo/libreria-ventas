package com.libreria.dao;

import java.util.List;

import com.libreria.model.ClienteModel;
import com.libreria.model.DetalleResumenModel;
import com.libreria.model.VentaResumenModel;

public interface ClienteDAO {
    List<ClienteModel> listar();
    ClienteModel buscarPorId(int id);
    boolean existeDocumento(String documento, int idExcluir);
    boolean insertar(ClienteModel cliente);
    boolean actualizar(ClienteModel cliente);
    boolean eliminar(int id);

    // Consulta de ventas por cliente
    List<VentaResumenModel> listarVentas(int idCliente);
    List<DetalleResumenModel> listarDetalleVenta(int idVenta);

public interface ClienteDAO {

}
