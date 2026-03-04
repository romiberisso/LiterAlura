package com.example.Literalura.Datos;

import jakarta.persistence.*;

@Entity
@Table (name = "Libros")
public class Libros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String titulo;
    @ManyToOne
    private Autor autor;
    private String sinopsis;
    private String idiomas;
    private Double descargas;

    public Libros(){}
    public Libros(DatosLibros datos, Autor autor) {
        this.titulo = datos.titulo();
        this.sinopsis = datos.sinopsis() != null && !datos.sinopsis().isEmpty()
                ? datos.sinopsis().get(0).split("\\.")[0] + "."
                : "Sin sinopsis";
        this.idiomas = datos.idiomas().get(0);
        this.descargas = datos.descargas();
        this.autor = autor;
    }

    public Long getId(){return id;}
    public void setId (Long id) {this.id = id;}
    public Autor getAutor(){return autor;}
    public void setAutor(Autor autor){this.autor = autor;}
    public String getTitulo (){return titulo;}
    public void setTitulo(String titulo){this.titulo = titulo;}
    public  String getSinopsis(){return sinopsis;}
    public void setSinopsis(String sinopsis){this.sinopsis = sinopsis;}
    public String getIdiomas(){return idiomas;}
    public void setIdiomas(String idiomas){this.idiomas = idiomas;}
    public double getDescargas (){return descargas;}
    public void setDescargas(double Descargas){this.descargas = Descargas;}

    @Override
    public String toString(){
        return "Libro:" +
                "Titulo = " + titulo +
                "Autor = " + autor +
                "Sinopsis = " + sinopsis +
                "Idiomas = " + idiomas +
                "Descargas = " + descargas ;
    }
}
