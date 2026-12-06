<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_PE"/>
<c:set var="titulo" value="Consulta de catálogo" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<h3 class="mb-3">Consulta de catálogo</h3>

<form id="formFiltros" class="row g-3 align-items-end mb-4">
	<div class="col-md-5">
		<label for="texto" class="form-label">Buscar por título, autor o ISBN</label>
		<input type="text" id="texto" name="texto" class="form-control"
			placeholder="Ej. García Márquez, Clean Code o ISBN">
	</div>
	<div class="col-md-3">
		<label for="categoria" class="form-label">Categoría</label>
		<select id="categoria" name="categoria" class="form-select">
			<option value="0">Todas</option>
			<c:forEach var="cat" items="${categorias}">
				<option value="${cat.id}"><c:out value="${cat.nombre}"/></option>
			</c:forEach>
		</select>
	</div>
	<div class="col-md-2">
		<div class="form-check mb-2">
			<input class="form-check-input" type="checkbox" id="soloStock" name="soloStock">
			<label class="form-check-label" for="soloStock">Solo con stock</label>
		</div>
	</div>
	<div class="col-md-2 d-grid">
		<button type="button" id="btnLimpiar" class="btn btn-outline-secondary">Limpiar</button>
	</div>
</form>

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
			</tr>
		</thead>
		<tbody id="resultado">
			<jsp:include page="/vistas/consulta/fragmentoCatalogo.jsp"/>
		</tbody>
	</table>
</div>

<script>
$(function () {
	const urlCatalogo = '${pageContext.request.contextPath}/consulta/catalogo';
	let temporizador = null;
	let peticionActiva = null;

	function filtrar() {
		if (peticionActiva) {
			peticionActiva.abort();
		}

		peticionActiva = $.get(urlCatalogo, {
			accion: 'filtrar',
			texto: $('#texto').val(),
			categoria: $('#categoria').val(),
			soloStock: $('#soloStock').is(':checked')
		}).done(function (html) {
			$('#resultado').html(html);
		}).fail(function (jqXHR, textStatus) {
			if (textStatus !== 'abort') {
				$('#resultado').html('<tr><td colspan="7" class="text-center text-danger py-3">Error al consultar el catálogo.</td></tr>');
			}
		});
	}

	$('#texto').on('input', function () {
		clearTimeout(temporizador);
		temporizador = setTimeout(filtrar, 200);
	});

	$('#categoria, #soloStock').on('change', function () {
		filtrar();
	});

	$('#formFiltros').on('submit', function (e) {
		e.preventDefault();
		filtrar();
	});

	$('#btnLimpiar').on('click', function () {
		$('#texto').val('');
		$('#categoria').val('0');
		$('#soloStock').prop('checked', false);
		filtrar();
	});
});
</script>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
