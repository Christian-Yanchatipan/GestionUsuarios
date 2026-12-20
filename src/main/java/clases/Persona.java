package clases;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class Persona implements Serializable {

	private static final long serialVersionUID = 1L;

	private Integer id;
	private String cedula;
	private String nombre;
	private String apellido;

	public Persona() {

	}

	public Persona(Integer id, String cedula, String nombre, String apellido) {
		super();
		this.id = id;
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
	}

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getCedula() {
		return cedula;
	}
	public void setCedula(String cedula) {
		this.cedula = cedula;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public String toString() {
		return "Persona [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido + "]";
	}

	// Operaciones CRUD sobre Persona (JDBC)
	public static List<Persona> listar() throws SQLException{

		List<Persona> personas = new ArrayList<Persona>();

		String sql = "SELECT id, cedula, nombre, apellido FROM Persona ORDER BY id";

		try (Connection conexion = Conexion.getConexion();
			 PreparedStatement sentencia = conexion.prepareStatement(sql);
			 ResultSet resultado = sentencia.executeQuery()){

			while (resultado.next()){

				Integer id = resultado.getInt("id");
				String cedula = resultado.getString("cedula");
				String nombre = resultado.getString("nombre");
				String apellido = resultado.getString("apellido");

				Persona persona = new Persona(id, cedula, nombre, apellido);

				personas.add(persona);
			}
		}
		return personas;
	}

	public static Persona getById(Integer id) throws SQLException {
	    String sql = "SELECT id, cedula, nombre, apellido FROM Persona WHERE id = ?";

	    try (Connection conexion = Conexion.getConexion();
	         PreparedStatement consulta = conexion.prepareStatement(sql)) {
	        consulta.setInt(1, id);

	        try (ResultSet resultado = consulta.executeQuery()) {
	            if (resultado.next()) {
	                return new Persona(
	                        resultado.getInt("id"),
	                        resultado.getString("cedula"),
	                        resultado.getString("nombre"),
	                        resultado.getString("apellido")
	                );
	            }
	            return null;
	        }
	    }
	}

	public static boolean update(Persona p) throws SQLException {
	    String sql = "UPDATE Persona SET cedula = ?, nombre = ?, apellido = ? WHERE id = ?";

	    try (Connection conexion = Conexion.getConexion();
	         PreparedStatement consulta = conexion.prepareStatement(sql)) {
	        consulta.setString(1, p.getCedula());
	        consulta.setString(2, p.getNombre());
	        consulta.setString(3, p.getApellido());
	        consulta.setInt(4, p.getId());

	        if (consulta.executeUpdate() > 0) {
	            return true;
	        }
	    }

	    // Guardar los mismos datos puede devolver 0 filas modificadas.
	    return getById(p.getId()) != null;
}

	public static String validar(String cedula, String nombre, String apellido) {
		if (cedula == null || cedula.isBlank()
				|| nombre == null || nombre.isBlank()
				|| apellido == null || apellido.isBlank()) {
			return "Todos los campos son obligatorios.";
		}

		cedula = cedula.trim();
		nombre = nombre.trim();
		apellido = apellido.trim();

		if (!cedula.matches("[0-9]{10}")) {
			return "La cédula debe tener 10 dígitos numéricos.";
		}
		if (nombre.length() > 100) {
			return "El nombre no puede tener más de 100 caracteres.";
		}
		if (apellido.length() > 100) {
			return "El apellido no puede tener más de 100 caracteres.";
		}
		if (!nombre.matches("[A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+")) {
			return "El nombre debe ser una sola palabra con inicial en mayúscula (ej. Juan).";
		}
		if (!apellido.matches("[A-ZÁÉÍÓÚÜÑ][a-záéíóúüñ]+")) {
			return "El apellido debe ser una sola palabra con inicial en mayúscula (ej. Pérez).";
		}

		return null;
	}

	public static void crear(Persona p) throws SQLException {
		String sentenciaSQL = "INSERT INTO Persona (cedula, nombre, apellido) VALUES (?, ?, ?)";
		try (Connection conexion = Conexion.getConexion();
			 PreparedStatement consulta = conexion.prepareStatement(sentenciaSQL)) {
			consulta.setString(1, p.getCedula());
			consulta.setString(2, p.getNombre());
			consulta.setString(3, p.getApellido());
			consulta.executeUpdate();
		}
	}

	public static boolean eliminar(Integer id) throws SQLException {
		String sql = "DELETE FROM Persona WHERE id = ?";
		try (Connection conexion = Conexion.getConexion();
			 PreparedStatement consulta = conexion.prepareStatement(sql)) {
			consulta.setInt(1, id);
			return consulta.executeUpdate() > 0;
		}
	}
}
