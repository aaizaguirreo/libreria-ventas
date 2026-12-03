<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang = "es">
	<head>
		<meta charset="UTF-8">
		<title>Lista de categorías</title>
		<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
	</head>
	<body class="container mt-4">
	
		<c:choose>
	        <c:when test="${param.exito == '1'}">
	            <div class="alert alert-success">Categoría registrada correctamente.</div>
	        </c:when>
	        <c:when test="${param.exito == '2'}">
	            <div class="alert alert-success">Categoría actualizada correctamente.</div>
	        </c:when>
	        <c:when test="${param.exito == '3'}">
	            <div class="alert alert-success">Categoría eliminada correctamente.</div>
	        </c:when>
	        <c:when test="${param.exito == '4'}">
			    <div class="alert alert-success">Categoría reactivada correctamente.</div>
			</c:when>
	    </c:choose>
		
		<c:if test="${not empty mensaje}">
			<div class="alert alert-danger">${mensaje}</div>
		</c:if>
	
		<div class="d-flex justify-content-between align-items-center mb-3">
			<h3>Lista de categorías</h3>
			<a href="${pageContext.request.contextPath}/categoria?accion=guardar" class="btn btn-primary">Agregar categoría</a>
		</div>
		
		<c:choose>
			<c:when test="${empty data}">
				<div class="alert alert-info">No hay categorías registradas.</div>
			</c:when>
			<c:otherwise>
				<div class="table-responsive">
					<table class="table table-striped table-hover align-middle">
						<thead class="table-dark">
							<tr>
								<th>Id</th>
								<th>Categoría</th>
								<th>Acciones</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="d" items="${data}">
								<tr>
									<td>${d.id}</td>
									<td><c:out value="${d.nombre}"/></td>
									<td>
										<a href="${pageContext.request.contextPath}/categoria?accion=editar&amp;id=${d.id}" class="btn btn-sm btn-warning">
											Editar
										</a>
                                    	<a href="${pageContext.request.contextPath}/categoria?accion=eliminar&amp;id=${d.id}" class="btn btn-sm btn-danger" onclick="return confirm('¿Eliminar la categoría seleccionada?');">
                                    		Eliminar
                                    	</a>
									</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
			</c:otherwise>
		</c:choose>
		
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>	
	</body>
</html>