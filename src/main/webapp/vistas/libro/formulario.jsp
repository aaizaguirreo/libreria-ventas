<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="esEdicion" value="${not empty libro and libro.id > 0}" />
<c:set var="titulo" value="${esEdicion ? 'Editar libro' : 'Registro de libro'}" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<h3>${esEdicion ? 'Editar libro' : 'Registro de libro'}</h3>

<c:if test="${not empty mensaje}">
	<div class="alert alert-danger">${mensaje}</div>
</c:if>

<form method="post" action="${pageContext.request.contextPath}/libro" class="row g-3">
	<input type="hidden" name="accion" value="guardar">
	<input type="hidden" name="id" value="${esEdicion ? libro.id : 0}">

	<div class="col-md-4">
		<label for="isbn" class="form-label">ISBN:</label>
		<input type="text" id="isbn" name="isbn" class="form-control"
			maxlength="13" minlength="13" pattern="[0-9]{13}" inputmode="numeric"
			title="Debe contener exactamente 13 dígitos" required
			value="${libro.isbn}">
	</div>

	<div class="col-md-8">
		<label for="titulo" class="form-label">Título:</label>
		<input type="text" id="titulo" name="titulo" class="form-control"
			maxlength="250" required value="${libro.titulo}">
	</div>

	<div class="col-md-6">
		<label for="autor" class="form-label">Autor:</label>
		<input type="text" id="autor" name="autor" class="form-control"
			maxlength="250" required value="${libro.autor}">
	</div>

	<div class="col-md-6">
		<label for="editorial" class="form-label">Editorial:</label>
		<input type="text" id="editorial" name="editorial" class="form-control"
			maxlength="250" value="${libro.editorial}">
	</div>

	<div class="col-md-4">
		<label for="idCategoria" class="form-label">Categoría:</label>
		<select id="idCategoria" name="idCategoria" class="form-select" required>
			<option value="0">Seleccione una categoría</option>
			<c:forEach var="cat" items="${categorias}">
				<option value="${cat.id}" ${libro.idCategoria == cat.id ? 'selected' : ''}>
					<c:out value="${cat.nombre}"/>
				</option>
			</c:forEach>
		</select>
	</div>

	<div class="col-md-4">
		<label for="precio" class="form-label">Precio (S/):</label>
		<input type="number" id="precio" name="precio" class="form-control"
			min="0.01" step="0.01" required value="${libro.precio}">
	</div>

	<div class="col-md-4">
		<label for="stock" class="form-label">Stock:</label>
		<input type="number" id="stock" name="stock" class="form-control"
			min="0" step="1" required value="${empty libro ? 0 : libro.stock}">
	</div>

	<div class="col-12">
		<button type="submit" class="btn btn-primary">
			${esEdicion ? 'Actualizar' : 'Guardar'}
		</button>
		<a href="${pageContext.request.contextPath}/libro?accion=listar"
			class="btn btn-secondary">Cancelar</a>
	</div>
</form>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>