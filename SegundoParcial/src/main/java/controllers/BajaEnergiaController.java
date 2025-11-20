package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import models.Robot;
import models.Inventario;
import utils.ServicioCSV;

import java.util.List;

public class BajaEnergiaController {

    @FXML private ListView<Robot> listViewBaja;

    @FXML
    public void initialize() {
        List<Robot> bajos = Inventario.getInstancia().getRobotsConEnergiaBaja();
        listViewBaja.getItems().setAll(bajos);
    }

    @FXML
    private void guardarCSV() {
        List<Robot> bajos = Inventario.getInstancia().getRobotsConEnergiaBaja();
        ServicioCSV.guardar("robots_baja_energia.csv", bajos);
    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) listViewBaja.getScene().getWindow();
        stage.close();
    }
}
