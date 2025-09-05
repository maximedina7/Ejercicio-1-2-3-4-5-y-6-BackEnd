package ejercicio2;

public class Cliente {
    private int id;
    private String nombre;
    private String direccion;
    private String email;

    public Cliente(int id, String nombre, String direccion, String email) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nombre='" + nombre + "', email='" + email + "'}";
    }
}
