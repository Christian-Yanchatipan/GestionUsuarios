<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestión de Usuarios - Listar</title>
</head>
<body>

    <h1>Gestión de Usuarios - Listar</h1>

    <c:choose>
        <c:when test="${param.msg == 'eliminado'}">
            <p style="color:green;">
                Persona eliminada correctamente.
            </p>
        </c:when>

        <c:when test="${param.msg == 'noexiste'}">
            <p style="color:red;">
                La persona indicada no existe.
            </p>
        </c:when>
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

            <c:choose>

                <%-- Cuando ocurre un error de consulta --%>
                <c:when test="${not empty error}">
                    <tr>
                        <td colspan="5" style="color:red;">
                            <c:out value="${error}"/>
                        </td>
                    </tr>
                </c:when>

                <%-- Cuando la consulta no encuentra registros --%>
                <c:when test="${empty personas}">
                    <tr>
                        <td colspan="5">
                            No hay personas registradas.
                        </td>
                    </tr>
                </c:when>

                <%-- Cuando existen personas registradas --%>
                <c:otherwise>

                    <c:forEach items="${personas}" var="p">
                        <tr>
                            <td><c:out value="${p.id}"/></td>
                            <td><c:out value="${p.cedula}"/></td>
                            <td><c:out value="${p.nombre}"/></td>
                            <td><c:out value="${p.apellido}"/></td>

                            <td>
                                <a href="ActualizarPersona?id=${p.id}">
                                    Editar
                                </a> |

                                <form method="POST"
                                    action="EliminarPersona"
                                    style="display:inline;"
                                    onsubmit="return confirm('¿Seguro que desea eliminar a la persona con id ${p.id}?');">

                                    <input type="hidden"
                                        name="id"
                                        value="${p.id}">

                                    <button type="submit">
                                        Eliminar
                                    </button>

                                </form>
                            </td>
                        </tr>
                    </c:forEach>

                </c:otherwise>

            </c:choose>

        </tbody>
    </table>

</body>
</html>