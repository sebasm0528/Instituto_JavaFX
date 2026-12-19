package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.HelloApplication;
import ec.edu.esfot.instituto.Sesion;
import ec.edu.esfot.instituto.dao.AsignaturaDAO;
import ec.edu.esfot.instituto.modelos.Asignatura;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.sql.SQLException;

public class AsignaturasController {

    @FXML
    private TableView<Asignatura> tablaAsignaturas;

    @FXML
    private TableColumn<Asignatura, Integer> colId;

    @FXML
    private TableColumn<Asignatura, String> colNombre;

    @FXML
    private TableColumn<Asignatura, Integer> colCreditos;

    @FXML
    private Label resultado;
    private AsignaturaDAO dao = new AsignaturaDAO();


    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCreditos.setCellValueFactory(new PropertyValueFactory<>("creditos"));

        cargarAsignaturas();
    }


    private void cargarAsignaturas() {

        if (!Sesion.esProfesor()) {
            resultado.setText("Acceso denegado");
            return;
        }

        try {
            ObservableList<Asignatura> lista = FXCollections.observableArrayList(dao.consultarAsignaturas(Sesion.getUsuario().getId()));
            tablaAsignaturas.setItems(lista);
            resultado.setText("Asignaturas encontradas: " + lista.size());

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
                    tablaAsignaturas,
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
