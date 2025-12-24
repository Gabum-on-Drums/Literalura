package com.challenge.literalura.dto;


import com.challenge.literalura.model.Autor;

public record LibroDTO(
        Integer idLibro,
        String titulo,
        String idioma,
        Autor autor,
        Integer numeroDeDescargas
) {
}
