package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EstudianteDAO {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public ArrayList<Estudiante> consultarEstudiantes(int usuarioId) throws SQLException {

        if (!usuarioDAO.esProfesor(usuarioId)) {
            throw new SecurityException("Acceso denegado");
        }

        ArrayList<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes ORDER BY id";

        try (
                Connection conexion = conectorMysql.conectar();
                PreparedStatement consulta = conexion.prepareStatement(sql);
                ResultSet registros = consulta.executeQuery()
        ) {

            while (registros.next()) {
                int id = registros.getInt("id");

                String nombre = registros.getString("nombre");
                String apellido = registros.getString("apellido");
                String carrera = registros.getString("carrera");

                int edad = registros.getInt("edad");
                double promedio = registros.getDouble("promedio");

                Estudiante estudiante = new Estudiante(id, nombre, apellido, carrera, edad, promedio);
                lista.add(estudiante);
            }
        }

        return lista;
    }
}
