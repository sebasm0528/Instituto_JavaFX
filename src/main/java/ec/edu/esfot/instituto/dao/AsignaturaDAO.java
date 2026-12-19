package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Asignatura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AsignaturaDAO {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public ArrayList<Asignatura> consultarAsignaturas(int usuarioId) throws SQLException {

        if (!usuarioDAO.esProfesor(usuarioId)) {
            throw new SecurityException("Acceso denegado");
        }

        ArrayList<Asignatura> lista = new ArrayList<>();
        String sql = "SELECT * FROM asignaturas ORDER BY id";

        try (
                Connection conexion = conectorMysql.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql);
                ResultSet registros = consulta.executeQuery()
        ) {

            while (registros.next()) {
                int id = registros.getInt("id");
                String nombre = registros.getString("nombre");
                int creditos = registros.getInt("creditos");
                Asignatura asignatura = new Asignatura(id, nombre, creditos);

                lista.add(asignatura);
            }
        }

        return lista;
    }
}
