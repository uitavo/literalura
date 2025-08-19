package alura.literalura.libro;

import alura.literalura.autor.Autor;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity(name = "Libro")
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;

    @OneToMany(mappedBy = "libro", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Autor> autores = new ArrayList<>();

    private String idioma;
    private Integer descargas;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<Autor> getAutores() {
        return autores;
    }




    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getDescargas() {
        return descargas;
    }

    public void setDescargas(Integer descargas) {
        this.descargas = descargas;
    }

    public Libro(){}

    //Helpers
    public void agregarAutor(Autor autor){
        this.autores.add(autor);
        autor.setLibro(this);
    }

    public void setAutores(List<Autor> autores) {
        if (autores != null) {
            autores.forEach(this::agregarAutor);

        }

    }

    public Libro(DtoLibroApi dtoLibroApi){
        this.titulo = dtoLibroApi.titulo();
        List<Autor> autoresMapeados = (dtoLibroApi.autores() == null) ? List.of() : dtoLibroApi.autores().stream()
                .map(a -> new Autor(a.nacimiento(), a.fallecimiento(), a.name())).collect(Collectors.toList());
        this.setAutores(autoresMapeados);
        this.idioma = dtoLibroApi.idioma().stream().findFirst().get();
        this.descargas = dtoLibroApi.descargas();
    }

    @Override
    public String toString() {

        String autoresString = (autores == null) ? "[]" : autores.stream()
                .map((Autor::getNombre)).collect(Collectors.joining(",", "[", "]"));
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autores=" + autoresString +
                ", idioma=" + idioma +
                ", descargas=" + descargas +
                '}';
    }
}
