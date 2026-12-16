package com.libreria.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

public class VentaResumenModel implements Serializable {
    private static final long serialVersionUID = 1L;

    private int idVenta;
    private Timestamp fecha;
    private BigDecimal total;

    public VentaResumenModel() {
    }

    public VentaResumenModel(int idVenta, Timestamp fecha, BigDecimal total) {
        this.idVenta = idVenta;
        this.fecha = fecha;
        this.total = total;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
