<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_PE"/>
<c:set var="titulo" value="Registrar venta" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<h3 class="mb-3">Registrar venta</h3>

<c:if test="${param.exito == 'agregado'}">
	<div class="alert alert-success">Libro agregado al carrito.</div>
</c:if>
<c:if test="${param.exito == 'eliminado'}">
	<div class="alert alert-success">Libro quitado del carrito.</div>
</c:if>
<c:if test="${param.exito == 'vaciado'}">
	<div class="alert alert-success">Carrito vaciado.</div>
</c:if>
<c:if test="${param.error == 'libro'}">
	<div class="alert alert-danger">El libro no está disponible.</div>
</c:if>
<c:if test="${param.error == 'cantidad'}">
	<div class="alert alert-danger">La cantidad debe ser un número entero mayor o igual a 1.</div>
</c:if>
<c:if test="${param.error == 'stock'}">
	<div class="alert alert-danger">La cantidad supera el stock disponible de ese libro.</div>
</c:if>

<c:if test="${not empty requestScope.exitoVenta}">
	<div class="alert alert-success">
		<c:out value="${requestScope.exitoVenta}"/>
	</div>
</c:if>
<c:if test="${not empty requestScope.errorVenta}">
	<div class="alert alert-danger">
		<c:out value="${requestScope.errorVenta}"/>
	</div>
</c:if>

<div class="card mb-3">
	<div class="card-header">Cliente</div>
	<div class="card-body">
		<div class="row g-2 align-items-end">
			<div class="col-md-6">
				<label for="documento" class="form-label">Documento</label>
				<input type="text" id="documento" class="form-control" maxlength="11"
					inputmode="numeric" placeholder="8 u 11 dígitos" autocomplete="off">
			</div>
			<div class="col-md-3">
				<button type="button" class="btn btn-primary" onclick="buscarCliente()">Buscar cliente</button>
			</div>
		</div>
		<div id="resultadoCliente" class="mt-3">
			<c:if test="${not empty sessionScope.clienteVenta}">
				<div class="alert alert-success mb-0">
					Cliente: <strong><c:out value="${sessionScope.clienteVenta.nombres}"/></strong>
					(<c:out value="${sessionScope.clienteVenta.documento}"/>)
				</div>
			</c:if>
		</div>
	</div>
</div>

<div class="card mb-3">
	<div class="card-header">Libro</div>
	<div class="card-body">
		<div class="row g-2 align-items-end">
			<div class="col-md-6">
				<label for="textoLibro" class="form-label">ISBN o título</label>
				<input type="text" id="textoLibro" class="form-control"
					placeholder="Ej. Clean Code o 9786120000175" autocomplete="off">
			</div>
			<div class="col-md-3">
				<button type="button" class="btn btn-primary" onclick="buscarLibro()">Buscar libro</button>
			</div>
		</div>
		<div id="resultadoLibro" class="mt-3 text-muted">Busque un libro por ISBN o título.</div>
	</div>
</div>

<div class="card mb-3">
	<div class="card-header">Agregar al carrito</div>
	<div class="card-body">
		<form method="post" action="${pageContext.request.contextPath}/venta?accion=agregarItem"
			class="row g-2 align-items-end">
			<input type="hidden" name="isbn" id="isbnLibro">
			<div class="col-md-6">
				<div class="form-label">Libro seleccionado</div>
				<div id="libroElegido" class="form-control-plaintext text-muted">Ninguno</div>
			</div>
			<div class="col-md-3">
				<label for="cantidad" class="form-label">Cantidad</label>
				<input type="number" class="form-control" id="cantidad" name="cantidad"
					min="1" value="1" disabled>
			</div>
			<div class="col-md-3 d-grid">
				<button type="submit" class="btn btn-success" id="btnAgregar" disabled>Agregar</button>
			</div>
		</form>
	</div>
</div>

<div class="card">
	<div class="card-header d-flex justify-content-between align-items-center">
		<span>Carrito</span>
		<c:if test="${not empty sessionScope.carrito}">
			<form method="post" action="${pageContext.request.contextPath}/venta?accion=vaciar" class="m-0">
				<button type="submit" class="btn btn-sm btn-outline-danger">Vaciar carrito</button>
			</form>
		</c:if>
	</div>
	<div class="card-body p-0">
		<c:choose>
			<c:when test="${empty sessionScope.carrito}">
				<div class="alert alert-info m-3 mb-0">El carrito está vacío.</div>
			</c:when>
			<c:otherwise>
				<div class="table-responsive">
					<table class="table table-striped table-hover align-middle mb-0">
						<thead class="table-dark">
							<tr>
								<th>ISBN</th>
								<th>Título</th>
								<th class="text-end">Precio</th>
								<th class="text-end">Cantidad</th>
								<th class="text-end">Subtotal</th>
								<th></th>
							</tr>
						</thead>
						<tbody>
							<c:set var="total" value="0"/>
							<c:forEach var="d" items="${sessionScope.carrito}">
								<c:set var="total" value="${total + d.subtotal}"/>
								<tr>
									<td><c:out value="${d.libro.isbn}"/></td>
									<td><c:out value="${d.libro.titulo}"/></td>
									<td class="text-end">
										S/ <fmt:formatNumber value="${d.precioUnitario}" pattern="#,##0.00"/>
									</td>
									<td class="text-end">${d.cantidad}</td>
									<td class="text-end">
										S/ <fmt:formatNumber value="${d.subtotal}" pattern="#,##0.00"/>
									</td>
									<td class="text-end">
										<form method="post"
											action="${pageContext.request.contextPath}/venta?accion=quitarItem"
											class="m-0">
											<input type="hidden" name="idLibro" value="${d.libro.id}">
											<button type="submit" class="btn btn-sm btn-danger">Quitar</button>
										</form>
									</td>
								</tr>
							</c:forEach>
						</tbody>
						<tfoot>
							<tr>
								<th colspan="4" class="text-end">Total</th>
								<th class="text-end">
									S/ <fmt:formatNumber value="${total}" pattern="#,##0.00"/>
								</th>
								<th></th>
							</tr>
						</tfoot>
					</table>
				</div>
			</c:otherwise>
		</c:choose>
	</div>
</div>

<c:if test="${not empty sessionScope.carrito}">
	<div class="mt-3 d-flex justify-content-end">
		<form id="formRegistrarVenta" method="post" action="${pageContext.request.contextPath}/venta?accion=registrar" class="m-0">
			<button id="btnRegistrarVenta" type="submit" class="btn btn-primary btn-lg">Registrar venta</button>
		</form>
	</div>
</c:if>

<script>
	var urlVenta = "${pageContext.request.contextPath}/venta";

	function buscarCliente() {
		var documento = document.getElementById("documento").value;

		$.get(urlVenta, { accion: "buscarCliente", documento: documento }, function(respuesta) {
			document.getElementById("resultadoCliente").innerHTML = respuesta;
		});
	}

	function buscarLibro() {
		var texto = document.getElementById("textoLibro").value;

		limpiarSeleccion();

		$.get(urlVenta, { accion: "buscarLibro", texto: texto }, function(respuesta) {
			document.getElementById("resultadoLibro").innerHTML = respuesta;
		});
	}

	function limpiarSeleccion() {
		document.getElementById("isbnLibro").value = "";

		var elegido = document.getElementById("libroElegido");
		elegido.textContent = "Ninguno";
		elegido.classList.add("text-muted");

		var cantidad = document.getElementById("cantidad");
		cantidad.value = 1;
		cantidad.disabled = true;

		document.getElementById("btnAgregar").disabled = true;
	}

	function elegirLibro(boton) {
		var isbn = boton.getAttribute("data-isbn");
		var titulo = boton.getAttribute("data-titulo");
		var stock = boton.getAttribute("data-stock");

		document.getElementById("isbnLibro").value = isbn;

		var elegido = document.getElementById("libroElegido");
		elegido.textContent = titulo + " (stock: " + stock + ")";
		elegido.classList.remove("text-muted");

		var cantidad = document.getElementById("cantidad");
		cantidad.value = 1;
		cantidad.max = stock;
		cantidad.disabled = false;

		document.getElementById("btnAgregar").disabled = false;
	}

	var formVenta = document.getElementById("formRegistrarVenta");
	if (formVenta) {
		formVenta.addEventListener("submit", function() {
			var btn = document.getElementById("btnRegistrarVenta");
			if (btn) {
				btn.disabled = true;
				btn.textContent = "Registrando...";
			}
		});
	}
</script>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>