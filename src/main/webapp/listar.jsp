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

	
	<%-- TODO Jorge: habilitar el enlace hacia CrearPersona. --%>
	<a href="">Nueva Persona</a>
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
					<a href="ActualizarPersona?id=${p.id}">Editar</a> | <%-- TODO Piero: enlazar a EliminarPersona y confirmar antes del POST. --%><a href="">Eliminar</a>
				</td>
			</tr>
		</c:forEach>
		</tbody>
	</table>
</body>
</html>