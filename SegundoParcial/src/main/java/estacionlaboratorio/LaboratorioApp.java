package estacionlaboratorio;

import controllers.PrincipalController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.Inventario;
import utils.ServicioJSON;

public class LaboratorioApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // Cargar datos al iniciar
        Inventario.getInstancia().setRobots(ServicioJSON.cargar("robots.json"));

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/principal.fxml"));
        Parent root = loader.load();
        PrincipalController ctrl = loader.getController();

        stage.setTitle("Gestión de Robots - Laboratorio");
        stage.setScene(new Scene(root));
        // Guardar al cerrar
        stage.setOnCloseRequest(e -> ctrl.guardarDatos());
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
