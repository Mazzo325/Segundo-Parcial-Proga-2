package models;

public abstract class Robot {
    private final long numeroSerie;
    private String nombre;
    private int nivelEnergia;

    public Robot(long numeroSerie, String nombre, int nivelEnergia) {
        this.numeroSerie = numeroSerie;
        this.nombre = nombre;
        this.nivelEnergia = nivelEnergia;
    }

    public long getNumeroSerie() { return numeroSerie; }
    public String getNombre() { return nombre; }
    public int getNivelEnergia() { return nivelEnergia; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNivelEnergia(int nivelEnergia) { this.nivelEnergia = nivelEnergia; }

    public abstract String getTipo();

    @Override
    public String toString() {
        return String.format("%s{serie=%d, nombre=%s, energia=%d}", getTipo(), numeroSerie, nombre, nivelEnergia);
    }
}
