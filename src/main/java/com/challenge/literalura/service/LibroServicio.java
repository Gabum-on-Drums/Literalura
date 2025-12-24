package com.challenge.literalura.service;

import com.challenge.literalura.model.Libro;
import com.challenge.literalura.repositorio.ILibrosRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class LibroServicio {
    @Autowired
    public ILibrosRepository libroRepository;

    public List<String> obtenerDistintosIdiomas(){
        return libroRepository.findDistinctIdiomas();
    }

    public List<Libro> obtenerLibrosPorIdioma(String idioma){
        return libroRepository.findByIdioma(idioma);
    }
}
