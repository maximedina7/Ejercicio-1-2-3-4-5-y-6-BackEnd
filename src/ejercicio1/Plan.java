package ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Plan {
    private int id;
    private String nombre;
    private double costoMensual;
    private List<Servicio> servicios = new ArrayList<>();

    public Plan(int id, String nombre, double costoMensual) {
        this.id = id;
        this.nombre = nombre;
        this.costoMensual = costoMensual;
    }

    public List<Servicio> getServicios() { return servicios; }

    @Override
    public String toString() {
        return "Plan{id=" + id + ", nombre='" + nombre + "', costoMensual=" + costoMensual + "}";
    }
}
