package ec.edu.esfot.instituto.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectorMysql {

    private static final String URL = "jdbc:mysql://localhost:3306/instituto";

    private static final String USUARIO = "root";
    private static final String PASSWORD = "Tu_Contraseña";

    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}
