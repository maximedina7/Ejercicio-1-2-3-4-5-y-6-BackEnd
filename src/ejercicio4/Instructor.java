package ejercicio4;

public class Instructor {
    private int id;
    private String nombre;
    private String especialidad;

    public Instructor(int id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Instructor{id=" + id + ", nombre='" + nombre + "', especialidad='" + especialidad + "'}";
    }
}
