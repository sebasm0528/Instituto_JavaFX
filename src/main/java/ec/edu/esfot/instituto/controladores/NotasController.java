package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.NotaDAO;
import ec.edu.esfot.instituto.modelos.Nota;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.sql.SQLException;

public class NotasController {

    @FXML
    private Label lblTitulo;

    @FXML
    private TableView<Nota> tablaNotas;

    @FXML
    private TableColumn<Nota, String> colEstudiante;

    @FXML
    private TableColumn<Nota, String> colAsignatura;

    @FXML
    private TableColumn<Nota, Double> colCalificacion;

    @FXML
    private Label resultado;

    private NotaDAO dao = new NotaDAO();


    @FXML
    private void initialize() {

        colEstudiante.setCellValueFactory(new PropertyValueFactory<>("nombreEstudiante"));
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("nombreAsignatura"));
        colCalificacion.setCellValueFactory(new PropertyValueFactory<>("calificacion"));

        colCalificacion.setCellFactory(columna -> new TableCell<>() {
            @Override
            protected void updateItem(Double valor, boolean vacio) {
                super.updateItem(valor, vacio);
                setText(vacio || valor == null ? null : String.format("%.2f", valor));
            }
        });

        cargarNotas();
    }


    private void cargarNotas() {

        try {
            ObservableList<Nota> lista;

            if (Sesion.esEstudiante()) {
                colEstudiante.setVisible(false);
                lblTitulo.setText("Mis calificaciones");
                lista = FXCollections.observableArrayList(dao.consultarNotasEstudiante(Sesion.getUsuario().getEstudianteId()));

            } else if (Sesion.esProfesor()) {
                lblTitulo.setText("Consulta de calificaciones");
                lista = FXCollections.observableArrayList(dao.consultarNotas(Sesion.getUsuario().getId()));

            } else {
                resultado.setText("Acceso denegado");
                return;
            }

            tablaNotas.setItems(lista);
            resultado.setText("Calificaciones encontradas: " + lista.size());

        } catch (SecurityException e) {
            resultado.setText("Acceso denegado");

        } catch (SQLException e) {
            resultado.setText("Error al consultar la base de datos");
            System.out.println(e.getMessage());
        }
    }


    @FXML
    private void volver() {

        if (!Sesion.esEstudiante() && !Sesion.esProfesor()) {
            resultado.setText("Acceso denegado");
            return;
        }

        try {
            if (Sesion.esProfesor()) {
                HelloApplication.cambiarVista(
                        tablaNotas,
                        "profesor-menu-view.fxml",
                        "Menú del profesor",
                        500, 450
                );
            } else {
                HelloApplication.cambiarVista(
                        tablaNotas,
                        "estudiante-menu-view.fxml",
                        "Menú del estudiante",
                        500, 400
                );
            }
        } catch (IOException e) {
            resultado.setText("Error al abrir el menú");
            System.out.println(e.getMessage());
        }
    }
}
