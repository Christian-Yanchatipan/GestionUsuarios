package clases;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String FORMATO_NOMBRE = "[A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer id = leerId(request);
        if (id == null) {
            mostrarError(request, response, HttpServletResponse.SC_BAD_REQUEST,
                    "El identificador de la persona es inválido.");
            return;
        }

        Persona persona;
        try {
            persona = Persona.getById(id);
        } catch (SQLException e) {
            throw new ServletException("Error al buscar persona", e);
        }

        if (persona == null) {
            mostrarError(request, response, HttpServletResponse.SC_NOT_FOUND,
                    "La persona seleccionada no existe.");
            return;
        }

        request.setAttribute("persona", persona);
        request.getRequestDispatcher("/actualizar.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        Integer id = leerId(request);
        if (id == null) {
            mostrarError(request, response, HttpServletResponse.SC_BAD_REQUEST,
                    "El identificador de la persona es inválido.");
            return;
        }

        Persona persona = new Persona(
                id,
                leerCampo(request, "cedula"),
                leerCampo(request, "nombre"),
                leerCampo(request, "apellido")
        );

        String error = validarCampos(persona);
        if (error != null) {
            request.setAttribute("persona", persona);
            mostrarError(request, response, HttpServletResponse.SC_BAD_REQUEST, error);
            return;
        }

        try {
            if (!Persona.update(persona)) {
                mostrarError(request, response, HttpServletResponse.SC_NOT_FOUND,
                        "La persona seleccionada no existe.");
                return;
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            if (e.getErrorCode() != 1062) {
                throw new ServletException("Error al actualizar persona", e);
            }

            request.setAttribute("persona", persona);
            mostrarError(request, response, HttpServletResponse.SC_CONFLICT,
                    "Esa cédula ya pertenece a otra persona.");
            return;
        } catch (SQLException e) {
            throw new ServletException("Error al actualizar persona", e);
        }

        response.sendRedirect(request.getContextPath() + "/listar");
    }

    private Integer leerId(HttpServletRequest request) {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            return id > 0 ? id : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private String leerCampo(HttpServletRequest request, String campo) {
        String valor = request.getParameter(campo);
        return valor == null ? "" : valor.strip();
    }

    private String validarCampos(Persona persona) {
        String cedula = persona.getCedula();
        String nombre = persona.getNombre();
        String apellido = persona.getApellido();

        if (cedula.isBlank() || nombre.isBlank() || apellido.isBlank()) {
            return "Todos los campos son obligatorios.";
        }
        if (!cedula.matches("[0-9]{10}")) {
            return "La cédula debe tener exactamente 10 dígitos.";
        }
        if (nombre.length() > 100 || apellido.length() > 100) {
            return "El nombre y el apellido admiten hasta 100 caracteres cada uno.";
        }
        if (!nombre.matches(FORMATO_NOMBRE) || !apellido.matches(FORMATO_NOMBRE)) {
            return "Escribe el nombre y el apellido como una palabra cada uno, "
                    + "con la primera letra en mayúscula.";
        }

        return null;
    }

    private void mostrarError(HttpServletRequest request, HttpServletResponse response,
            int estado, String mensaje) throws ServletException, IOException {

        response.setStatus(estado);
        request.setAttribute("error", mensaje);
        request.getRequestDispatcher("/actualizar.jsp").forward(request, response);
    }
}