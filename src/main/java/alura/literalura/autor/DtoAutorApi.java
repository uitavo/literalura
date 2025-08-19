package alura.literalura.autor;

import com.fasterxml.jackson.annotation.JsonAlias;

public record DtoAutorApi(
        @JsonAlias("birth_year") Integer nacimiento,
        @JsonAlias("death_year") Integer fallecimiento,
        @JsonAlias("name")String name
        ) {
}
