package alura.literalura;

import alura.literalura.libro.DtoLibroApi;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DtoListaDeLibrosApi(
        @JsonAlias("results")List<DtoLibroApi> libros
        ) {
}
