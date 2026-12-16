<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:choose>
	<c:when test="${empty sessionScope.usuarioLogueado}">
		<c:redirect url="/login"/>
	</c:when>
	<c:otherwise>
		<c:set var="titulo" value="Inicio" scope="request"/>
		<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

		<div class="alert alert-success">
			Bienvenido, <strong><c:out value="${sessionScope.usuarioLogueado.nombres}"/></strong>
			(<c:out value="${sessionScope.usuarioLogueado.rol}"/>)
		</div>

		<c:if test="${param.error == 'permiso'}">
			<div class="alert alert-warning">
				No tienes permisos para acceder a esa sección.
			</div>
		</c:if>
		
		<c:if test="${sessionScope.usuarioLogueado.rol == 'ADMIN'}">
			<p class="text-muted">Sesiones activas: <strong>${applicationScope.sesionesActivas}</strong></p>
		</c:if>

		<p class="text-muted">Usa el menú superior para navegar según tu rol.</p>

		<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
	</c:otherwise>
</c:choose>