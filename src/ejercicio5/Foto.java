package ejercicio5;

import java.util.ArrayList;
import java.util.List;

public class Foto {
    private int id;
    private String url;
    private String descripcion;
    private String fechaSubida;
    private Usuario usuario;
    private List<Comentario> comentarios = new ArrayList<>();
    private List<Etiqueta> etiquetas = new ArrayList<>();
    private List<Usuario> likes = new ArrayList<>();

    public Foto(int id, String url, String descripcion, String fechaSubida, Usuario usuario) {
        this.id = id;
        this.url = url;
        this.descripcion = descripcion;
        this.fechaSubida = fechaSubida;
        this.usuario = usuario;
    }

    public List<Usuario> getLikes() { return likes; }
    public List<Comentario> getComentarios() { return comentarios; }
    public List<Etiqueta> getEtiquetas() { return etiquetas; }

    @Override
    public String toString() {
        return "Foto{id=" + id + ", url='" + url + "', descripcion='" + descripcion +
                "', usuario=" + usuario.getNombreUsuario() + "}";
    }
}
