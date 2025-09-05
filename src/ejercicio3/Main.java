package ejercicio3;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 3: Gestión de Tareas Colaborativas ===");

        Usuario juan = new Usuario(1, "Juan");
        Proyecto proyecto = new Proyecto(10, "App Colaborativa", "Gestión de tareas en equipo", juan);

        Tarea tarea = new Tarea(100, "Diseñar login", "Pantalla de inicio de sesión",
                "2025-09-10", EstadoTarea.EN_PROGRESO, proyecto, juan);

        Subtarea subtarea = new Subtarea(200, "Pantalla inicial", EstadoTarea.PENDIENTE, tarea);

        tarea.getSubtareas().add(subtarea);
        proyecto.getTareas().add(tarea);

        System.out.println(proyecto);
        System.out.println("Tareas del proyecto:");
        for (Tarea t : proyecto.getTareas()) {
            System.out.println(" - " + t);
            for (Subtarea s : t.getSubtareas()) {
                System.out.println("    * Subtarea: " + s);
            }
        }
    }
}
