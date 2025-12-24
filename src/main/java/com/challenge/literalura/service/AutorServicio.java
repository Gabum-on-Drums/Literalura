package com.challenge.literalura.service;

import com.challenge.literalura.model.Autor;
import com.challenge.literalura.repositorio.IAutoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorServicio {
    @Autowired
    private IAutoresRepository autoresRepository;

    public List<Autor> getAutoresVivosPorAnio(int year){
        return  autoresRepository.findAutorByFecha(year);
    }
}
