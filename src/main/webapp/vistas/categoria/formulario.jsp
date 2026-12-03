<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="esEdicion" value="${not empty categoria and categoria.id > 0}" />
<!DOCTYPE html>
<html lang = "es">
	<head>
		<meta charset="UTF-8">
		<title>${esEdicion ? 'Editar categoría' : 'Registro de categoría'}</title>
		<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
	</head>
	<body class="container mt-4">
	
		<h3>${esEdicion ? 'Editar categoría' : 'Registro de categoría'}</h3>
		
		<c:if test="${not empty mensaje}">
			<div class="alert alert-danger">${mensaje}</div>
		</c:if>
		
		<form method="post" action="${pageContext.request.contextPath}/categoria">
			<input type="hidden" name="accion" value="guardar">
			<input type="hidden" name="id" value="${esEdicion ? categoria.id : 0}">

			<div class="mb-3">
				<label for="nombre" class="form-label">Categoría:</label>
				<input type="text" id="nombre" name="nombre" class="form-control"
				       maxlength="50" required value="${categoria.nombre}">
			</div>

			<button type="submit" class="btn btn-primary">
           		${esEdicion ? 'Actualizar' : 'Guardar'}
        	</button>
			<a href="${pageContext.request.contextPath}/categoria?accion=listar"
			   class="btn btn-secondary">Cancelar</a>
		</form>
		
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>	
	</body>
</html>