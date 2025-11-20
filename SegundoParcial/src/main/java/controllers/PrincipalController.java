package controllers;

import exceptions.NumeroSerieDuplicadoException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Inventario;
import models.Robot;
import utils.ServicioJSON;

import java.io.IOException;
import java.util.Optional;

public class PrincipalController {

    @FXML
    private ListView<Robot> listViewRobots;

    @FXML
    public void initialize() {
        refrescarLista();
    }

    @FXML
    private void agregar(ActionEvent e) {
        abrirFormulario(null);
    }

    @FXML
    private void modificar(ActionEvent e) {
        Robot sel = listViewRobots.getSelectionModel().getSelectedItem();
        if (sel != null) abrirFormulario(sel);
    }

    @FXML
    private void eliminar(ActionEvent e) {
        Robot sel = listViewRobots.getSelectionModel().getSelectedItem();
        if (sel == null) return;

        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Confirmar eliminación");
        alerta.setHeaderText("Eliminar robot seleccionado?");
        alerta.setContentText(sel.toString());

        Optional<ButtonType> res = alerta.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            Inventario.getInstancia().eliminar(sel);
            refrescarLista();
            guardarDatos();
        }
    }

    @FXML
    private void verBajaEnergia(ActionEvent e) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/bajaenergia.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Robots con baja energía");
            stage.setScene(new Scene(root));
            stage.showAndWait();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private void abrirFormulario(Robot robot) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formulario.fxml"));
            Parent root = loader.load();
            FormularioController ctrl = loader.getController();
            ctrl.setRobotOriginal(robot);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(robot == null ? "Agregar Robot" : "Modificar Robot");
            stage.setScene(new Scene(root));
            stage.showAndWait();

            // después de cerrar
            refrescarLista();
            guardarDatos();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void guardarDatos() {
        ServicioJSON.guardar(Inventario.getInstancia().getRobots(), "robots.json");
    }

    private void refrescarLista() {
        listViewRobots.getItems().clear();
        listViewRobots.getItems().addAll(Inventario.getInstancia().getRobots());
    }
}
