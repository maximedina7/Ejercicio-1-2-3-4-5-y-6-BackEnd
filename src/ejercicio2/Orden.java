package ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Orden {
    private int id;
    private String fecha;
    private String estado;
    private Cliente cliente;
    private List<ItemOrden> items = new ArrayList<>();

    public Orden(int id, String fecha, String estado, Cliente cliente) {
        this.id = id;
        this.fecha = fecha;
        this.estado = estado;
        this.cliente = cliente;
    }

    public List<ItemOrden> getItems() { return items; }

    @Override
    public String toString() {
        return "Orden{id=" + id + ", fecha='" + fecha + "', estado='" + estado + "', cliente=" + cliente + "}";
    }
}
