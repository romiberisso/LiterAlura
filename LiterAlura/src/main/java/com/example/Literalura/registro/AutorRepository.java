package com.example.Literalura.registro;

import com.example.Literalura.Datos.Autor;
import com.example.Literalura.Datos.DatosLibros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import org.springframework.data.repository.query.Param;

import java.util.List;

import java.util.Optional;

public interface AutorRepository extends JpaRepository <Autor, Long> {
           @Query("SELECT e FROM Autor e WHERE LOWER(e.nombre) = LOWER(:nombre)")
        Optional<Autor> buscarAutor(@Param("nombre") String nombre);

        @Query("""
        SELECT DISTINCT a FROM Autor a
        WHERE a.añoNacimiento <= :year
        AND (a.añoMuerte IS NULL OR a.añoMuerte >= :year)
    """)
        List<Autor> autoresVivos(@Param("year") Integer year);
    }

