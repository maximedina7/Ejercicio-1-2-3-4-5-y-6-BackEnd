package ejercicio1;

public class Usuario {
    private int id;
    private String nombre;
    private String email;
    private Suscripcion suscripcion;

    public Usuario(int id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public void setSuscripcion(Suscripcion suscripcion) { this.suscripcion = suscripcion; }
    public Suscripcion getSuscripcion() { return suscripcion; }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nombre='" + nombre + "', email='" + email + "'}";
    }
}
