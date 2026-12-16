<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="lib" uri="http://libreria.com/tags" %>

<div class="card shadow-sm border-0">
    <div class="card-header bg-primary text-white py-3 d-flex justify-content-between align-items-center">
        <h4 class="h6 mb-0">Detalle de Venta #${idVentaSeleccionada}</h4>
        <span class="badge bg-light text-dark">${listaDetalle.size()} ítem(s)</span>
    </div>
    <div class="table-responsive">
        <table class="table table-striped align-middle mb-0">
            <thead class="table-light">
                <tr>
                    <th>Libro</th>
                    <th class="text-center">Cant.</th>
                    <th class="text-end">P. Unit.</th>
                    <th class="text-end">Subtotal</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty listaDetalle}">
                        <tr>
                            <td colspan="4" class="text-center text-muted py-3">Esta venta no tiene ítems registrados.</td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="d" items="${listaDetalle}">
                            <tr>
                                <td><c:out value="${d.titulo}"/></td>
                                <td class="text-center">${d.cantidad}</td>
                                <td class="text-end"><lib:moneda valor="${d.precioUnitario}" /></td>
                                <td class="text-end fw-semibold"><lib:moneda valor="${d.subtotal}" /></td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
            <c:if test="${not empty listaDetalle}">
                <tfoot class="table-light">
                    <tr>
                        <th colspan="3" class="text-end">Suma del Detalle:</th>
                        <th class="text-end text-primary">
                            <lib:moneda valor="${sumaDetalle}" />
                        </th>
                    </tr>
                </tfoot>
            </c:if>
        </table>
    </div>
</div>
