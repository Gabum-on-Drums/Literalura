package com.challenge.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MapeoAutor(
        @JsonAlias("name") String nombre,
        @JsonAlias("birth_year") String anoDeNacimiento,
        @JsonAlias("death_year") String anoDeFallecimiento) {
}
