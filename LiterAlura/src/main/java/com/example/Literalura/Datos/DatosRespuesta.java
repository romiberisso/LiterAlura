package com.example.Literalura.Datos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosRespuesta(
        Integer count,
        List<DatosLibros> results
) {}