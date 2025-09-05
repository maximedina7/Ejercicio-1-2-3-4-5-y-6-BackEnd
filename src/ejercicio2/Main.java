package ejercicio2;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 2: Carrito de Compras ===");

        Cliente cliente = new Cliente(1, "Ana", "Calle 123", "ana@email.com");
        Producto laptop = new Producto(1, "Laptop Gamer", 1200.0, "Electrónica");
        Producto mouse = new Producto(2, "Mouse Inalámbrico", 25.0, "Accesorios");

        ItemOrden item1 = new ItemOrden(laptop, 2);
        ItemOrden item2 = new ItemOrden(mouse, 1);

        Orden orden = new Orden(1001, "2025-09-02", "Pendiente", cliente);
        orden.getItems().add(item1);
        orden.getItems().add(item2);

        System.out.println(cliente);
        System.out.println(orden);
        System.out.println("Productos:");
        for (ItemOrden i : orden.getItems()) {
            System.out.println(" - " + i);
        }
    }
}
