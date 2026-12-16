<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Gestion de Usuarios - Listar</h1>

	<c:choose>
		<c:when test="${param.msg == 'eliminado'}"><p style="color:green;">Persona eliminada correctamente.</p></c:when>
		<c:when test="${param.msg == 'noexiste'}"><p style="color:red;">La persona indicada no existe.</p></c:when>
	</c:choose>

	<a href="CrearPersona">Nueva Persona</a>
	<table>
		<thead>
			<tr>
				<td>Id</td>
				<td>Cedula</td>
				<td>Nombre</td>
				<td>Apellido</td>
				<td>Acciones</td>
			</tr>
		</thead>
		<tbody>
		<c:if test="${empty personas}">
		    <tr>
		        <td colspan="5">No hay personas registradas</td>
		    </tr>
		</c:if>

		<c:forEach items="${personas}" var="p">
			<tr>
				<td>${p.id}</td>
				<td>${p.cedula}</td>
				<td>${p.nombre}</td>
				<td>${p.apellido}</td>
				<td>
					<a href="ActualizarPersona?id=${p.id}">Editar</a> |
					<form method="POST" action="EliminarPersona" style="display:inline;"
						onsubmit="return confirm('¿Seguro que desea eliminar a la persona con id ${p.id}?');">
						<input type="hidden" name="id" value="${p.id}">
						<button type="submit">Eliminar</button>
					</form>
				</td>
			</tr>
		</c:forEach>
		</tbody>
	</table>
</body>
</html>