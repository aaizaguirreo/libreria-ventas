<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%-- Para dar formato a monedas y fechas: --%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_PE"/>
<c:set var="dataTables" value="true" scope="request"/>
<c:set var="titulo" value="Reporte de ventas por fechas" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<h3>Reporte de ventas por rango de fechas</h3>

<c:if test="${not empty mensaje}">
	<div class="alert alert-danger">${mensaje}</div>
</c:if>

<form method="get" action="${pageContext.request.contextPath}/reporte/ventas-fechas" class="row g-3 mb-4">
	<div class="col-md-4">
		<label for="inicio" class="form-label">Fecha inicial</label>
		<input type="date" id="inicio" name="inicio" class="form-control" required value="<c:out value='${inicio}'/>">
	</div>
	<div class="col-md-4">
		<label for="fin" class="form-label">Fecha final</label>
		<input type="date" id="fin" name="fin" class="form-control" required value="<c:out value='${fin}'/>">
	</div>
	<div class="col-md-4 d-flex align-items-end">
		<button type="submit" class="btn btn-primary">Consultar</button>
		<button type="button" class="btn btn-outline-secondary ms-2" onclick="window.print()">Imprimir</button>
	</div>
</form>

<c:choose>
	<c:when test="${empty data and empty mensaje}">
		<div class="alert alert-info">No hay ventas registradas en el rango seleccionado.</div>
	</c:when>
	<c:when test="${not empty data}">
		<div class="table-responsive">
			<table id="tablaVentas" class="table table-striped table-hover align-middle">
				<thead class="table-dark">
					<tr>
						<th>Venta</th>
						<th>Fecha</th>
						<th>Cliente</th>
						<th>Vendedor</th>
						<th class="text-end">Total</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="f" items="${data}">
						<tr>
							<td data-order="${f.idVenta}">${f.idVenta}</td>
							<td data-order="${f.fecha.time}"><fmt:formatDate value="${f.fecha}" pattern="dd/MM/yyyy HH:mm"/></td>
							<td><c:out value="${f.cliente}"/></td>
							<td><c:out value="${f.vendedor}"/></td>
							<td class="text-end" data-order="${f.total}">S/ <fmt:formatNumber value="${f.total}" pattern="#,##0.00"/></td>
						</tr>
					</c:forEach>
				</tbody>
				<tfoot>
					<tr class="table-secondary fw-bold">
						<td colspan="4">Número de ventas: <span id="cantidadVentas">${cantidadVentas}</span></td>
						<td class="text-end">S/ <span id="montoTotal"><fmt:formatNumber value="${montoTotal}" pattern="#,##0.00"/></span></td>
					</tr>
				</tfoot>
			</table>
		</div>
	</c:when>
</c:choose>
<script src="https://cdn.datatables.net/2.1.8/js/dataTables.min.js"></script>
<script src="https://cdn.datatables.net/2.1.8/js/dataTables.bootstrap5.min.js"></script>
<script>
$(function () {
	const tabla = $('#tablaVentas');
	if (tabla.length === 0) return;

	tabla.DataTable({
		language: { url: 'https://cdn.datatables.net/plug-ins/2.1.8/i18n/es-ES.json' },
		order: [[1, 'asc']],
		pageLength: 10,
		columnDefs: [{ targets: 4, className: 'text-end' }],
		footerCallback: function () {
			const api = this.api();
			let total = 0;

			api.rows({ search: 'applied' }).every(function () {
				const celda = this.node().querySelector('td:nth-child(5)');
				const valor = parseFloat(celda.getAttribute('data-order') || '0');
				if (!isNaN(valor)) total += valor;
			});

			$('#cantidadVentas').text(api.rows({ search: 'applied' }).count());
			$('#montoTotal').text(total.toLocaleString('en-US', {
				minimumFractionDigits: 2,
				maximumFractionDigits: 2
			}));
		}
	});
});
</script>
<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
