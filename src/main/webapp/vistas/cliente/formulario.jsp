<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="titulo" value="${cliente.idCliente == 0 ? 'Nuevo Cliente' : 'Editar Cliente'}" scope="request"/>
<%@ include file="/WEB-INF/vistas/comun/cabecera.jspf" %>

<style>
    label.error {
        color: #dc3545;
        font-size: 0.875rem;
        margin-top: 0.25rem;
        display: block;
    }
    input.error {
        border-color: #dc3545;
    }
</style>

<div class="row justify-content-center">
    <div class="col-md-8 col-lg-6">
        <div class="card shadow-sm border-0">
            <div class="card-header bg-white py-3">
                <h3 class="h5 mb-0">${cliente.idCliente == 0 ? 'Registrar Nuevo Cliente' : 'Editar Cliente'}</h3>
            </div>
            <div class="card-body p-4">

                <c:if test="${not empty mensaje}">
                    <div class="alert alert-${empty tipoMensaje ? 'danger' : tipoMensaje}" role="alert">
                        <c:out value="${mensaje}"/>
                    </div>
                </c:if>

                <form id="formCliente" action="${pageContext.request.contextPath}/cliente" method="post" novalidate>
                    <input type="hidden" name="accion" value="guardar">
                    <input type="hidden" name="idCliente" value="${cliente.idCliente}">

                    <div class="mb-3">
                        <label for="documento" class="form-label">Documento (DNI 8 dígitos o RUC 11 dígitos) *</label>
                        <input type="text" class="form-control" id="documento" name="documento"
                               value="<c:out value='${cliente.documento}'/>" maxlength="11" placeholder="Ej. 72481930 o 20601234567">
                    </div>

                    <div class="mb-3">
                        <label for="nombres" class="form-label">Nombres / Razón Social *</label>
                        <input type="text" class="form-control" id="nombres" name="nombres"
                               value="<c:out value='${cliente.nombres}'/>" maxlength="250" placeholder="Nombre completo o empresa">
                    </div>

                    <div class="mb-3">
                        <label for="telefono" class="form-label">Teléfono (9 dígitos, opcional)</label>
                        <input type="text" class="form-control" id="telefono" name="telefono"
                               value="<c:out value='${cliente.telefono}'/>" maxlength="9" placeholder="Ej. 987654321">
                    </div>

                    <div class="mb-3">
                        <label for="correo" class="form-label">Correo electrónico</label>
                        <input type="email" class="form-control" id="correo" name="correo"
                               value="<c:out value='${cliente.correo}'/>" maxlength="250" placeholder="cliente@correo.com">
                    </div>

                    <div class="mb-3">
                        <label for="direccion" class="form-label">Dirección</label>
                        <input type="text" class="form-control" id="direccion" name="direccion"
                               value="<c:out value='${cliente.direccion}'/>" maxlength="250" placeholder="Av. Principal 123">
                    </div>

                    <div class="d-flex justify-content-end gap-2 mt-4">
                        <a href="${pageContext.request.contextPath}/cliente?accion=listar" class="btn btn-secondary">Cancelar</a>
                        <button type="submit" class="btn btn-primary">Guardar</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/jquery-validation@1.20.0/dist/jquery.validate.min.js"></script>
<script>
    $(document).ready(function () {
        $.validator.addMethod("dniRuc", function (value, element) {
            return this.optional(element) || /^(\d{8}|\d{11})$/.test(value.trim());
        }, "Ingrese un DNI válido (8 dígitos) o RUC válido (11 dígitos).");

        $.validator.addMethod("telefonoPe", function (value, element) {
            return this.optional(element) || /^\d{9}$/.test(value.trim());
        }, "El teléfono debe tener exactamente 9 dígitos numéricos.");

        $("#formCliente").validate({
            rules: {
                documento: {
                    required: true,
                    digits: true,
                    dniRuc: true
                },
                nombres: {
                    required: true,
                    minlength: 2
                },
                correo: {
                    email: true
                },
                telefono: {
                    digits: true,
                    telefonoPe: true
                }
            },
            messages: {
                documento: {
                    required: "El documento es obligatorio.",
                    digits: "Solo se permiten números."
                },
                nombres: {
                    required: "Los nombres son obligatorios.",
                    minlength: "Ingrese al menos 2 caracteres."
                },
                correo: {
                    email: "Ingrese un correo electrónico válido."
                },
                telefono: {
                    digits: "El teléfono debe contener solo números."
                }
            }
        });
    });
</script>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
