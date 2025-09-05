package ejercicio4;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 4: Reservas en Gimnasio ===");

        Socio socio = new Socio(1, "Carlos", "carlos@email.com");
        Instructor instructor = new Instructor(2, "Laura", "Yoga");
        Clase clase = new Clase(3, "Yoga", "Bienestar");
        HorarioClase horario = new HorarioClase(4, "Lunes", "10:00", "11:00", 20, clase, instructor);

        Reserva reserva = new Reserva(5, "2025-09-05", "Confirmada", socio, horario);

        System.out.println(socio);
        System.out.println(instructor);
        System.out.println(clase);
        System.out.println(horario);
        System.out.println(reserva);

        // Simulación de cancelación
        reserva.setEstado("Cancelada");
        System.out.println("Reserva actualizada: " + reserva);
    }
}
