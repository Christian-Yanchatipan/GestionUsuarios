# GestionUsuarios — Laboratorio 4: JDBC

Base inicial de trabajo del equipo. **El CRUD con MySQL todavía no está implementado.**
Se conserva el MVC de clase: modelo `Persona`, controladores Servlet y vistas JSP.
Entrega: URL del repositorio, hasta el 16 de diciembre de 2026 a las 11h00 (Ecuador).

## Requisitos y configuración inicial (Christian ampliará esta guía)

- JDK 21, Eclipse IDE para Enterprise Java/Web, Maven, Apache Tomcat 10.1 y MySQL Server 8.x.
- Ejecutar `sql/gestion_usuarios.sql` con MySQL Workbench o el cliente `mysql`.
  Jorge debe revisar y acordar el esquema definitivo antes de que todos implementen SQL.
- Importar la carpeta del repositorio en Eclipse: File > Import > Maven > Existing Maven Projects.
  Seleccionar la carpeta que contiene `pom.xml`. Configurar Tomcat 10.1 en Servers y ejecutar Maven > Update Project.
- Configurar variables de entorno en la configuración de ejecución de Tomcat (Open Launch Configuration > Environment) y en la ejecución Java de prueba, si se usa:

| Variable | Valor de ejemplo local |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/gestion_usuarios` |
| `DB_USER` | usuario local con permisos de SELECT, INSERT, UPDATE y DELETE sobre `gestion_usuarios.Persona` |
| `DB_PASSWORD` | contraseña local; no se sube a Git |

Por comodidad de laboratorio, sin variables se intenta conectar a localhost como `root` sin contraseña. Configurar las credenciales reales de cada equipo; se recomienda un usuario dedicado con permisos limitados. No escribir contraseñas en el código ni compartirlas en Git. Reiniciar Tomcat tras modificar su entorno.

Ejecutar `Conexion.java` como Java Application para comprobar la conexión (la prueba no ejecuta el CRUD). Luego Run on Server y abrir `http://localhost:8080/GestionUsuarios/listar` (ajustar el puerto/contexto si difieren). La base muestra una lista vacía provisional y un aviso hasta que Christian implemente SELECT. No se guardan datos en memoria; las otras operaciones lanzan una excepción de pendiente si se invocan.

## Contrato común

Tabla `Persona`, respetar mayúscula inicial en todas las consultas (especialmente Linux).
El id lo genera MySQL (`AUTO_INCREMENT`); cédula es texto para conservar ceros iniciales.
La longitud de los campos y la ausencia de restricción UNIQUE en la cédula son propuestas a acordar; no se exige una validación de dígito verificador en la base inicial.

Usar `Conexion.getConexion()`, `PreparedStatement`, parámetros `?` y `try-with-resources` en cada método de `Persona.java`. No compartir una conexión estática. Los métodos propagan `SQLException`; el servlet debe manejarla. El controlador recibe los parámetros, llama al modelo y envía la respuesta a la vista. No escribir SQL en JSP ni en los servlets.

| Método en Persona | Comportamiento acordado para implementar |
|---|---|
| `listar()` | Devuelve lista; vacía si no hay filas. |
| `getById(Integer id)` | Devuelve Persona o null si no existe. |
| `crear(Persona p)` | INSERT de cedula, nombre, apellido; no incluir id. |
| `update(Persona p)` | UPDATE por id; true si existe, false si no existe. No tratar los datos idénticos como inexistencia. |
| `eliminar(Integer id)` | DELETE por id; true si elimina una fila, false si no existe. |

## Distribución y ramas

| Integrante | Rama | Archivos/operaciones a cargo |
|---|---|---|
| Jorge | `feature/crear-usuario` | `Persona.crear`, `CrearPersona.java`, `crear.jsp`, enlace Nueva Persona de `listar.jsp`, revisión del SQL. Validar campos obligatorios y comprobar INSERT. |
| Christian | `feature/listar-usuarios` | `Persona.listar`, `GestionUsuarios.java`, `listar.jsp` (tabla y aviso provisional), README definitivo. Probar tabla vacía y registros persistidos. |
| Mau | `feature/actualizar-usuario` | `Persona.getById`, `Persona.update`, `ActualizarPersona.java`, `actualizar.jsp`. Validar campos editables y avisar si el id no existe. |
| Piero | `feature/eliminar-usuario` | `Persona.eliminar`, `EliminarPersona.java`, vista de confirmación o enlace de eliminar en `listar.jsp`. Confirmar antes de borrar, POST para ejecutar DELETE, comprobar si no existe. |

Cada rama parte del mismo commit de base en `main`. Abrir un Pull Request por integrante. No reemplazar `Persona.java` ni `listar.jsp` completos: modificar solamente el método o bloque asignado. Actualizar la rama con `main` antes de integrar y revisar los conflictos juntos.

## Comprobación final (pendiente)

- [ ] Crear con datos válidos, rechazar campos obligatorios vacíos.
- [ ] Listar desde MySQL, incluso sin registros.
- [ ] Actualizar solamente el id solicitado y avisar si no existe.
- [ ] Confirmar antes de eliminar, borrar solamente el id solicitado y avisar si no existe.
- [ ] Reiniciar Tomcat y verificar persistencia de los registros en MySQL.
- [ ] Probar las cuatro operaciones después de integrar ramas y revisar que el script SQL esté en main.
