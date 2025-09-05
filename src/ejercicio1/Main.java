package ejercicio1;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 1: Plataforma de Streaming ===");

        Usuario usuario = new Usuario(1, "Maxi", "maxi@email.com");
        Plan plan = new Plan(1, "Premium", 15.99);
        plan.getServicios().add(new Servicio(1, "HD", "Contenido en alta definición"));
        plan.getServicios().add(new Servicio(2, "Offline", "Descarga de contenidos"));

        Suscripcion suscripcion = new Suscripcion(1, "2025-09-01", EstadoSuscripcion.ACTIVA, usuario, plan);
        usuario.setSuscripcion(suscripcion);

        System.out.println(usuario);
        System.out.println(plan);
        System.out.println("Servicios incluidos:");
        for (Servicio s : plan.getServicios()) {
            System.out.println(" - " + s);
        }
        System.out.println(suscripcion);
    }
}
