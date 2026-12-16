<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="lib" uri="http://libreria.com/tags" %>
<fmt:setLocale value="es_PE"/>
<c:set var="titulo" value="Consulta de Ventas por Cliente" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<h3 class="mb-3">Consulta de Ventas por Cliente</h3>

<div class="card shadow-sm border-0 mb-4">
    <div class="card-body">
        <form action="${pageContext.request.contextPath}/consulta/ventas-cliente" method="get" class="row g-3 align-items-end">
            <div class="col-md-8">
                <label for="idCliente" class="form-label">Seleccione un Cliente</label>
                <select id="idCliente" name="idCliente" class="form-select" required onchange="this.form.submit()">
                    <option value="">-- Seleccione un cliente --</option>
                    <c:forEach var="cli" items="${listaClientes}">
                        <option value="${cli.idCliente}" ${cli.idCliente == idClienteSeleccionado ? 'selected' : ''}>
                            <c:out value="${cli.documento} - ${cli.nombres}"/>
                        </option>
                    </c:forEach>
                </select>
            </div>
            <div class="col-md-4">
                <button type="submit" class="btn btn-primary w-100">Consultar Ventas</button>
            </div>
        </form>
    </div>
</div>

<c:if test="${not empty mensaje}">
    <div class="alert alert-warning" role="alert">
        <c:out value="${mensaje}"/>
    </div>
</c:if>

<c:if test="${not empty listaVentas}">
    <div class="row g-4">
        <div class="col-lg-6">
            <div class="card shadow-sm border-0">
                <div class="card-header bg-white py-3">
                    <h4 class="h6 mb-0">Ventas Realizadas (clic en una fila o botón para ver detalle)</h4>
                </div>
                <div class="table-responsive">
                    <table class="table table-hover align-middle mb-0" id="tablaVentas">
                        <thead class="table-dark">
                            <tr>
                                <th>ID Venta</th>
                                <th>Fecha</th>
                                <th class="text-end">Total</th>
                                <th class="text-center">Detalle</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="v" items="${listaVentas}">
                                <tr style="cursor: pointer;" onclick="cargarDetalle(${v.idVenta}, this)">
                                    <td><strong>#${v.idVenta}</strong></td>
                                    <td><fmt:formatDate value="${v.fecha}" pattern="dd/MM/yyyy HH:mm" /></td>
                                    <td class="text-end fw-semibold"><lib:moneda valor="${v.total}" /></td>
                                    <td class="text-center">
                                        <button type="button" class="btn btn-sm btn-outline-primary">Ver libros</button>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

        <div class="col-lg-6">
            <div id="contenedorDetalle">
                <div class="card shadow-sm border-0">
                    <div class="card-body text-center text-muted py-5">
                        Seleccione una venta de la tabla izquierda para visualizar su detalle.
                    </div>
                </div>
            </div>
        </div>
    </div>
</c:if>

<script>
    function cargarDetalle(idVenta, fila) {
        document.querySelectorAll('#tablaVentas tbody tr').forEach(tr => tr.classList.remove('table-primary'));
        if (fila) {
            fila.classList.add('table-primary');
        }

        const contenedor = document.getElementById('contenedorDetalle');
        contenedor.innerHTML = '<div class="card shadow-sm border-0"><div class="card-body text-center py-4">Cargando detalle...</div></div>';

        fetch('${pageContext.request.contextPath}/consulta/ventas-cliente?accion=detalle&idVenta=' + encodeURIComponent(idVenta))
            .then(response => {
                if (!response.ok) {
                    throw new Error('Error al obtener el detalle de la venta');
                }
                return response.text();
            })
            .then(htmlFragment => {
                contenedor.innerHTML = htmlFragment;
            })
            .catch(err => {
                contenedor.innerHTML = '<div class="alert alert-danger">No se pudo cargar el detalle de la venta.</div>';
                console.error(err);
            });
    }
</script>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
