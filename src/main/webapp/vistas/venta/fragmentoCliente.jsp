<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:choose>
	<c:when test="${empty documentoBuscado}">
		<div class="alert alert-info mb-0">Ingrese el documento del cliente.</div>
	</c:when>
	<c:when test="${empty clienteBuscado}">
		<div class="alert alert-warning mb-0">No se encontró un cliente activo con ese documento.</div>
	</c:when>
	<c:otherwise>
		<div class="alert alert-success mb-0">
			Cliente: <strong><c:out value="${clienteBuscado.nombres}"/></strong>
			(<c:out value="${clienteBuscado.documento}"/>)
		</div>
	</c:otherwise>
</c:choose>