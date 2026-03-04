package com.example.Literalura.Datos;


import jakarta.persistence.*;

import java.util.List;
@Entity
@Table (name = "Autores")

public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer añoNacimiento;
    private Integer añoMuerte;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Libros> libros;
public Autor(){
    }
    public Autor (DatosAutor datos){
    this.nombre = datos.nombre();
    this.añoNacimiento = datos.añoNacimiento();
    this.añoMuerte = datos.añoMuerte();
    }

    public Long getId() {return id;}
    public void  setId(Long id){this.id = id;}
    public String getNombre(){return nombre;}
    public void setNombre(String nombre){this.nombre = nombre;}
    public Integer getAñoNacimiento(){return añoNacimiento;}
    public void setAñoNacimiento (Integer añoNacimiento){this.añoNacimiento = añoNacimiento;}
    public List<Libros> getLibros(){return libros;}
    public void setLibros(List<Libros> libros){this.libros = libros;}
    public Integer getAñoMuerte () {return añoMuerte;}
    public void  setAñoMuerte (Integer añoMuerte){this.añoMuerte = añoMuerte;}

    @Override
    public String toString (){
    return "Autor{" +
            ", nombre= " + nombre + '\'' +
            ", añoNacimiento=" + añoNacimiento +
            ", añoMuerte= " + añoMuerte +
            '}';

}

}
