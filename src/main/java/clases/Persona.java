package clases;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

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
    // Cada integrante sustituye únicamente el cuerpo de sus métodos.

    public static List<Persona> listar() throws SQLException {
        // TODO Christian: SELECT de Persona y conversión a List<Persona>.
        // Temporal: permite abrir listar.jsp mientras se implementa el SELECT.
        return List.of();
    }

    public static Persona getById(Integer id) throws SQLException {
        // TODO Mau: SELECT WHERE id = ?; devolver null si no existe.
        throw new UnsupportedOperationException("Pendiente: buscar persona");
    }

    public static boolean update(Persona p) throws SQLException {
        // TODO Mau: UPDATE WHERE id = ?; true si existe, false si no existe.
        throw new UnsupportedOperationException("Pendiente: actualizar persona");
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
        // TODO Piero: DELETE WHERE id = ?; true si se eliminó una fila.
        throw new UnsupportedOperationException("Pendiente: eliminar persona");
    }
}
