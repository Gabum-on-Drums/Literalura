package com.challenge.literalura.model;


import jakarta.persistence.*;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAutor;
    @Column(unique = true)
    private String nombre;
    private String anoDeNacimiento;
    private String anoDeFallecimiento;
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Libro> libro;

    public Autor(){}

    public Autor(String nombre, String anoDeNacimiento, String anoDeFallecimiento) {
        this.nombre = nombre;
        this.anoDeNacimiento = anoDeNacimiento;
        this.anoDeFallecimiento = anoDeFallecimiento;
    }

    public Long getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(Long idAutor) {
        this.idAutor = idAutor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAnoDeNacimiento() {
        return anoDeNacimiento;
    }

    public void setAnoDeNacimiento(String anoDeNacimiento) {
        this.anoDeNacimiento = anoDeNacimiento;
    }

    public String getAnoDeFallecimiento() {
        return anoDeFallecimiento;
    }

    public void setAnoDeFallecimiento(String anoDeFallecimiento) {
        this.anoDeFallecimiento = anoDeFallecimiento;
    }

    public List<Libro> getLibro() {
        return libro;
    }

    public void setLibro(List<Libro> libro) {
        this.libro = libro;
    }

    private String librosAutor(List<Libro> libro){
        return libro.stream()
                .map(Libro::getTitulo).collect(Collectors.joining("\n"));
    }

    @Override
    public String toString() {
        String datosAutor = "\n***** <Ficha del autor> *****\n" +
                "Nombre =" + nombre + "\n"+
                "Año De Nacimiento =" + anoDeNacimiento + "\n" +
                "Año De Fallecimiento =" + anoDeFallecimiento + "\n" +
                "\nLibros Publicados=  \n" + librosAutor(libro) + "\n" +
                "******************************************************\n";

        return datosAutor;
    }
}
