<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Actualizar Persona</title>
</head>
<body>
    <h1>Gestión de Usuarios - Actualizar</h1>

    <c:if test="${not empty error}">
        <p role="alert"><c:out value="${error}"/></p>
    </c:if>

    <c:if test="${not empty persona}">
        <form method="POST" action="ActualizarPersona">
            <label for="id">Id</label>
            <input type="text" id="id" name="id" value="${persona.id}" readonly>
            <br><br>

            <label for="cedula">Cédula</label>
            <input type="text" id="cedula" name="cedula"
                value="<c:out value='${persona.cedula}'/>"
                required maxlength="10" pattern="[0-9]{10}"
                title="Ingrese exactamente 10 dígitos numéricos">
            <br><br>

            <label for="nombre">Nombre</label>
            <input type="text" id="nombre" name="nombre"
                value="<c:out value='${persona.nombre}'/>"
                required maxlength="100" pattern="[A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+"
                title="Ingrese una palabra con la primera letra en mayúscula, por ejemplo Juan">
            <br><br>

            <label for="apellido">Apellido</label>
            <input type="text" id="apellido" name="apellido"
                value="<c:out value='${persona.apellido}'/>"
                required maxlength="100" pattern="[A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+"
                title="Ingrese una palabra con la primera letra en mayúscula, por ejemplo Pérez">
            <br><br>

            <input type="submit" value="Guardar">
        </form>
    </c:if>

    <p><a href="listar">Volver al listado</a></p>
</body>
</html>