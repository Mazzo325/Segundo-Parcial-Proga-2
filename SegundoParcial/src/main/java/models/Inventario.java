package models;

import exceptions.EnergiaFueraDeRangoException;
import exceptions.NumeroSerieDuplicadoException;
import exceptions.NumeroSerieInvalidoException;

import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private static Inventario instancia = new Inventario();
    private List<Robot> robots = new ArrayList<>();

    private Inventario() {}

    public static Inventario getInstancia() {
        return instancia;
    }

    public List<Robot> getRobots() {
        return robots;
    }

    public void setRobots(List<Robot> lista) {
        if (lista != null)
            robots = lista;
        else
            robots = new ArrayList<>();
    }

    /** ALTA de robot */
    public void agregar(Robot r)
            throws NumeroSerieDuplicadoException, NumeroSerieInvalidoException, EnergiaFueraDeRangoException {
        validar(r, true);
        robots.add(r);
    }

    /** MODIFICAR robot */
    public void modificar(Robot original, Robot nuevo) {
        int idx = robots.indexOf(original);
        if (idx >= 0) {
            robots.set(idx, nuevo);
        }
    }

    public void eliminar(Robot r) {
        robots.remove(r);
    }

    public boolean existeSerie(long serie) {
        return robots.stream().anyMatch(r -> r.getNumeroSerie() == serie);
    }

    public List<Robot> getRobotsConEnergiaBaja() {
        List<Robot> res = new ArrayList<>();
        for (Robot r : robots) {
            if (r.getNivelEnergia() < 20) res.add(r);
        }
        return res;
    }

    /** Validaciones solo en ALTA, no en modificacion */
    private void validar(Robot r, boolean esAlta)
            throws NumeroSerieDuplicadoException, NumeroSerieInvalidoException, EnergiaFueraDeRangoException {

        if (r.getNumeroSerie() <= 0)
            throw new NumeroSerieInvalidoException("Número de serie inválido.");

        if (r.getNivelEnergia() < 0 || r.getNivelEnergia() > 100)
            throw new EnergiaFueraDeRangoException("Nivel de energía fuera de rango.");

        if (esAlta && existeSerie(r.getNumeroSerie()))
            throw new NumeroSerieDuplicadoException("Número de serie duplicado.");
    }
}
