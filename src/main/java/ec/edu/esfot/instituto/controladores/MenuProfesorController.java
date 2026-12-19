package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.Sesion;

import javafx.fxml.FXML;

import javafx.scene.control.Label;

import java.io.IOException;

public class MenuProfesorController {

    @FXML
    private Label lblBienvenida;

    @FXML
    private Label lblPerfil;

    @FXML
    private Label lblMensaje;


    @FXML
    private void initialize() {

        if (!Sesion.esProfesor()) {
            lblBienvenida.setText("Acceso denegado");
            return;
        }

        lblBienvenida.setText("Bienvenido, " + Sesion.getUsuario().getNombre());
        lblPerfil.setText("Perfil: " + Sesion.getUsuario().getPerfil());
    }


    @FXML
    private void abrirEstudiantes() {
        abrir("estudiantes-view.fxml",
                "Estudiantes", 800, 500);
    }

    @FXML
    private void abrirAsignaturas() {
        abrir("asignaturas-view.fxml",
                "Asignaturas", 800, 500);
    }

    @FXML
    private void abrirRegistrarNota() {
        abrir("registrar-nota-view.fxml",
                "Registrar calificación", 450, 480);
    }

    @FXML
    private void abrirNotas() {
        abrir("notas-view.fxml",
                "Calificaciones", 800, 500);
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


    private void abrir(String archivo, String titulo, int ancho, int alto) {

        if (!Sesion.esProfesor()) {
            lblMensaje.setText("Acceso denegado");
            return;
        }

        try {
            HelloApplication.cambiarVista(
                    lblBienvenida, archivo, titulo, ancho, alto
            );
        } catch (IOException e) {
            lblMensaje.setText("Error al abrir la pantalla");
            System.out.println(e.getMessage());
        }
    }
}
