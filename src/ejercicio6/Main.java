// Archivo: Main.java
package ejercicio6;

public class Main {
    public static void main(String[] args) {
        Categoria categoria = new Categoria();
        categoria.setId(1);
        categoria.setNombre("Electrónica");

        ProductoElectronico laptop = new ProductoElectronico();
        laptop.setId(101);
        laptop.setNombre("Laptop");
        laptop.setDescripcion("Laptop gamer 16GB RAM");
        laptop.setSerialNumber("ABC123XYZ");
        laptop.setGarantia(24);
        laptop.setCategoria(categoria);

        Ubicacion ubicacion = new Ubicacion();
        ubicacion.setId(201);
        ubicacion.setNombrePasillo("Pasillo A");
        ubicacion.setNumeroEstanteria(5);

        Inventario inventario = new Inventario();
        inventario.setProducto(laptop);
        inventario.setUbicacion(ubicacion);
        inventario.setCantidad(10);
        inventario.setFechaUltimaActualizacion("2025-09-02");

        MovimientoInventario movimiento = new MovimientoInventario();
        movimiento.setId(301);
        movimiento.setFecha("2025-09-02");
        movimiento.setTipoMovimiento("Salida");
        movimiento.setCantidad(1);
        movimiento.setProducto(laptop);

        System.out.println("Producto: " + laptop.getNombre() + " | Stock: " + inventario.getCantidad() +
                " | Movimiento: " + movimiento.getTipoMovimiento());
    }
}
