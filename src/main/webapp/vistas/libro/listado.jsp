<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_PE"/>
<c:set var="titulo" value="Lista de libros" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<c:choose>
	<c:when test="${param.exito == '1'}">
		<div class="alert alert-success">Libro registrado correctamente.</div>
	</c:when>
	<c:when test="${param.exito == '2'}">
		<div class="alert alert-success">Libro actualizado correctamente.</div>
	</c:when>
	<c:when test="${param.exito == '3'}">
		<div class="alert alert-success">Libro eliminado correctamente.</div>
	</c:when>
</c:choose>

<c:if test="${not empty mensaje}">
	<div class="alert alert-danger">${mensaje}</div>
</c:if>

<div class="d-flex justify-content-between align-items-center mb-3">
	<h3>Lista de libros</h3>
	<a href="${pageContext.request.contextPath}/libro?accion=nuevo"
		class="btn btn-primary">Agregar libro</a>
</div>

<c:choose>
	<c:when test="${empty data}">
		<div class="alert alert-info">No hay libros registrados.</div>
	</c:when>
	<c:otherwise>
		<div class="table-responsive">
			<table class="table table-striped table-hover align-middle">
				<thead class="table-dark">
					<tr>
						<th>ISBN</th>
						<th>Título</th>
						<th>Autor</th>
						<th>Editorial</th>
						<th>Categoría</th>
						<th class="text-end">Precio</th>
						<th class="text-end">Stock</th>
						<th>Acciones</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="l" items="${data}">
						<tr>
							<td>${l.isbn}</td>
							<td><c:out value="${l.titulo}"/></td>
							<td><c:out value="${l.autor}"/></td>
							<td><c:out value="${l.editorial}"/></td>
							<td><c:out value="${l.nombreCategoria}"/></td>
							<td class="text-end">
								S/ <fmt:formatNumber value="${l.precio}" pattern="#,##0.00"/>
							</td>
							<td class="text-end">${l.stock}</td>
							<td>
								<a href="${pageContext.request.contextPath}/libro?accion=editar&amp;id=${l.id}"
									class="btn btn-sm btn-warning">Editar</a>
								<a href="${pageContext.request.contextPath}/libro?accion=eliminar&amp;id=${l.id}"
									class="btn btn-sm btn-danger"
									onclick="return confirm('¿Eliminar el libro seleccionado?');">Eliminar</a>
							</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>