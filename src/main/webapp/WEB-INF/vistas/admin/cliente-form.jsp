<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="titulo" value="${esEdicion ? 'Editar cliente' : 'Nuevo cliente'}"/>
<c:set var="menu" value="clientes"/>
<%@ include file="/WEB-INF/vistas/comun/encabezado.jspf" %>
<c:url var="urlCancelar" value="${esEdicion ? '/admin/clientes/ver' : '/admin/clientes'}">
    <c:if test="${esEdicion}"><c:param name="id" value="${cliente.id}"/></c:if>
</c:url>

<div class="encabezado-pagina">
    <div>
        <div class="migas"><a href="${ctx}/admin/clientes">Clientes</a> / ${esEdicion ? 'Editar' : 'Nuevo'}</div>
        <h1>${esEdicion ? 'Editar datos del cliente' : 'Registrar cliente nuevo'}</h1>
        <p class="subtitulo">
            <c:choose>
                <c:when test="${esEdicion}">ID del cliente: <strong class="mono"><c:out value="${cliente.id}"/></strong> (no cambia).</c:when>
                <c:otherwise>Al guardar, el sistema le asigna automáticamente un ID único (por ejemplo CLI-0005).</c:otherwise>
            </c:choose>
        </p>
    </div>
</div>

<form class="tarjeta formulario" method="post" action="${ctx}/admin/clientes/${esEdicion ? 'editar' : 'nuevo'}">
    <c:if test="${esEdicion}"><input type="hidden" name="id" value="${fn:escapeXml(cliente.id)}"></c:if>
    <div class="formulario-2">
        <label class="campo campo-completo">Nombre completo <span class="obligatorio">*</span>
            <input name="nombreCompleto" value="${fn:escapeXml(cliente.nombreCompleto)}" required minlength="5" maxlength="100"
                   data-filtro="nombre" pattern="[A-Za-zÁÉÍÓÚÜÑáéíóúüñ]+( [A-Za-zÁÉÍÓÚÜÑáéíóúüñ]+)+"
                   title="Solo letras; nombre y al menos un apellido (por ejemplo: Juan Pérez)"
                   placeholder="Nombre(s) y apellidos" autocomplete="off">
            <span class="ayuda">Solo letras. Nombre y al menos un apellido.</span>
        </label>
        <label class="campo campo-completo">Dirección <span class="obligatorio">*</span>
            <input name="direccion" value="${fn:escapeXml(cliente.direccion)}" required minlength="10" maxlength="200"
                   data-filtro="direccion" title="Calle, número y colonia (mínimo 10 caracteres)"
                   placeholder="Calle, número, colonia y municipio" autocomplete="off">
            <span class="ayuda">Letras, números, espacios y . , # - / °</span>
        </label>
        <label class="campo">Código postal <span class="obligatorio">*</span>
            <input name="codigoPostal" value="${fn:escapeXml(cliente.codigoPostal)}" required minlength="5" maxlength="5"
                   data-filtro="digitos" inputmode="numeric" pattern="(0[1-9]|[1-9][0-9])[0-9]{3}"
                   title="5 dígitos, por ejemplo 62000" placeholder="Ej. 62000" autocomplete="off">
            <span class="ayuda">5 dígitos.</span>
        </label>
        <label class="campo">Teléfono celular <span class="obligatorio">*</span>
            <input name="telefonoCelular" value="${fn:escapeXml(fn:replace(cliente.telefonoCelular, ' ', ''))}" required
                   minlength="10" maxlength="10" data-filtro="digitos" inputmode="tel" pattern="[1-9][0-9]{9}"
                   title="10 dígitos, sin espacios y sin empezar con 0" placeholder="10 dígitos" autocomplete="off">
            <span class="ayuda">10 dígitos, solo números.</span>
        </label>
        <label class="campo">Número de contacto para emergencias <span class="obligatorio">*</span>
            <input name="telefonoEmergencia" value="${fn:escapeXml(fn:replace(cliente.telefonoEmergencia, ' ', ''))}" required
                   minlength="10" maxlength="10" data-filtro="digitos" inputmode="tel" pattern="[1-9][0-9]{9}"
                   data-distinto-de="telefonoCelular"
                   title="10 dígitos, sin espacios y sin empezar con 0" placeholder="10 dígitos" autocomplete="off">
            <span class="ayuda">Teléfono secundario para localizar al cliente (distinto a su celular).</span>
        </label>
    </div>
    <div class="acciones">
        <button class="boton boton-primario" type="submit">${esEdicion ? 'Guardar cambios' : 'Registrar cliente'}</button>
        <a class="boton" href="${urlCancelar}">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
