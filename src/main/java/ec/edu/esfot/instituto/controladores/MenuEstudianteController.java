package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.Sesion;

import javafx.fxml.FXML;

import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.IOException;

public class MenuEstudianteController {

    @FXML
    private Label lblBienvenida;

    @FXML
    private Label lblPerfil;

    @FXML
    private Label lblMensaje;

    @FXML
    private Button btnNotas;


    @FXML
    private void initialize() {

        if (!Sesion.esEstudiante()) {
            lblBienvenida.setText("Acceso denegado");
            btnNotas.setDisable(true);
            return;
        }

        lblBienvenida.setText(
                "Bienvenido, " + Sesion.getUsuario().getNombre()
        );

        lblPerfil.setText(
                "Perfil: " + Sesion.getUsuario().getPerfil()
        );
    }


    @FXML
    private void consultarNotas() {

        if (!Sesion.esEstudiante()) {
            lblMensaje.setText("Acceso denegado");
            return;
        }

        try {
            HelloApplication.cambiarVista(
                    lblBienvenida,
                    "notas-view.fxml",
                    "Mis calificaciones",
                    800, 500
            );
        } catch (IOException e) {
            lblMensaje.setText("Error al abrir la pantalla");
            System.out.println(e.getMessage());
        }
    }


    @FXML
    private void cerrarSesion() {

        Sesion.cerrar();

        try {
            HelloApplication.cambiarVista(
                    lblBienvenida,
                    "login-view.fxml",
                    " L O G I N",
                    400, 450
            );
        } catch (IOException e) {
            lblMensaje.setText("Error al abrir el inicio de sesión");
            System.out.println(e.getMessage());
        }
    }
}
