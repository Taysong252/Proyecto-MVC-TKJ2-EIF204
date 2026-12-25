package com.mvc.modelo;


public class Curso {
    private String sigla;
    private String nombre;

    public Curso(String sigla, String nombre) {
        this.sigla = sigla;
        this.nombre = nombre;
    }

    public String getSigla() {
        return sigla;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}