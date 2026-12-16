package com.libreria.dao.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.libreria.dao.ClienteDAO;
import com.libreria.factory.ConexionFactory;
import com.libreria.model.ClienteModel;
import com.libreria.model.DetalleResumenModel;
import com.libreria.model.VentaResumenModel;

public class MySQLClienteDAO implements ClienteDAO {

    @Override
    public List<ClienteModel> listar() {
        List<ClienteModel> lista = new ArrayList<>();
        String sql = "SELECT id_cliente, documento, nombres, telefono, correo, direccion, estado "
                   + "FROM cliente WHERE estado = 1 ORDER BY nombres ASC";
        try (Connection cn = ConexionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ClienteModel c = new ClienteModel();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setDocumento(rs.getString("documento"));
                c.setNombres(rs.getString("nombres"));
                c.setTelefono(rs.getString("telefono"));
                c.setCorreo(rs.getString("correo"));
                c.setDireccion(rs.getString("direccion"));
                c.setEstado(rs.getInt("estado"));
                lista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public ClienteModel buscarPorId(int id) {
        ClienteModel c = null;
        String sql = "SELECT id_cliente, documento, nombres, telefono, correo, direccion, estado "
                   + "FROM cliente WHERE id_cliente = ? AND estado = 1";
        try (Connection cn = ConexionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new ClienteModel();
                    c.setIdCliente(rs.getInt("id_cliente"));
                    c.setDocumento(rs.getString("documento"));
                    c.setNombres(rs.getString("nombres"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setCorreo(rs.getString("correo"));
                    c.setDireccion(rs.getString("direccion"));
                    c.setEstado(rs.getInt("estado"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }

    @Override
    public boolean existeDocumento(String documento, int idExcluir) {
        String sql = "SELECT COUNT(*) FROM cliente WHERE documento = ? AND id_cliente <> ?";
        try (Connection cn = ConexionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, documento);
            ps.setInt(2, idExcluir);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean insertar(ClienteModel cliente) {
        String sql = "INSERT INTO cliente (documento, nombres, telefono, correo, direccion, estado) "
                   + "VALUES (?, ?, ?, ?, ?, 1)";
        try (Connection cn = ConexionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cliente.getDocumento());
            ps.setString(2, cliente.getNombres());
            ps.setString(3, cliente.getTelefono().isEmpty() ? null : cliente.getTelefono());
            ps.setString(4, cliente.getCorreo().isEmpty() ? null : cliente.getCorreo());
            ps.setString(5, cliente.getDireccion().isEmpty() ? null : cliente.getDireccion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean actualizar(ClienteModel cliente) {
        String sql = "UPDATE cliente SET documento = ?, nombres = ?, telefono = ?, correo = ?, direccion = ? "
                   + "WHERE id_cliente = ? AND estado = 1";
        try (Connection cn = ConexionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cliente.getDocumento());
            ps.setString(2, cliente.getNombres());
            ps.setString(3, cliente.getTelefono().isEmpty() ? null : cliente.getTelefono());
            ps.setString(4, cliente.getCorreo().isEmpty() ? null : cliente.getCorreo());
            ps.setString(5, cliente.getDireccion().isEmpty() ? null : cliente.getDireccion());
            ps.setInt(6, cliente.getIdCliente());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "UPDATE cliente SET estado = 0 WHERE id_cliente = ?";
        try (Connection cn = ConexionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<VentaResumenModel> listarVentas(int idCliente) {
        List<VentaResumenModel> ventas = new ArrayList<>();
        String sql = "SELECT id_venta, fecha, total "
                   + "FROM venta "
                   + "WHERE id_cliente = ? "
                   + "ORDER BY fecha DESC, id_venta DESC";
        try (Connection cn = ConexionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    VentaResumenModel vr = new VentaResumenModel();
                    vr.setIdVenta(rs.getInt("id_venta"));
                    vr.setFecha(rs.getTimestamp("fecha"));
                    vr.setTotal(rs.getBigDecimal("total"));
                    ventas.add(vr);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ventas;
    }

    @Override
    public List<DetalleResumenModel> listarDetalleVenta(int idVenta) {
        List<DetalleResumenModel> detalles = new ArrayList<>();
        String sql = "SELECT l.titulo, dv.cantidad, dv.precio_unitario, dv.subtotal "
                   + "FROM detalle_venta dv "
                   + "INNER JOIN libro l ON dv.id_libro = l.id_libro "
                   + "WHERE dv.id_venta = ? "
                   + "ORDER BY dv.id_detalle ASC";
        try (Connection cn = ConexionFactory.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idVenta);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetalleResumenModel dr = new DetalleResumenModel();
                    dr.setTitulo(rs.getString("titulo"));
                    dr.setCantidad(rs.getInt("cantidad"));
                    dr.setPrecioUnitario(rs.getBigDecimal("precio_unitario"));
                    dr.setSubtotal(rs.getBigDecimal("subtotal"));
                    detalles.add(dr);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return detalles;
    }

import com.libreria.dao.ClienteDAO;

public class MySQLClienteDAO implements ClienteDAO{

}
