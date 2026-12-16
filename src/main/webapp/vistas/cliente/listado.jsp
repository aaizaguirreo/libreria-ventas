<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="Mantenimiento de Clientes" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-3">
    <h3 class="mb-0">Mantenimiento de Clientes</h3>
    <a href="${pageContext.request.contextPath}/cliente?accion=nuevo" class="btn btn-primary">+ Nuevo Cliente</a>
</div>

<c:if test="${not empty sessionScope.mensaje}">
    <div class="alert alert-${empty sessionScope.tipoMensaje ? 'info' : sessionScope.tipoMensaje} alert-dismissible fade show" role="alert">
        <c:out value="${sessionScope.mensaje}"/>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Cerrar"></button>
    </div>
    <c:remove var="mensaje" scope="session" />
    <c:remove var="tipoMensaje" scope="session" />
</c:if>

<div class="card shadow-sm border-0">
    <div class="table-responsive">
        <table class="table table-striped table-hover align-middle mb-0">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Documento</th>
                    <th>Nombres / Razón Social</th>
                    <th>Teléfono</th>
                    <th>Correo</th>
                    <th>Dirección</th>
                    <th class="text-end">Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty listaClientes}">
                        <tr>
                            <td colspan="7" class="text-center text-muted py-4">No hay clientes activos registrados.</td>
                        </tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="cli" items="${listaClientes}">
                            <tr>
                                <td>${cli.idCliente}</td>
                                <td><span class="badge bg-secondary"><c:out value="${cli.documento}"/></span></td>
                                <td><c:out value="${cli.nombres}"/></td>
                                <td><c:out value="${cli.telefono}"/></td>
                                <td><c:out value="${cli.correo}"/></td>
                                <td><c:out value="${cli.direccion}"/></td>
                                <td class="text-end">
                                    <a href="${pageContext.request.contextPath}/cliente?accion=editar&amp;id=${cli.idCliente}" class="btn btn-sm btn-warning">Editar</a>
                                    <a href="${pageContext.request.contextPath}/cliente?accion=eliminar&amp;id=${cli.idCliente}"
                                       class="btn btn-sm btn-danger"
                                       onclick="return confirm('¿Desea eliminar este cliente?');">Eliminar</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
