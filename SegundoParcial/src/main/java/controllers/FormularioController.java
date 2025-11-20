package controllers;

import exceptions.EnergiaFueraDeRangoException;
import exceptions.NumeroSerieDuplicadoException;
import exceptions.NumeroSerieInvalidoException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import models.Inventario;
import models.Robot;
import models.RobotDomestico;
import models.RobotIndustrial;

public class FormularioController {

    @FXML private ChoiceBox<String> cbTipo;
    @FXML private TextField txtNombre;
    @FXML private TextField txtEnergia;
    @FXML private TextField txtSerie;
    @FXML private Label lblExtra;
    @FXML private TextField txtExtra;
    @FXML private Button btnAceptar;
    @FXML private Button btnCancelar;

    private Robot robotOriginal; // null = alta

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Domestico", "Industrial");
        cbTipo.setValue("Domestico");
        cbTipo.setOnAction(e -> actualizarEtiqueta());
        actualizarEtiqueta();
    }

    public void setRobotOriginal(Robot r) {
        this.robotOriginal = r;
        if (r != null) {
            txtSerie.setText(String.valueOf(r.getNumeroSerie()));
            txtSerie.setDisable(true);
            txtNombre.setText(r.getNombre());
            txtEnergia.setText(String.valueOf(r.getNivelEnergia()));
            if (r instanceof RobotDomestico) {
                RobotDomestico d = (RobotDomestico) r;
                cbTipo.setValue("Domestico");
                txtExtra.setText(String.valueOf(d.getTareasDomesticas()));
            } else if (r instanceof RobotIndustrial) {
                RobotIndustrial i = (RobotIndustrial) r;
                cbTipo.setValue("Industrial");
                txtExtra.setText(String.valueOf(i.getCapacidadCargaKg()));
            }
            actualizarEtiqueta();
        }
    }

    private void actualizarEtiqueta() {
        if ("Domestico".equals(cbTipo.getValue())) {
            lblExtra.setText("Tareas domésticas:");
        } else {
            lblExtra.setText("Capacidad carga (kg):");
        }
    }

    public void aceptar() {
        try {
            long serie = Long.parseLong(txtSerie.getText());
            String nombre = txtNombre.getText();
            int energia = Integer.parseInt(txtEnergia.getText());
            String tipo = cbTipo.getValue();

            // validaciones
            if (energia < 0 || energia > 100) throw new EnergiaFueraDeRangoException("Nivel de energía debe ser 0..100");
            if (serie <= 0) throw new NumeroSerieInvalidoException("Número de serie debe ser positivo");
            if (robotOriginal == null && Inventario.getInstancia().existeSerie(serie))
                throw new NumeroSerieDuplicadoException("Número de serie duplicado");

            Robot robotNuevo;
            if ("Domestico".equals(tipo)) {
                int tareas = Integer.parseInt(txtExtra.getText());
                robotNuevo = new RobotDomestico(nombre, energia, serie, tareas);
            } else {
                double carga = Double.parseDouble(txtExtra.getText());
                robotNuevo = new RobotIndustrial(nombre, energia, serie, carga);
            }

            if (robotOriginal == null) {
                Inventario.getInstancia().agregar(robotNuevo);
            } else {
                Inventario.getInstancia().modificar(robotOriginal, robotNuevo);
            }

            cerrar();
        } catch (NumberFormatException ex) {
            mostrarAlerta("Formato numérico inválido.");
        } catch (EnergiaFueraDeRangoException | NumeroSerieDuplicadoException | NumeroSerieInvalidoException ex) {
            mostrarAlerta(ex.getMessage());
        } catch (Exception ex) {
            ex.printStackTrace();
            mostrarAlerta("Error inesperado.");
        }
    }

    public void cancelar() {
        robotOriginal = null;
        cerrar();
    }

    private void cerrar() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
