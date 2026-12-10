<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_PE"/>
<c:choose>
	<c:when test="${empty textoBuscado}">
		<div class="alert alert-info mb-0">Escriba un ISBN o parte del título.</div>
	</c:when>
	<c:when test="${empty librosEncontrados}">
		<div class="alert alert-warning mb-0">No se encontraron libros con stock disponible.</div>
	</c:when>
	<c:otherwise>
		<div class="table-responsive">
			<table class="table table-sm table-striped table-hover align-middle mb-0">
				<thead class="table-dark">
					<tr>
						<th>ISBN</th>
						<th>Título</th>
						<th class="text-end">Precio</th>
						<th class="text-end">Stock</th>
						<th></th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="l" items="${librosEncontrados}">
						<tr>
							<td><c:out value="${l.isbn}"/></td>
							<td><c:out value="${l.titulo}"/></td>
							<td class="text-end">
								S/ <fmt:formatNumber value="${l.precio}" pattern="#,##0.00"/>
							</td>
							<td class="text-end">${l.stock}</td>
							<td class="text-end">
								<button type="button" class="btn btn-sm btn-outline-primary"
									onclick="elegirLibro(this)"
									data-isbn="<c:out value='${l.isbn}'/>"
									data-titulo="<c:out value='${l.titulo}'/>"
									data-stock="${l.stock}">Elegir</button>
							</td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</c:otherwise>
</c:choose>