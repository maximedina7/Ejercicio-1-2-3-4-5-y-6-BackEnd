package ejercicio4;

public class Socio {
    private int id;
    private String nombre;
    private String email;

    public Socio(int id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Socio{id=" + id + ", nombre='" + nombre + "', email='" + email + "'}";
    }
}
