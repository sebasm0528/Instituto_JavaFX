package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Nota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class NotaDAO {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    private static final String SELECT_NOTAS = """
            SELECT n.id, n.estudiante_id, n.asignatura_id,
                   n.profesor_id, n.calificacion,
                   CONCAT(e.nombre, ' ', e.apellido) AS estudiante,
                   a.nombre AS asignatura
            FROM notas n
            JOIN estudiantes e ON n.estudiante_id = e.id
            JOIN asignaturas a ON n.asignatura_id = a.id
            """;

    public ArrayList<Nota> consultarNotasEstudiante(int estudianteId) throws SQLException {
        String sql = SELECT_NOTAS + " WHERE n.estudiante_id = ? ORDER BY a.nombre";

        try (
                Connection conexion = conectorMysql.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql)
        ) {
            consulta.setInt(1, estudianteId);

            try (ResultSet registros = consulta.executeQuery()) {
                return leerNotas(registros);
            }
        }
    }

    public ArrayList<Nota> consultarNotas(int usuarioId) throws SQLException {

        if (!usuarioDAO.esProfesor(usuarioId)) {
            throw new SecurityException("Acceso denegado");
        }

        String sql = SELECT_NOTAS + " ORDER BY e.apellido, e.nombre, a.nombre";

        try (
                Connection conexion = conectorMysql.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql);
                ResultSet registros = consulta.executeQuery()
        ) {
            return leerNotas(registros);
        }
    }

    public boolean existeNota(int estudianteId, int asignaturaId) throws SQLException {

        String sql = """
                SELECT id FROM notas
                WHERE estudiante_id = ?
                AND asignatura_id = ?
                """;

        try (
                Connection conexion = conectorMysql.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql)
        ) {
            consulta.setInt(1, estudianteId);
            consulta.setInt(2, asignaturaId);

            try (ResultSet registros = consulta.executeQuery()) {
                return registros.next();
            }
        }
    }

    public int insertar(Nota n) throws SQLException {

        if (!usuarioDAO.esProfesor(n.getProfesorId())) {
            throw new SecurityException("Acceso denegado");
        }

        String sql = "INSERT INTO notas " +
                "(estudiante_id, asignatura_id, " +
                "profesor_id, calificacion) " +
                "VALUES (?, ?, ?, ?)";

        try (
                Connection conexion = conectorMysql.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql)
        ) {
            consulta.setInt(1, n.getEstudianteId());
            consulta.setInt(2, n.getAsignaturaId());
            consulta.setInt(3, n.getProfesorId());
            consulta.setDouble(4, n.getCalificacion());

            return consulta.executeUpdate();
        }
    }

    private ArrayList<Nota> leerNotas(ResultSet registros) throws SQLException {

        ArrayList<Nota> lista = new ArrayList<>();

        while (registros.next()) {

            int id = registros.getInt("id");
            int estudianteId = registros.getInt("estudiante_id");
            int asignaturaId = registros.getInt("asignatura_id");
            int profesorId = registros.getInt("profesor_id");
            double calificacion = registros.getDouble("calificacion");

            String estudiante = registros.getString("estudiante");
            String asignatura = registros.getString("asignatura");

            Nota nota = new Nota(id, estudianteId, asignaturaId, profesorId, calificacion, estudiante, asignatura);
            lista.add(nota);
        }

        return lista;
    }
}
