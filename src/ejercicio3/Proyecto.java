package ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Proyecto {
    private int id;
    private String nombre;
    private String descripcion;
    private Usuario propietario;
    private List<Tarea> tareas = new ArrayList<>();

    public Proyecto(int id, String nombre, String descripcion, Usuario propietario) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.propietario = propietario;
    }

    public List<Tarea> getTareas() { return tareas; }

    @Override
    public String toString() {
        return "Proyecto{id=" + id + ", nombre='" + nombre + "', propietario=" + propietario + "}";
    }
}
