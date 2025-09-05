package ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Tarea {
    private int id;
    private String titulo;
    private String descripcion;
    private String fechaLimite;
    private EstadoTarea estado;
    private Proyecto proyecto;
    private Usuario asignado;
    private List<Subtarea> subtareas = new ArrayList<>();

    public Tarea(int id, String titulo, String descripcion, String fechaLimite,
                 EstadoTarea estado, Proyecto proyecto, Usuario asignado) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaLimite = fechaLimite;
        this.estado = estado;
        this.proyecto = proyecto;
        this.asignado = asignado;
    }

    public List<Subtarea> getSubtareas() { return subtareas; }

    @Override
    public String toString() {
        return "Tarea{id=" + id + ", titulo='" + titulo + "', estado=" + estado +
                ", asignado=" + (asignado != null ? asignado : "Nadie") + "}";
    }
}
