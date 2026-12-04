<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
	<head>
		<meta charset="UTF-8">
		<title>Iniciar sesión</title>
		<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css">
	</head>
	<body class="bg-light">
		<div class="container">
			<div class="row justify-content-center align-items-center min-vh-100">
				<div class="col-md-5 col-lg-4">
					<div class="card shadow-sm">
						<div class="card-body p-4">
							<h3 class="text-center mb-2">Librería</h3>
							<p class="text-center text-muted mb-4">Iniciar sesión</p>
	
							<c:if test="${not empty mensaje}">
								<div class="alert alert-danger">
									<c:out value="${mensaje}"/>
								</div>
							</c:if>
	
							<form method="post" action="${pageContext.request.contextPath}/login">
								<div class="mb-3">
									<label for="username" class="form-label">Usuario</label>
									<input type="text" class="form-control" id="username" name="username"
										value="<c:out value='${username}'/>" autocomplete="username" required autofocus>
								</div>
								<div class="mb-3">
									<label for="password" class="form-label">Contraseña</label>
									<input type="password" class="form-control" id="password" name="password"
										autocomplete="current-password" required>
								</div>
								<button type="submit" class="btn btn-primary w-100">Ingresar</button>
							</form>
						</div>
					</div>
				</div>
			</div>
		</div>
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
	</body>
</html>