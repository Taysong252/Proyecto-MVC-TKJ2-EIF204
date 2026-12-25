package com.mvc.modelo;

public class Estudiante {
    private String cedula;
    private String nombre;
    private String apellido;
    private String nacionalidad;
    private double porcentajeBeca;

    public Estudiante(String cedula, String nombre, String apellido, String nacionalidad, double porcentajeBeca) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nacionalidad = nacionalidad;
        this.porcentajeBeca = porcentajeBeca;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public double getPorcentajeBeca() {
        return porcentajeBeca;
    }
}