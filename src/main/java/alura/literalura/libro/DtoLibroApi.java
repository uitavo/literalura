package alura.literalura.libro;

import alura.literalura.autor.DtoAutorApi;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DtoLibroApi(
        @JsonAlias("title") String titulo,
        @JsonAlias("authors") List<DtoAutorApi> autores,
        @JsonAlias("languages") List<String> idioma,
        @JsonAlias("download_count") Integer descargas
) {
}
