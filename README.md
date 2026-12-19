# InstitutoJavaFX

**Estudiante:** Sebastian Mañay

## Descripción

Aplicación de escritorio del Instituto hecha con JavaFX. Permite iniciar sesión, consultar información académica y registrar calificaciones usando JDBC y MySQL. Es la evolución del sistema Instituto de consola: ya no usa Scanner ni menús de texto.

- **ESTUDIANTE:** consulta solamente sus notas y cierra sesión.
- **PROFESOR:** consulta estudiantes, asignaturas y todas las notas, registra notas y cierra sesión.

## Tecnologías

Java 21, JavaFX 21, FXML, Scene Builder, IntelliJ IDEA, Maven, JDBC, MySQL, phpMyAdmin, Git y GitHub.

## Arquitectura

```
Usuario → FXML → Controladores JavaFX → DAO → Conexión JDBC → MySQL
```

```
InstitutoJavaFX/
 pom.xml, README.md, .gitignore
 sql/instituto.sql
 capturas/
 src/main/java/
  module-info.java
  ec/edu/esfot/instituto/
   HelloApplication.java, Launcher.java, Sesion.java
   conexiones/conectorMysql.java
   modelos/Estudiante, Asignatura, Usuario, Nota
   dao/EstudianteDAO, AsignaturaDAO, UsuarioDAO, NotaDAO
   controladores/Login, MenuEstudiante, MenuProfesor,
                  Estudiantes, Asignaturas, RegistrarNota, Notas
 src/main/resources/ec/edu/esfot/instituto/
  login-view.fxml, estudiante-menu-view.fxml, profesor-menu-view.fxml,
  estudiantes-view.fxml, asignaturas-view.fxml,
  registrar-nota-view.fxml, notas-view.fxml
```

Sesion guarda el usuario autenticado. El perfil se lee de MySQL, nunca lo elige el usuario. Los DAO que son solo para profesor vuelven a verificar el perfil en MySQL.

## Modelo de datos

| Tabla | Descripción |
|---|---|
| estudiantes | id, nombre, apellido, carrera, edad, promedio |
| asignaturas | id, nombre, creditos |
| usuarios | id, usuario, contrasena (SHA2), perfil (ESTUDIANTE/PROFESOR), estudiante_id |
| notas | id, estudiante_id, asignatura_id, profesor_id, calificacion (0 a 10) |

Hay una sola nota por estudiante y asignatura (UNIQUE). Datos: 8 estudiantes, 6 asignaturas, 10 usuarios y 15 notas, todos ficticios.


## Instalación y configuración de MySQL

1. Abrir phpMyAdmin → pestaña **SQL**.
2. Ejecutar `sql/instituto.sql` una sola vez (crea la base `instituto`, las tablas y los datos).
3. Revisar `conexiones/conectorMysql.java` y ajustar `URL`, `USUARIO` y `PASSWORD` a su MySQL local (el valor del repositorio es solo un ejemplo).

## Ejecución

1. Abrir el proyecto en IntelliJ IDEA (Maven, JDK 21).
2. Ejecutar `Launcher.java`, o en terminal: `mvn clean javafx:run`.

## Cuentas ficticias

| Usuario | Contraseña | Perfil |
|---|---|---|
| ana | ana123 | ESTUDIANTE |
| luis | luis123 | ESTUDIANTE |
| maria | maria123 | ESTUDIANTE |
| diego | diego123 | ESTUDIANTE |
| sofia | sofia123 | ESTUDIANTE |
| carlos | carlos123 | ESTUDIANTE |
| valeria | valeria123 | ESTUDIANTE |
| andres | andres123 | ESTUDIANTE |
| profesor | profe123 | PROFESOR |
| profesor2 | profe456 | PROFESOR |

## Capturas

Guardar en la carpeta `capturas/`: login, menú estudiante, menú profesor, estudiantes, asignaturas, registrar nota, consulta de notas.

## Pruebas

| N.º | Prueba | Resultado esperado | Resultado obtenido |
|---|---|---|---|
| 1 | Login estudiante válido | Menú estudiante | Correcto |
| 2 | Login profesor válido | Menú profesor | Correcto |
| 3 | Credenciales incorrectas | Acceso rechazado | Correcto |
| 4 | Campos de login vacíos | Validación | Correcto |
| 5 | Consultar notas propias | Solo sus notas | Correcto |
| 6 | Consultar estudiantes | Datos de MySQL | Correcto |
| 7 | Consultar asignaturas | Datos de MySQL | Correcto |
| 8 | Registrar nota válida | Registro persistente | Correcto |
| 9 | Nota negativa | Rechazo | Correcto |
| 10 | Nota superior a 10 | Rechazo | Correcto |
| 11 | Texto como nota | Validación | Correcto |
| 12 | Nota duplicada | Rechazo | Correcto |
| 13 | Sin estudiante | Validación | Correcto |
| 14 | Sin asignatura | Validación | Correcto |
| 15 | Consultar todas las notas | Listado general | Correcto |
| 16 | Estudiante intenta operación de profesor | Acceso denegado | Correcto |
| 17 | Cerrar sesión | Regreso al login | Correcto |
| 18 | Ingresar con otro usuario | Cambio de perfil | Correcto |
| 19 | Reiniciar aplicación | Datos persistentes | Correcto |
| 20 | MySQL no disponible | Error controlado | Correcto |
