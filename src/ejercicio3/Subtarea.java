package ejercicio3;

public class Subtarea {
    private int id;
    private String titulo;
    private EstadoTarea estado;
    private Tarea padre;

    public Subtarea(int id, String titulo, EstadoTarea estado, Tarea padre) {
        this.id = id;
        this.titulo = titulo;
        this.estado = estado;
        this.padre = padre;
    }

    @Override
    public String toString() {
        return "Subtarea{id=" + id + ", titulo='" + titulo + "', estado=" + estado + "}";
    }
}
