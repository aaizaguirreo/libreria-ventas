<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:choose>
	<c:when test="${empty sessionScope.usuarioLogueado}">
		<c:redirect url="/login"/>
	</c:when>
	<c:otherwise>
		<!DOCTYPE html>
		<html lang="es">
			<head>
				<meta charset="UTF-8">
				<title>Librería - Inicio</title>
				<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
			</head>
			<body class="container mt-4">
				<div class="d-flex justify-content-between align-items-center mb-4">
					<h3 class="mb-0">Librería</h3>
					<a href="${pageContext.request.contextPath}/logout" class="btn btn-outline-danger btn-sm">Cerrar sesión</a>
				</div>
			
				<div class="alert alert-success">
					Bienvenido, <strong><c:out value="${sessionScope.usuarioLogueado.nombres}"/></strong>
					(<c:out value="${sessionScope.usuarioLogueado.rol}"/>)
				</div>
			
				<a href="${pageContext.request.contextPath}/categoria" class="btn btn-primary">Ir a categorías</a>
			
				<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
			</body>
		</html>
	</c:otherwise>
</c:choose>