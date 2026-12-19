package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.AsignaturaDAO;
import ec.edu.esfot.instituto.dao.EstudianteDAO;
import ec.edu.esfot.instituto.dao.NotaDAO;
import ec.edu.esfot.instituto.modelos.Asignatura;
import ec.edu.esfot.instituto.modelos.Estudiante;
import ec.edu.esfot.instituto.modelos.Nota;

import javafx.collections.FXCollections;

import javafx.fxml.FXML;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class RegistrarNotaController {

    @FXML
    private ComboBox<Estudiante> cmbEstudiantes;

    @FXML
    private ComboBox<Asignatura> cmbAsignaturas;

    @FXML
    private TextField txtCalificacion;

    @FXML
    private Label lblResultado;

    private EstudianteDAO estudianteDAO = new EstudianteDAO();
    private AsignaturaDAO asignaturaDAO = new AsignaturaDAO();
    private NotaDAO notaDAO = new NotaDAO();


    @FXML
    private void initialize() {

        if (!Sesion.esProfesor()) {
            mostrarError("Acceso denegado");
            return;
        }

        try {
            int profesorId = Sesion.getUsuario().getId();
            cmbEstudiantes.setItems(FXCollections.observableArrayList(estudianteDAO.consultarEstudiantes(profesorId)));
            cmbAsignaturas.setItems(FXCollections.observableArrayList(asignaturaDAO.consultarAsignaturas(profesorId)));

        } catch (SecurityException e) {
            mostrarError("Acceso denegado");

        } catch (SQLException e) {
            mostrarError("Error al consultar la base de datos");
            System.out.println(e.getMessage());
        }
    }


    @FXML
    private void registrar() {

        if (!Sesion.esProfesor()) {
            mostrarError("Acceso denegado");
            return;
        }

        Estudiante estudiante = cmbEstudiantes.getSelectionModel().getSelectedItem();
        Asignatura asignatura = cmbAsignaturas.getSelectionModel().getSelectedItem();

        if (estudiante == null) {
            mostrarError("Seleccione un estudiante");
            return;
        }

        if (asignatura == null) {
            mostrarError("Seleccione una asignatura");
            return;
        }

        String texto = txtCalificacion.getText().trim();

        if (texto.isEmpty()) {
            mostrarError("Ingrese la calificación");
            return;
        }

        double calificacion;

        try {
            calificacion = new BigDecimal(texto.replace(',', '.'))
                    .doubleValue();
        } catch (NumberFormatException e) {
            mostrarError("La calificación debe ser numérica");
            return;
        }

        if (!Double.isFinite(calificacion)
                || calificacion < 0 || calificacion > 10) {
            mostrarError("La calificación debe estar entre 0 y 10");
            return;
        }

        try {
            if (notaDAO.existeNota(estudiante.getId(), asignatura.getId())) {
                mostrarError("Ya existe una nota para ese " + "estudiante y asignatura");
                return;
            }

            Nota nota = new Nota(
                    0,
                    estudiante.getId(),
                    asignatura.getId(),
                    Sesion.getUsuario().getId(),
                    calificacion,
                    null,
                    null
            );

            if (notaDAO.insertar(nota) == 1) {
                lblResultado.setStyle("-fx-text-fill: green;");
                lblResultado.setText("Calificación registrada");

                limpiarCampos();
            }

        } catch (SecurityException e) {
            mostrarError("Acceso denegado");

        } catch (SQLIntegrityConstraintViolationException e) {
            mostrarError("Error: la nota ya existe " + "o los datos no son válidos");
            System.out.println(e.getMessage());

        } catch (SQLException e) {
            mostrarError("No se pudo registrar la calificación");
            System.out.println(e.getMessage());
        }
    }


    @FXML
    private void limpiar() {
        limpiarCampos();
        lblResultado.setText("");
    }


    @FXML
    private void volver() {
        try {
            HelloApplication.cambiarVista(
                    txtCalificacion,
                    "profesor-menu-view.fxml",
                    "Menú del profesor",
                    500, 450
            );
        } catch (IOException e) {
            mostrarError("Error al abrir el menú");
            System.out.println(e.getMessage());
        }
    }


    private void limpiarCampos() {
        cmbEstudiantes.getSelectionModel().clearSelection();
        cmbAsignaturas.getSelectionModel().clearSelection();
        txtCalificacion.clear();
    }


    private void mostrarError(String mensaje) {
        lblResultado.setStyle("-fx-text-fill: red;");
        lblResultado.setText(mensaje);
    }
}
