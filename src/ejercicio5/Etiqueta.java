package ejercicio5;

public class Etiqueta {
    private int id;
    private Usuario usuario;
    private Foto foto;

    public Etiqueta(int id, Usuario usuario, Foto foto) {
        this.id = id;
        this.usuario = usuario;
        this.foto = foto;
    }

    @Override
    public String toString() {
        return "Etiqueta{id=" + id + ", usuario=" + usuario.getNombreUsuario() + "}";
    }
}
