package com.challenge.literalura.principal;

import com.challenge.literalura.model.*;
import com.challenge.literalura.repositorio.IAutoresRepository;
import com.challenge.literalura.repositorio.ILibrosRepository;
import com.challenge.literalura.service.ConsumoAPI;
import com.challenge.literalura.service.ConvierteDatos;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.json.JSONArray;
import org.json.JSONObject;


import java.util.*;

public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private ConvierteDatos conversor = new ConvierteDatos();
    private ILibrosRepository librosRepository;
    private IAutoresRepository autoresRepository;
    private MapeoAutor mapeoAutor;
    private final String URL_BASE = "https://gutendex.com/books/";
    private final String BUSCAR = "?search=";
    private List<Libro> libros;
    private List<Autor> autores;
    private Autor autorLibro;

    public Principal(ILibrosRepository libroRepository, IAutoresRepository autorRepository) {
        this.autoresRepository = autorRepository;
        this.librosRepository = libroRepository;
    }

    public void menuDeLaAplicacion() throws Exception {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    
                    Elija el numero de la opción que desea realizar:
                    
                    1 - Buscar libro por titulo
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    buscaLibroPorTitulo();
                    break;
                case 2:
                    listarLibrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosPorAnio();
                    break;
                case 5:
                    listarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación, hasta la próxima.");
                    break;
                default:
                    System.out.println("La opción elegida no es valida.");
            }
        }
    }

    public void buscaLibroPorTitulo() throws Exception {
        buscadorDeLibros();
    }

    public void listarLibrosRegistrados() {
        System.out.println("\nLista de los libros registrados: " + librosRepository.count() + "\n");
        libros = librosRepository.findAll();
        libros.forEach(System.out::println);
        System.out.println("************************************");
    }

    public void listarAutoresRegistrados() {
        System.out.println("\nLista de los autores registrados: " + autoresRepository.count() + "\n");
        autores = autoresRepository.findAll();
        autores.forEach(System.out::println);
        System.out.println("*************************************");
    }

    private void listarAutoresVivosPorAnio() {
        System.out.println("\nIndique el año a buscar: ");
        var ano = teclado.nextInt();
        autores = autoresRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores vivos en este año\n");
            listarAutoresVivosPorAnio();
        } else {
            System.out.println("\nLos autores vivos en el año " + ano + " son:\n");
            autores = autoresRepository.findAutorByFecha(ano);
            autores.forEach(System.out::println);
        }
    }

    public void listarLibrosPorIdioma() {
        System.out.println("\nListado de idioma registrados: \n");
        var listaIdiomas = librosRepository.findDistinctIdiomas();
        for (int i = 0; i < listaIdiomas.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + Idioma.from(listaIdiomas.get(i)));
        }
        System.out.println("\nIndique el idioma que busca: \n");
        var eleccion = teclado.nextInt();

        if (eleccion < 1 || eleccion > listaIdiomas.size()) {
            System.out.println("Opción Inválida, redirigiendo al menú . . .");
            return;
        }
        String idiomaSeleccionado = Idioma.from(listaIdiomas.get(eleccion - 1)).toString();
        System.out.println("\nListado de libros en - [ " + idiomaSeleccionado.toUpperCase() + " ]: ");
        libros = librosRepository.findByIdioma(listaIdiomas.get(eleccion - 1));
        libros.forEach(System.out::println);
    }

    private void buscadorDeLibros() throws Exception {
        System.out.println("Escriba el libro que desea buscar: ");
        var nombreLibro = teclado.nextLine();
        var respuestaApi = new ConsumoAPI().obtenerDatosApi(URL_BASE + BUSCAR + nombreLibro.replace(" ","+"));

        JSONObject jsonObject = new JSONObject(respuestaApi);
        JSONArray resultsArray = jsonObject.getJSONArray("results");

        if (resultsArray.isEmpty()) {
            System.out.println("\nEse libro no lo tenemos, vuelva a intentar con otro titulo\n");
            buscadorDeLibros();
            return;
        }

        System.out.println("\nlibros encontrados: " + resultsArray.length() + "\n");
        for (int i = 0; i < resultsArray.length(); i++) {
            System.out.println("[" + (i + 1) + "] " + resultsArray.getJSONObject(i).getString("title"));
        }

        System.out.println("\nIndique el número del libro que buscas. Si desea volver al menú presione 0. ");
        var numeroLibro = teclado.nextInt();
        if (numeroLibro == 0) {
            return;
        }
        numeroLibro = numeroLibro - 1;

        jsonObject = new JSONObject(resultsArray.getJSONObject(numeroLibro).toString());
        MapeoLibro datosLibro = conversor.obtenerDatos(jsonObject.toString(), MapeoLibro.class);

        Optional<Libro> libro = librosRepository.findById(datosLibro.idLibro());
        if (libro.isPresent()) {
            System.out.println("\nLibro ya registrado\n");
            System.out.println(libro.get());
            return;
        }

        ObjectMapper mapper = new ObjectMapper();
        Map jsonMap = mapper.readValue(jsonObject.toString(), Map.class);
        String authorsJson = mapper.writeValueAsString(jsonMap.get("authors"));
        String resultado = authorsJson.substring(1, authorsJson.length() - 1);
        mapeoAutor = conversor.obtenerDatos(resultado, MapeoAutor.class);

        String idioma = new ConsumoAPI().getIdioma(jsonMap);

        autores = autoresRepository.findAll();
        Optional<Autor> autor = autores.stream()
                .filter(a -> a.getNombre().equals(mapeoAutor.nombre()))
                .findFirst();
        if (autor.isPresent()) {
            autorLibro = autor.get();
        } else {
            autorLibro = new Autor(mapeoAutor.nombre(),mapeoAutor.anoDeNacimiento(),mapeoAutor.anoDeFallecimiento());
            autoresRepository.save(autorLibro);
        }
        Libro libroNuevo = new Libro(datosLibro, autorLibro, idioma);
        librosRepository.save(libroNuevo);
        System.out.println("\nLibro registrado exitosamente\n");
        System.out.println(libroNuevo);
    }


}
