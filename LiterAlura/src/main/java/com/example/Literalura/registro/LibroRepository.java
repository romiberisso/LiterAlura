package com.example.Literalura.registro;

import com.example.Literalura.Datos.Libros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libros, Long> {
    List<Libros> findTop5ByOrderByDescargas();
    @Query("SELECT l FROM Libros l WHERE LOWER(l.idiomas) LIKE LOWER(:idioma)")
    List<Libros> libroPorIdiomas(@Param("idioma") String idioma);}
