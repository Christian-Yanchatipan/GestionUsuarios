<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Crear Persona</title>
</head>
<body>
<h1>Gestión de Usuarios - Crear</h1>

<c:if test="${not empty error}">
	<p style="color: red;"><c:out value="${error}"/></p>
</c:if>

<form method="POST" action="CrearPersona">
	<label for="cedula">Cedula :</label>
	<input type="text" id="cedula" name="cedula" value="<c:out value='${cedula}'/>" required maxlength="10" pattern="[0-9]{10}" title="Ingrese exactamente 10 dígitos numéricos"><br><br>

	<label for="nombre">Nombre :</label>
	<input type="text" id="nombre" name="nombre" value="<c:out value='${nombre}'/>" required maxlength="100" pattern="[A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+" title="Ingrese una sola palabra con la primera letra en mayúscula y el resto en minúscula (ej. Juan)"><br><br>

	<label for="apellido">Apellido :</label>
	<input type="text" id="apellido" name="apellido" value="<c:out value='${apellido}'/>" required maxlength="100" pattern="[A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+" title="Ingrese una sola palabra con la primera letra en mayúscula y el resto en minúscula (ej. Pérez)"><br><br>

	<input type="submit" value="Guardar"/>
	<a href="listar">Cancelar</a>
</form>

</body>
</html>
