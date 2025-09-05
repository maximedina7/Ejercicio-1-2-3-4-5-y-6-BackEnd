package ejercicio1;

public class Servicio {
    private int id;
    private String nombre;
    private String descripcion;

    public Servicio(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Servicio{id=" + id + ", nombre='" + nombre + "', descripcion='" + descripcion + "'}";
    }
}
