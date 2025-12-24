package com.challenge.literalura.model;

import jakarta.persistence.*;
import jdk.jfr.Name;

@Entity
@Table(name = "Libros")
public class Libro {

    @Id
    private Long idLibro;
    @Column(unique = true)
    @Name(value = "titulo")
    private String titulo;
    private String idioma;
    @ManyToOne
    @JoinColumn(name = "idAutor")
    private Autor autor;
    private Integer numeroDeDescargas;

    public Libro(){}

    public Libro(MapeoLibro mapeoLibro, Autor autor,String idioma) {
        this.idLibro = mapeoLibro.idLibro();
        this.titulo = mapeoLibro.titulo();
        this.idioma = idioma;
        this.autor = autor;
        this.numeroDeDescargas = mapeoLibro.numeroDeDescargas();
    }

    public Long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Integer getNumeroDeDescargas() {
        return numeroDeDescargas;
    }

    public void setNumeroDeDescargas(Integer numeroDeDescargas) {
        this.numeroDeDescargas = numeroDeDescargas;
    }

    @Override
    public String toString() {
        String libroNuevo= "\n***** <Ficha del libro> *****\n" +
                "Titulo = " + titulo + "\n" +
                "Autor = " + autor.getNombre() + "\n" +
                "Idiomas = " + Idioma.from(idioma) + "\n" +
                "Número De Descargas = " + numeroDeDescargas + "\n" +
                "***************************************************\n";
        return libroNuevo;
    }
}
