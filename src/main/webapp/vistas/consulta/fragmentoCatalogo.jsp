<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="es_PE"/>
<c:choose>
	<c:when test="${empty data}">
		<tr>
			<td colspan="7" class="text-center text-muted py-3">No se encontraron libros</td>
		</tr>
	</c:when>
	<c:otherwise>
		<c:forEach var="l" items="${data}">
			<tr>
				<td><c:out value="${l.isbn}"/></td>
				<td><c:out value="${l.titulo}"/></td>
				<td><c:out value="${l.autor}"/></td>
				<td><c:out value="${l.editorial}"/></td>
				<td><c:out value="${l.nombreCategoria}"/></td>
				<td class="text-end">
					S/ <fmt:formatNumber value="${l.precio}" pattern="#,##0.00"/>
				</td>
				<td class="text-end">
					<span class="badge ${l.stock > 0 ? 'bg-success' : 'bg-secondary'}">${l.stock}</span>
				</td>
			</tr>
		</c:forEach>
	</c:otherwise>
</c:choose>
