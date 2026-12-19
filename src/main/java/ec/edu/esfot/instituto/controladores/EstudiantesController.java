package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.EstudianteDAO;
import ec.edu.esfot.instituto.modelos.Estudiante;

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

public class EstudiantesController {

    @FXML
    private TableView<Estudiante> tablaEstudiantes;

    @FXML
    private TableColumn<Estudiante, Integer> colId;

    @FXML
    private TableColumn<Estudiante, String> colNombre;

    @FXML
    private TableColumn<Estudiante, String> colApellido;

    @FXML
    private TableColumn<Estudiante, String> colCarrera;

    @FXML
    private TableColumn<Estudiante, Integer> colEdad;

    @FXML
    private TableColumn<Estudiante, Double> colPromedio;

    @FXML
    private Label resultado;
    private EstudianteDAO dao = new EstudianteDAO();


    @FXML
    private void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colCarrera.setCellValueFactory(new PropertyValueFactory<>("carrera"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colPromedio.setCellValueFactory(new PropertyValueFactory<>("promedio"));

        colPromedio.setCellFactory(columna -> new TableCell<>() {
            @Override
            protected void updateItem(Double valor, boolean vacio) {
                super.updateItem(valor, vacio);
                setText(vacio || valor == null ? null : String.format("%.2f", valor));
            }
        });

        cargarEstudiantes();
    }


    private void cargarEstudiantes() {

        if (!Sesion.esProfesor()) {
            resultado.setText("Acceso denegado");
            return;
        }

        try {
            ObservableList<Estudiante> lista = FXCollections.observableArrayList(dao.consultarEstudiantes(Sesion.getUsuario().getId()));

            tablaEstudiantes.setItems(lista);
            resultado.setText("Estudiantes encontrados: " + lista.size());

        } catch (SecurityException e) {
            resultado.setText("Acceso denegado");

        } catch (SQLException e) {
            resultado.setText("Error al consultar la base de datos");
            System.out.println(e.getMessage());
        }
    }


    @FXML
    private void volver() {
        try {
            HelloApplication.cambiarVista(
                    tablaEstudiantes,
                    "profesor-menu-view.fxml",
                    "Menú del profesor",
                    500, 450
            );
        } catch (IOException e) {
            resultado.setText("Error al abrir el menú");
            System.out.println(e.getMessage());
        }
    }
}
