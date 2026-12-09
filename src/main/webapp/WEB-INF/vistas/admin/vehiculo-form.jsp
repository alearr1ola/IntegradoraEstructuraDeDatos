<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<c:set var="titulo" value="Nuevo vehículo"/>
<c:set var="menu" value="clientes"/>
<%@ include file="/WEB-INF/vistas/comun/encabezado.jspf" %>
<c:url var="urlCliente" value="/admin/clientes/ver"><c:param name="id" value="${cliente.id}"/></c:url>

<div class="encabezado-pagina">
    <div>
        <div class="migas"><a href="${ctx}/admin/clientes">Clientes</a> / <a href="${urlCliente}">${cliente.id}</a> / Nuevo vehículo</div>
        <h1>Registrar vehículo</h1>
        <p class="subtitulo">Se agregará al garaje virtual de <strong><c:out value="${cliente.nombreCompleto}"/></strong> (${cliente.id}).</p>
    </div>
</div>

<form class="tarjeta formulario" method="post" action="${ctx}/admin/vehiculos/nuevo">
    <input type="hidden" name="cliente" value="${cliente.id}">
    <div class="formulario-2">
        <label class="campo">Marca <span class="obligatorio">*</span>
            <input name="marca" value="${fn:escapeXml(param.marca)}" required minlength="2" maxlength="40"
                   data-filtro="marca" title="Solo letras, espacios o guiones (por ejemplo Mercedes-Benz)"
                   placeholder="Ej. Nissan" autocomplete="off">
        </label>
        <label class="campo">Modelo <span class="obligatorio">*</span>
            <input name="modelo" value="${fn:escapeXml(param.modelo)}" required maxlength="40"
                   data-filtro="modelo" title="Letras, números, espacios o guiones (por ejemplo CR-V)"
                   placeholder="Ej. Versa" autocomplete="off">
        </label>
        <label class="campo">Año de fabricación <span class="obligatorio">*</span>
            <input type="number" name="anio" value="${fn:escapeXml(param.anio)}" required min="1950" max="${anioMaximo}" step="1"
                   placeholder="Ej. 2019">
            <span class="ayuda">De 1950 a ${anioMaximo}.</span>
        </label>
        <label class="campo">Tipo de transmisión <span class="obligatorio">*</span>
            <select name="transmision" required>
                <option value="">Selecciona una opción…</option>
                <c:forEach var="transmision" items="${TRANSMISIONES}">
                    <option value="${transmision}" ${param.transmision eq transmision ? 'selected' : ''}>${transmision}</option>
                </c:forEach>
            </select>
        </label>
        <label class="campo">Número de serie (VIN) <span class="obligatorio">*</span>
            <input name="vin" value="${fn:escapeXml(param.vin)}" required minlength="17" maxlength="17"
                   data-filtro="vin" pattern="[A-HJ-NPR-Z0-9]{17}" title="17 letras y números, sin I, O ni Q"
                   class="mono mayusculas" placeholder="17 caracteres" autocomplete="off">
            <span class="ayuda">17 letras y números, sin I, O ni Q. Viene en la tarjeta de circulación.</span>
        </label>
        <label class="campo">Placas <span class="obligatorio">*</span>
            <input name="placas" value="${fn:escapeXml(param.placas)}" required minlength="5" maxlength="10"
                   data-filtro="placas" pattern="[A-Z0-9]+(-[A-Z0-9]+)*"
                   title="De 5 a 8 letras o números; guiones solo entre ellos (por ejemplo PRM-123-A)"
                   class="mono mayusculas" placeholder="Ej. PRM-123-A" autocomplete="off">
            <span class="ayuda">Letras, números y guiones.</span>
        </label>
        <label class="campo">Color <span class="obligatorio">*</span>
            <input name="color" value="${fn:escapeXml(param.color)}" required minlength="3" maxlength="30"
                   data-filtro="color" title="Solo letras y espacios" placeholder="Ej. Gris plata" autocomplete="off">
        </label>
        <label class="campo">Tipo de motor <span class="obligatorio">*</span>
            <input name="tipoMotor" value="${fn:escapeXml(param.tipoMotor)}" required minlength="2" maxlength="60"
                   data-filtro="motor" title="Letras, números, espacios y . , - /"
                   placeholder="Ej. 1.6 L, 4 cilindros, gasolina" autocomplete="off">
        </label>
    </div>
    <div class="acciones">
        <button class="boton boton-primario" type="submit">Guardar vehículo</button>
        <a class="boton" href="${urlCliente}">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/vistas/comun/pie.jspf" %>
