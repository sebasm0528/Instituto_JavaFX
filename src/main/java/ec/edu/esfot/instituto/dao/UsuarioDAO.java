package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public Usuario autenticar(String usuario, String password) throws SQLException {

        String sql = """
                SELECT u.id, u.usuario, u.perfil, u.estudiante_id,
                       e.nombre, e.apellido
                FROM usuarios u
                LEFT JOIN estudiantes e ON u.estudiante_id = e.id
                WHERE u.usuario = ?
                AND u.contrasena = SHA2(?, 256)
                """;

        try (
                Connection conexion = conectorMysql.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql)
        ) {
            consulta.setString(1, usuario);
            consulta.setString(2, password);

            try (ResultSet registros = consulta.executeQuery()) {

                if (registros.next()) {
                    int id = registros.getInt("id");

                    String nombreUsuario = registros.getString("usuario");
                    String perfil = registros.getString("perfil");

                    int estudianteId = registros.getInt("estudiante_id");
                    boolean sinEstudiante = registros.wasNull();

                    String nombre = nombreUsuario;

                    if (!sinEstudiante) {
                        nombre = registros.getString("nombre") + " " + registros.getString("apellido");
                    }

                    return new Usuario(id, nombreUsuario, perfil, sinEstudiante ? null : estudianteId, nombre);
                }

                return null;
            }
        }
    }

    public boolean esProfesor(int usuarioId) throws SQLException {

        String sql = """
                SELECT id FROM usuarios
                WHERE id = ?
                AND perfil = 'PROFESOR'
                """;

        try (
                Connection conexion = conectorMysql.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql)
        ) {
            consulta.setInt(1, usuarioId);

            try (ResultSet registros = consulta.executeQuery()) {
                return registros.next();
            }
        }
    }
}
