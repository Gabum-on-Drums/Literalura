package com.challenge.literalura.repositorio;

import com.challenge.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IAutoresRepository extends JpaRepository<Autor, Long> {


    @Query(value = "SELECT a FROM Autor a WHERE a.anoDeFallecimiento >:year AND a.anoDeNacimiento <:year")
    List<Autor> findAutorByFecha(int year);
}

