package com.example.Literalura.recordDatos;

import com.example.Literalura.Datos.Autor;

import java.util.List;

public record libros(
        String titulo,
        List<Autor> autor,
        List<String> idiomas,
        Double descargas) {
}
