package models;

public class RobotIndustrial extends Robot {

    private double capacidadCargaKg;

    public RobotIndustrial(String nombre, int energia, long numeroSerie, double carga) {
        super(numeroSerie, nombre, energia);
        this.capacidadCargaKg = carga;
    }

    public double getCapacidadCargaKg() { return capacidadCargaKg; }

    @Override
    public String getTipo() {
        return "Industrial";
    }
}
