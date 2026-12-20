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
		request.setCharacterEncoding("UTF-8");

		// 1.- Obtener parametros (si me los envían)
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");

		cedula = (cedula == null) ? "" : cedula.trim();
		nombre = (nombre == null) ? "" : nombre.trim();
		apellido = (apellido == null) ? "" : apellido.trim();

		String error = Persona.validar(cedula, nombre, apellido);
		if (error != null) {
			request.setAttribute("error", error);
			request.setAttribute("cedula", cedula);
			request.setAttribute("nombre", nombre);
			request.setAttribute("apellido", apellido);
			request.getRequestDispatcher("crear.jsp").forward(request, response);
			return;
		}

		Persona personaPorCrear = new Persona(null, cedula, nombre, apellido);

		// 2.- Hablo con el modelo para obtener datos(si los necesito)
		try {
			Persona.crear(personaPorCrear);
		} catch (SQLIntegrityConstraintViolationException e) {
			request.setAttribute("error", "No se puede registrar: esa cédula ya existe.");
			request.setAttribute("cedula", cedula);
			request.setAttribute("nombre", nombre);
			request.setAttribute("apellido", apellido);
			request.getRequestDispatcher("crear.jsp").forward(request, response);
			return;
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("error", "No fue posible registrar la persona en este momento.");
			request.setAttribute("cedula", cedula);
			request.setAttribute("nombre", nombre);
			request.setAttribute("apellido", apellido);
			request.getRequestDispatcher("crear.jsp").forward(request, response);
			return;
		}

		// 3.- Envío los datos a la vista
		response.sendRedirect("listar");
	}
}
