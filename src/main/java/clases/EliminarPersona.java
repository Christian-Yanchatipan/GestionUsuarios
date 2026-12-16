package clases;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EliminarPersona")
public class EliminarPersona extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public EliminarPersona() {
        super();
    }

    // Eliminar modifica datos, por eso solo se hace por POST.
    // Si alguien entra por GET, simplemente vuelve al listado.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.sendRedirect("listar");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1.- Obtener parametros (si me los envían)
        Integer id;
        try {
            id = Integer.valueOf(request.getParameter("id").trim());
        } catch (RuntimeException e) { // null o no numérico
            response.sendRedirect("listar?msg=noexiste");
            return;
        }

        // 2.- Hablo con el modelo
        boolean eliminada;
        try {
            eliminada = Persona.eliminar(id);
        } catch (SQLException e) {
            throw new ServletException("Error al eliminar persona", e);
        }

        // 3.- Vuelvo al listado con el resultado
        response.sendRedirect("listar?msg=" + (eliminada ? "eliminado" : "noexiste"));
    }
}