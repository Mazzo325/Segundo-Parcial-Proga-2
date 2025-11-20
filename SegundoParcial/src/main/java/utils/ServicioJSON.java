package utils;

import com.google.gson.*;
import models.Robot;
import models.RobotDomestico;
import models.RobotIndustrial;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Guardado/lectura sencillo usando Gson.
 * Cada elemento JSON debe tener un campo "tipo" con valor "Domestico" o "Industrial".
 */
public class ServicioJSON {

    public static void guardar(List<Robot> lista, String archivo) {
        try (Writer w = new FileWriter(archivo)) {
            JsonArray arr = new JsonArray();
            Gson gson = new Gson();
            for (Robot r : lista) {
                JsonObject obj = (JsonObject) gson.toJsonTree(r);
                obj.addProperty("tipo", r.getTipo());
                arr.add(obj);
            }
            gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(arr, w);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Robot> cargar(String archivo) {
        List<Robot> res = new ArrayList<>();
        try (Reader r = new FileReader(archivo)) {
            JsonElement root = JsonParser.parseReader(r);
            if (!root.isJsonArray()) return res;
            JsonArray arr = root.getAsJsonArray();
            Gson gson = new Gson();
            for (JsonElement el : arr) {
                JsonObject obj = el.getAsJsonObject();
                String tipo = obj.has("tipo") ? obj.get("tipo").getAsString() : "";
                if ("Domestico".equalsIgnoreCase(tipo)) {
                    RobotDomestico rd = gson.fromJson(obj, RobotDomestico.class);
                    res.add(rd);
                } else if ("Industrial".equalsIgnoreCase(tipo)) {
                    RobotIndustrial ri = gson.fromJson(obj, RobotIndustrial.class);
                    res.add(ri);
                } else {
                    // si no tiene tipo, omitimos o podríamos intentar inferir
                }
            }
        } catch (FileNotFoundException e) {
            // archivo no existe -> devolver lista vacía
        } catch (Exception e) {
            e.printStackTrace();
        }
        return res;
    }
}
