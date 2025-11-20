package models;

public class RobotDomestico extends Robot {

    private int tareasDomesticas;

    public RobotDomestico(String nombre, int energia, long numeroSerie, int tareas) {
        super(numeroSerie, nombre, energia);
        this.tareasDomesticas = tareas;
    }

    public int getTareasDomesticas() { return tareasDomesticas; }

    @Override
    public String getTipo() {
        return "Domestico";
    }
}
