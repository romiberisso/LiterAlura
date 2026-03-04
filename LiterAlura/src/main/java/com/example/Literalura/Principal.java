package com.example.Literalura;

import com.example.Literalura.Datos.*;

import com.example.Literalura.service.ConvertorDatos;
import com.example.Literalura.service.ConvierteDatos;
import com.example.Literalura.service.consumoAPI;

import com.example.Literalura.registro.AutorRepository;
import com.example.Literalura.registro.LibroRepository;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {
    private final Scanner teclado = new Scanner(System.in);
    private final consumoAPI consumoAPI = new consumoAPI();
    private final ConvierteDatos conversor = new ConvertorDatos();
    private final String URL_BASE = "https://gutendex.com/books/?";


    private final LibroRepository repolibro;
    private final AutorRepository repoautor;
    private List<Libros> listaLibros;
    private List<DatosLibros> datosLibros = new ArrayList<>();

    public Principal(LibroRepository repolibro, AutorRepository repoautor) {
        this.repolibro = repolibro;
        this.repoautor = repoautor;
    }

    public void muestraMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                           LITERALURA
                    1 - Buscar Libros por Título.
                    2 - Listar libros registrados.
                    3 - Listar autores registrados.
                    4 - Listar autores vivos en un determinado año.
                    5 - Top 5 libros mejor evaluados.
                    6 - Listar libros por idiomas (Con sus Estadísticas).
                    
                    7 - Salir""";
            System.out.println(menu);
            var lectura = teclado.nextLine();
            try {
                opcion = Integer.parseInt(lectura);
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1 -> buscarLibros();
                case 2 -> listaLibrosRegistrados();
                case 3 -> listaAutoresRegistrados();
                case 4 -> listaAutoresCont();
                case 5 -> top5Libros();
                case 6 -> listaLibrosIdiomas();
                case 7 -> {
                    System.out.println("Cerrando aplicación, muchas gracias");
                    opcion = 0;
                }
                default -> System.out.println("Por favor ingrese un número válido");
            }
        }
    }

    private void buscarLibros() {
        Libros libro = getDatosLibro();

        if (libro != null) {
            if (listaLibros != null && listaLibros.contains(libro)){
            } else {
                ficha(libro);
                repolibro.save(libro);
            }
        } else {
            System.out.println("El libro no se encuentra en la pagina ni en la base de datos");
        }
    }

    private void listaLibrosRegistrados (){
        List<Libros> LibrosRegistrados = repolibro.findAll();
        if(LibrosRegistrados.isEmpty()){
            System.out.println("No hay libros en la base de datos.");
        }else {
            System.out.println("Lista de libros registrados");
            for (Libros libro : LibrosRegistrados){
                ficha(libro);
            }
        }
    }

    public  void ficha(Libros libro){
        System.out.println("Ficha");
        System.out.println("Título: " + libro.getTitulo().toUpperCase());
        System.out.println("Autor: " + libro.getAutor().getNombre());
        System.out.println("Sinopsis: " + libro.getSinopsis());
        System.out.println("Idiomas: " + libro.getIdiomas());
        System.out.println("Descargas: " + libro.getDescargas());
    }

    private void listaLibrosIdiomas (){
        System.out.println("Indique el idioma de los libros que le gustaria encontrar");
        System.out.println("es----español \n en----Ingles \n fr----frances \n de----aleman \n it----italiano \n pt----portugues");

        var idioma = teclado.nextLine();
        List<Libros> libros= repolibro.libroPorIdiomas(idioma);

        if (libros.isEmpty()){
            System.out.println("No hay libros registrados en la base de datos para el idioma elegido");
        }else {
            System.out.println("\n ---- Libros en idioma " + idioma + "----");
            for (Libros libro : libros) {
                ficha(libro);
            }
            System.out.println("Estadisticas");
            DoubleSummaryStatistics estadisticas = libros.stream()
                    .filter(x -> x.getDescargas() > 0)
                    .collect(Collectors.summarizingDouble(Libros::getDescargas));
            System.out.println("Total de libros encontrados en " + idioma + ":" + estadisticas.getCount());
            System.out.println("Descargas minimas: " + estadisticas.getMin());
            System.out.println("Descargas maximas: " + estadisticas.getMax());
            System.out.println("Descargas promedio: " + estadisticas.getAverage());
        }
    }

    private void listaAutoresRegistrados(){
        List<Autor> listaAutores = repoautor.findAll();
        if (listaAutores.isEmpty()){
            System.out.println("No se encontraron Autores en la base de datos");
        } else {
            System.out.println("Los siguientes autores estan en la base de datos");
            for (Autor autor:listaAutores){
                System.out.println("Autor");
                System.out.println("Nombre: " + autor.getNombre());
                System.out.println("Fecha de nacimiento: " + autor.getAñoNacimiento());
                System.out.println("Fecha de muerte: " + autor.getAñoMuerte());
            }
        }
    }

    private void listaAutoresCont (){
        System.out.println("Por favor ingrese el año del cual le gustaria conocer los autores");
        var año = teclado.nextLine();
        try {
            Integer añoInt = Integer.parseInt(año);
            List<Autor> autorVivos = repoautor.autoresVivos(añoInt);
            if (autorVivos.isEmpty()){
                System.out.println("No se encontraron autores en la base de datos bajo ese año");
            }else {
                System.out.println("Lista de Autores Contemporaneos " + añoInt);
                for (Autor autor : autorVivos){
                    System.out.println("Nombre: " + autor.getNombre());
                    System.out.println("Fecha de nacimiento: " + autor.getAñoNacimiento());
                    System.out.println("Fecha de muerte: " + autor.getAñoMuerte());
                }
            }
        }catch (NumberFormatException e){
            System.out.println("Por favor ingrese un año valido");
        }

    }

    private void top5Libros (){
        List<Libros> libros = repolibro.findTop5ByOrderByDescargas();
        if (libros.isEmpty()){
            System.out.println("No se encontraron lisbors en la base de datos");
        }else {
            System.out.println("Top 5 Libros mas Descargados");
            for (Libros libro : libros){
                ficha(libro);
            }
        }
    }

    private Libros getDatosLibro (){
        System.out.println("Escribe el titulo del libro que le gustaria encontrar");
        var tituloLibro = teclado.nextLine().trim();
    Libros libro = null;

    listaLibros= repolibro.findAll();
        var libroBuscado = listaLibros.stream()
                .filter(s -> s.getTitulo()
                        .toLowerCase()
                        .contains(tituloLibro.toLowerCase()))
                .findFirst();
    if (libroBuscado.isPresent()){
        libro = libroBuscado.get();
        return libro;
    }else {
        String urlModificada = URLEncoder.encode(tituloLibro, StandardCharsets.UTF_8);
        String urlFinal = URL_BASE + "search=" + urlModificada;

        var json = consumoAPI.obtenerDatos(urlFinal);
        System.out.println("Resultados Encontrados: " + json);


        var data = conversor.convertirDatos(json, DatosRespuesta.class);
        datosLibros = data.results();
        System.out.println(" Resultados encontrados: " + data.results());


        for (DatosLibros d : datosLibros){
            if (!d.autor().isEmpty()){
                DatosAutor datosAutor = d.autor().get(0);
                System.out.println("Buscando Autor: " + datosAutor);

                Optional<Autor> autor = repoautor.buscarAutor(datosAutor.nombre());
                Autor nuevoAutor = new Autor();
                if (autor.isPresent()){
                    nuevoAutor = autor.get();
                    libro = new Libros (d, nuevoAutor);
            }else {
                    nuevoAutor = new Autor(datosAutor);
                    repoautor.save(nuevoAutor);
                    libro = new Libros (d, nuevoAutor);
                }break;
            }else {
                System.out.println("El libro " + d.titulo() + "no tiene autor y no se puede ingresar a la base de datos.");
            }
    }
        return libro;

    }
 }
}

