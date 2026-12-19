package ec.edu.esfot.instituto;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-view.fxml"));
        Scene escena = new Scene(fxmlLoader.load(), 400, 450);

        stage.setTitle(" L O G I N");
        stage.setScene(escena);
        stage.show();
    }


    public static void cambiarVista(Node nodo, String archivo, String titulo, int ancho, int alto) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(archivo));

        Scene escena = new Scene(loader.load(), ancho, alto);
        Stage ventana = (Stage) nodo.getScene().getWindow();

        ventana.setTitle(titulo);
        ventana.setScene(escena);
        ventana.centerOnScreen();
    }
}
