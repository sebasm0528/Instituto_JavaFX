package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.UsuarioDAO;
import ec.edu.esfot.instituto.modelos.Usuario;

import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMensaje;

    private UsuarioDAO dao = new UsuarioDAO();


    @FXML
    private void ingresar() {

        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();

        if (usuario.isBlank() || password.isBlank()) {
            lblMensaje.setText("Debe ingresar usuario y contraseña");
            return;
        }

        try {
            Usuario autenticado = dao.autenticar(usuario, password);

            if (autenticado == null) {
                lblMensaje.setText("Usuario o contraseña incorrectos");
                return;
            }

            Sesion.iniciar(autenticado);

            if (autenticado.getPerfil().equals("PROFESOR")) {
                HelloApplication.cambiarVista(
                        txtUsuario,
                        "profesor-menu-view.fxml",
                        "Menú del profesor",
                        500, 450
                );
            } else {
                HelloApplication.cambiarVista(
                        txtUsuario,
                        "estudiante-menu-view.fxml",
                        "Menú del estudiante",
                        500, 400
                );
            }

        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con MySQL");
            System.out.println(e.getMessage());

        } catch (IOException e) {
            Sesion.cerrar();
            lblMensaje.setText("Error al abrir la pantalla");
            System.out.println(e.getMessage());
        }
    }


    @FXML
    private void limpiar() {
        txtUsuario.clear();
        txtPassword.clear();
        lblMensaje.setText("");
        txtUsuario.requestFocus();
    }
}
