package clases;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CrearPersona")
public class CrearPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public CrearPersona() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1.- Obtener parametros (si me los envían)
		// 2.- Hablo con el modelo para obtener datos (si los necesito)
		// 3.- Envío los datos a la vista
		request.getRequestDispatcher("crear.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1.- Obtener parametros (si me los envían)
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");

		if (cedula == null || cedula.isBlank()
				|| nombre == null || nombre.isBlank()
				|| apellido == null || apellido.isBlank()) {
			request.setAttribute("error", "Todos los campos son obligatorios.");
			request.getRequestDispatcher("crear.jsp").forward(request, response);
			return;
		}

		Persona personaPorCrear = new Persona(null, cedula.trim(), nombre.trim(), apellido.trim());

		// 2.- Hablo con el modelo para obtener datos(si los necesito)
		try {
			Persona.crear(personaPorCrear);
		} catch (SQLIntegrityConstraintViolationException e) {
			request.setAttribute("error", "No se puede registrar: esa cédula ya existe.");
			request.getRequestDispatcher("crear.jsp").forward(request, response);
			return;
		} catch (SQLException e) {
			throw new ServletException("Error al crear persona", e);
		}

		// 3.- Envío los datos a la vista
		response.sendRedirect("listar");
	}
}
