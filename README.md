# Gestión de Usuarios con JDBC

## Laboratorio 4: Implementación de Gestión de Usuarios con JDBC

Proyecto académico de la asignatura de Aplicaciones Web, desarrollado utilizando el patrón de arquitectura MVC y JDBC para la gestión de usuarios mediante una base de datos MySQL.

## Integrantes

| Integrante | Responsabilidad |
|---|---|
| Jorge | Crear usuarios |
| Christian | Listar usuarios |
| Mau | Actualizar usuarios |
| Piero | Eliminar usuarios |

## Tecnologías utilizadas

- Java 21
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 10.1
- Maven
- Jakarta Servlets
- JSP
- JSTL
- JDBC
- MySQL Server 8.0
- MySQL Connector/J 9.5.0
- MySQL Workbench (opcional)
- Git y GitHub

## Arquitectura MVC

El proyecto utiliza el patrón Modelo-Vista-Controlador (MVC), separando la lógica de negocio, la presentación y el procesamiento de las peticiones HTTP.

- **Modelo:** la clase `Persona.java` contiene los atributos de las personas y los métodos para realizar las operaciones CRUD mediante JDBC.
- **Vista:** los archivos JSP permiten presentar la información y recibir datos del usuario.
- **Controlador:** los Servlets reciben las peticiones HTTP, se comunican con el modelo y envían la información a las vistas.
- **Conexión:** la clase `Conexion.java` permite establecer la comunicación con MySQL mediante JDBC.

## Requisitos previos

Antes de ejecutar el proyecto, se debe disponer de:

- JDK 21.
- Eclipse IDE for Enterprise Java and Web Developers.
- Apache Tomcat 10.1.
- MySQL Server 8.0.
- Git.

## Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/Christian-Yanchatipan/GestionUsuarios.git
cd GestionUsuarios
```

### 2. Crear la base de datos

Abrir MySQL Workbench o cualquier cliente MySQL y ejecutar el script ubicado en:

```text
sql/gestion_usuarios.sql
```

El script crea la base de datos `gestion_usuarios` y la tabla `Persona`.

La estructura acordada de la tabla es:

| Campo | Tipo | Restricciones |
|---|---|---|
| id | INT | PRIMARY KEY, AUTO_INCREMENT |
| cedula | VARCHAR(10) | NOT NULL, UNIQUE |
| nombre | VARCHAR(100) | NOT NULL |
| apellido | VARCHAR(100) | NOT NULL |

El identificador de cada persona se genera automáticamente mediante MySQL.

### 3. Importar el proyecto en Eclipse

1. Abrir Eclipse.
2. Seleccionar File > Import.
3. Seleccionar Maven > Existing Maven Projects.
4. Seleccionar la carpeta del repositorio.
5. Presionar Finish.
6. Hacer clic derecho sobre el proyecto.
7. Seleccionar Maven > Update Project.

Maven descargará automáticamente las dependencias necesarias, incluyendo el conector JDBC de MySQL.

### 4. Configurar Apache Tomcat

1. Abrir la pestaña Servers de Eclipse.
2. Agregar un servidor Apache Tomcat v10.1.
3. Seleccionar el directorio de instalación de Tomcat.
4. Agregar el proyecto GestionUsuarios al servidor.

### 5. Configurar las credenciales de MySQL

La clase `Conexion.java` utiliza variables de entorno para evitar almacenar contraseñas directamente en el código fuente.

En Eclipse:

1. Abrir la pestaña Servers.
2. Hacer doble clic sobre el servidor Tomcat.
3. Seleccionar Open launch configuration.
4. Abrir la pestaña Environment.
5. Agregar las siguientes variables:

| Variable | Valor |
|---|---|
| DB_URL | jdbc:mysql://localhost:3306/gestion_usuarios |
| DB_USER | Usuario local de MySQL |
| DB_PASSWORD | Contraseña local de MySQL |

Se puede utilizar un usuario de MySQL con permisos SELECT, INSERT, UPDATE y DELETE sobre la base de datos del proyecto.

Guardar los cambios y reiniciar Tomcat.

Las credenciales son propias de cada equipo y no deben subirse al repositorio.

### 6. Comprobar la conexión JDBC

Opcionalmente, se puede ejecutar la clase `Conexion.java` como Java Application, configurando las mismas variables de entorno en Run Configurations.

Si la conexión es correcta, la consola mostrará:

```text
Conexion MySQL: true
```

### 7. Ejecutar la aplicación

Hacer clic derecho sobre el proyecto y seleccionar:

Run As > Run on Server

Seleccionar Apache Tomcat e ingresar desde el navegador a:

```text
http://localhost:8080/GestionUsuarios/
```

Para acceder directamente al listado:

```text
http://localhost:8080/GestionUsuarios/listar
```

## Operaciones CRUD

| Operación | Sentencia SQL | Método del modelo |
|---|---|---|
| Crear | INSERT | crear() |
| Listar | SELECT | listar() |
| Actualizar | UPDATE | update() |
| Eliminar | DELETE | eliminar() |

El objetivo del sistema es almacenar de manera persistente los registros en MySQL, sustituyendo el almacenamiento temporal mediante listas en memoria.

## Organización de ramas

| Rama | Responsabilidad |
|---|---|
| main | Integración del proyecto |
| feature/crear-usuario | Crear usuarios |
| feature/listar-usuarios | Listar usuarios |
| feature/actualizar-usuario | Actualizar usuarios |
| feature/eliminar-usuario | Eliminar usuarios |

## Pruebas del listado

Durante el desarrollo se realizaron las siguientes comprobaciones:

- Conexión de Java con MySQL mediante JDBC.
- Recuperación de registros mediante SELECT.
- Visualización de personas mediante JSP y JSTL.
- Funcionamiento del listado cuando la tabla Persona está vacía.

## Repositorio

https://github.com/Christian-Yanchatipan/GestionUsuarios