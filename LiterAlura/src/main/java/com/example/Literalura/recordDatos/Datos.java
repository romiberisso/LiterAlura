package com.example.Literalura.recordDatos;

import com.example.Literalura.Datos.DatosLibros;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Datos( @JsonAlias("results")
        List<DatosLibros> resultados) {
}
