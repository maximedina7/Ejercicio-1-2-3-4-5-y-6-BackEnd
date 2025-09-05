package ejercicio4;

public class Clase {
    private int id;
    private String nombre;
    private String tipo;

    public Clase(int id, String nombre, String tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Clase{id=" + id + ", nombre='" + nombre + "', tipo='" + tipo + "'}";
    }
}
