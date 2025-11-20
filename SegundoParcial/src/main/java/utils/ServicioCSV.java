package utils;

import models.Robot;
import models.RobotDomestico;
import models.RobotIndustrial;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ServicioCSV {

    public static void guardar(String archivo, List<Robot> lista) {
        try (FileWriter fw = new FileWriter(archivo)) {
            // cabecera
            fw.write("Tipo;Serie;Nombre;Energia;Extra\n");
            for (Robot r : lista) {
                if (r instanceof RobotDomestico) {
                    RobotDomestico d = (RobotDomestico) r;
                    fw.write(String.format("Domestico;%d;%s;%d;%d\n",
                            d.getNumeroSerie(), d.getNombre(), d.getNivelEnergia(), d.getTareasDomesticas()));
                } else if (r instanceof RobotIndustrial) {
                    RobotIndustrial i = (RobotIndustrial) r;
                    fw.write(String.format("Industrial;%d;%s;%d;%.2f\n",
                            i.getNumeroSerie(), i.getNombre(), i.getNivelEnergia(), i.getCapacidadCargaKg()));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
