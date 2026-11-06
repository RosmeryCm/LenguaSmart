package com.example.lenguasmart.model;

public class Unidad {

    private String titulo;
    private String idioma;
    private String descripcion;
    private String nivel;
    private int cantidadPalabras;

    public Unidad(String titulo, String idioma, String descripcion,
                  String nivel, int cantidadPalabras) {
        this.titulo = titulo;
        this.idioma = idioma;
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.cantidadPalabras = cantidadPalabras;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNivel() {
        return nivel;
    }

    public int getCantidadPalabras() {
        return cantidadPalabras;
    }
}

