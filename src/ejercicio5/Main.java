package ejercicio5;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Ejercicio 5: Red Social de Fotógrafos ===");

        Usuario ana = new Usuario(1, "ana_photos", "Apasionada por la fotografía");
        Usuario juan = new Usuario(2, "juan_lens", "Fotógrafo profesional");
        Usuario lucas = new Usuario(3, "lucas_snap", "Amante de la naturaleza");

        ana.seguir(juan);
        ana.seguir(lucas);

        Foto foto1 = new Foto(101, "foto1.jpg", "Atardecer en la playa", "2025-09-01", juan);
        juan.subirFoto(foto1);

        Comentario comentario1 = new Comentario(201, "¡Hermosa foto!", "2025-09-02", ana, foto1);
        foto1.getComentarios().add(comentario1);

        Etiqueta etiqueta1 = new Etiqueta(301, lucas, foto1);
        foto1.getEtiquetas().add(etiqueta1);

        ana.darLike(foto1);

        System.out.println(juan);
        System.out.println(foto1);
        System.out.println("Comentarios:");
        for (Comentario c : foto1.getComentarios()) {
            System.out.println(" - " + c);
        }
        System.out.println("Etiquetas:");
        for (Etiqueta e : foto1.getEtiquetas()) {
            System.out.println(" - " + e);
        }
        System.out.println("Likes: " + foto1.getLikes().size());
    }
}
