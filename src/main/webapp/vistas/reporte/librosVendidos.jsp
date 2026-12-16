<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_PE"/>
<c:set var="dataTables" value="true" scope="request"/>
<c:set var="titulo" value="Reporte de libros más vendidos" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<h3>Reporte de libros más vendidos</h3>

<c:if test="${not empty mensaje}">
	<div class="alert alert-danger">${mensaje}</div>
</c:if>

<form method="get" action="${pageContext.request.contextPath}/reporte/libros-vendidos" class="row g-3 mb-4">
	<div class="col-md-3">
		<label for="inicio" class="form-label">Fecha inicial</label>
		<input type="date" id="inicio" name="inicio" class="form-control" required value="<c:out value='${inicio}'/>">
	</div>
	<div class="col-md-3">
		<label for="fin" class="form-label">Fecha final</label>
		<input type="date" id="fin" name="fin" class="form-control" required value="<c:out value='${fin}'/>">
	</div>
	<div class="col-md-2">
		<label for="top" class="form-label">Top</label>
		<select id="top" name="top" class="form-select">
			<option value="5" ${top == 5 ? 'selected' : ''}>5</option>
			<option value="10" ${top == 10 ? 'selected' : ''}>10</option>
			<option value="20" ${top == 20 ? 'selected' : ''}>20</option>
		</select>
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
			<table id="tablaLibrosVendidos" class="table table-striped table-hover align-middle">
				<thead class="table-dark">
					<tr>
						<th>Posición</th>
						<th>Título</th>
						<th class="text-end">Unidades vendidas</th>
						<th class="text-end">Monto</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="item" items="${data}" varStatus="st">
						<tr>
							<td>${st.count}</td>
							<td><c:out value="${item.titulo}"/></td>
							<td class="text-end" data-order="${item.unidadesVendidas}">${item.unidadesVendidas}</td>
							<td class="text-end" data-order="${item.montoTotal}">S/ <fmt:formatNumber value="${item.montoTotal}" pattern="#,##0.00"/></td>
						</tr>
					</c:forEach>
				</tbody>
				<tfoot>
					<tr class="table-secondary fw-bold">
						<td colspan="2">Total del ranking</td>
						<td class="text-end">${totalUnidades}</td>
						<td class="text-end">S/ <fmt:formatNumber value="${totalMonto}" pattern="#,##0.00"/></td>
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
	const tabla = $('#tablaLibrosVendidos');
	if (tabla.length === 0) return;

	tabla.DataTable({
		language: { url: 'https://cdn.datatables.net/plug-ins/2.1.8/i18n/es-ES.json' },
		order: [[2, 'desc']],
		pageLength: 10
	});
});
</script>
<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>