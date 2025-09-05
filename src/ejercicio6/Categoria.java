// Archivo: Categoria.java
package ejercicio6;

import java.util.List;

public class Categoria {
    private int id;
    private String nombre;
    private List<Producto> productos;

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<Producto> getProductos() { return productos; }
    public void setProductos(List<Producto> productos) { this.productos = productos; }
}
