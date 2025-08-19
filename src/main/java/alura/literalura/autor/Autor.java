package alura.literalura.autor;

import alura.literalura.libro.Libro;
import jakarta.persistence.*;

@Entity(name = "Autor")
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer nacimiento;
    private Integer fallecimiento;
    private String nombre;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "libro_id", nullable = false)
    private Libro libro;


    public Integer getNacimiento() {
        return nacimiento;
    }

    public void setNacimiento(Integer nacimiento) {
        this.nacimiento = nacimiento;
    }

    public Integer getFallecimiento() {
        return fallecimiento;
    }

    public void setFallecimiento(Integer fallecimiento) {
        this.fallecimiento = fallecimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Autor() {}


//    public Autor(DtoAutorApi dtoAutorApi){
//        this.nacimiento = dtoAutorApi.nacimiento();
//        this.fallecimiento = dtoAutorApi.fallecimiento();
//        this.nombre = dtoAutorApi.name();
//    }

    public Autor(Integer nacimiento, Integer fallecimiento, String nombre) {
        this.nacimiento = nacimiento;
        this.fallecimiento = fallecimiento;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Autor{" +
                "nacimiento=" + nacimiento +
                ", fallecimiento=" + fallecimiento +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
